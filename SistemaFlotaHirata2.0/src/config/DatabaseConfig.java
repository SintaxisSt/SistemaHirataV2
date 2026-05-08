// config/DatabaseConfig.java - VERSIÓN SIMPLIFICADA CON POOL MANUAL
package config;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.Properties;
import java.util.Queue;

public class DatabaseConfig {
    private static final String CONFIG_FILE = "database.properties";
    private static final Queue<Connection> connectionPool = new LinkedList<>();
    private static int maxConnections = 10;
    private static int currentConnections = 0;

    // Variables que se cargan desde properties
    private static String URL;
    private static String USER;
    private static String PASSWORD;
    private static String DRIVER_CLASS;

    static {
        try {
            cargarConfiguracion();
            inicializarDriver();
            System.out.println("✅ Conexión a BD inicializada correctamente");
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar BD: " + e.getMessage());
        }
    }

    /**
     * Cargar configuración desde archivo properties
     */
    private static void cargarConfiguracion() throws Exception {
        Properties props = new Properties();
        
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
        } catch (Exception e) {
            System.out.println("⚠️ No se encontró " + CONFIG_FILE + ", usando valores por defecto");
            cargarValoresDefecto();
            return;
        }

        // Cargar propiedades o usar valores por defecto
        URL = props.getProperty("db.url", "jdbc:mysql://localhost:3306/flota");
        USER = props.getProperty("db.user", "root");
        PASSWORD = props.getProperty("db.password", "");
        DRIVER_CLASS = props.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        maxConnections = Integer.parseInt(props.getProperty("db.pool.max", "10"));

        System.out.println("✅ Configuración cargada desde " + CONFIG_FILE);
    }

    /**
     * Valores por defecto para XAMPP local
     */
    private static void cargarValoresDefecto() {
        URL = "jdbc:mysql://localhost:3306/flota";
        USER = "root";
        PASSWORD = "";
        DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
        maxConnections = 10;
    }

    /**
     * Inicializar driver JDBC
     */
    private static void inicializarDriver() throws Exception {
        Class.forName(DRIVER_CLASS);
    }

    /**
     * Obtener conexión desde el pool con wrapper que maneja el cierre
     */
    public static Connection getConnection() throws SQLException {
        synchronized (connectionPool) {
            if (!connectionPool.isEmpty()) {
                Connection con = connectionPool.poll();
                if (con != null && !con.isClosed()) {
                    return new PooledConnection(con);
                }
            }

            if (currentConnections < maxConnections) {
                currentConnections++;
                Connection realConnection = DriverManager.getConnection(URL, USER, PASSWORD);
                return new PooledConnection(realConnection);
            }

            throw new SQLException("Pool de conexiones lleno");
        }
    }

    /**
     * Devolver conexión al pool
     */
    private static void releaseConnection(Connection connection) {
        if (connection != null) {
            synchronized (connectionPool) {
                try {
                    if (!connection.isClosed()) {
                        connectionPool.offer(connection);
                    } else {
                        currentConnections--;
                    }
                } catch (SQLException e) {
                    currentConnections--;
                }
            }
        }
    }

    /**
     * Cerrar pool de conexiones
     */
    public static void closePool() {
        synchronized (connectionPool) {
            while (!connectionPool.isEmpty()) {
                Connection con = connectionPool.poll();
                try {
                    if (con != null && !con.isClosed()) {
                        con.close();
                    }
                } catch (SQLException e) {
                    System.err.println("Error al cerrar conexión: " + e.getMessage());
                }
            }
            currentConnections = 0;
        }
        System.out.println("✅ Pool de conexiones cerrado");
    }

    /**
     * Probar conexión a BD
     */
    public static boolean testConnection() {
        Connection con = null;
        try {
            con = getConnection();
            return con.isValid(5);
        } catch (SQLException e) {
            System.err.println("❌ Error en conexión: " + e.getMessage());
            return false;
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    System.err.println("Error: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Obtener información del pool
     */
    public static String getPoolInfo() {
        synchronized (connectionPool) {
            return String.format(
                "Active: %d, Available: %d, Max: %d",
                currentConnections - connectionPool.size(),
                connectionPool.size(),
                maxConnections
            );
        }
    }

    /**
     * Clase interna que envuelve una conexión para interceptar close()
     */
    private static class PooledConnection implements Connection {
        private final Connection realConnection;

        PooledConnection(Connection connection) {
            this.realConnection = connection;
        }

        @Override
        public void close() throws SQLException {
            releaseConnection(realConnection);
        }

        @Override
        public java.sql.Statement createStatement() throws SQLException {
            return realConnection.createStatement();
        }

        @Override
        public java.sql.PreparedStatement prepareStatement(String sql) throws SQLException {
            return realConnection.prepareStatement(sql);
        }

        @Override
        public java.sql.CallableStatement prepareCall(String sql) throws SQLException {
            return realConnection.prepareCall(sql);
        }

        @Override
        public String nativeSQL(String sql) throws SQLException {
            return realConnection.nativeSQL(sql);
        }

        @Override
        public void setAutoCommit(boolean autoCommit) throws SQLException {
            realConnection.setAutoCommit(autoCommit);
        }

        @Override
        public boolean getAutoCommit() throws SQLException {
            return realConnection.getAutoCommit();
        }

        @Override
        public void commit() throws SQLException {
            realConnection.commit();
        }

        @Override
        public void rollback() throws SQLException {
            realConnection.rollback();
        }

        @Override
        public boolean isClosed() throws SQLException {
            return realConnection.isClosed();
        }

        @Override
        public java.sql.DatabaseMetaData getMetaData() throws SQLException {
            return realConnection.getMetaData();
        }

        @Override
        public void setReadOnly(boolean readOnly) throws SQLException {
            realConnection.setReadOnly(readOnly);
        }

        @Override
        public boolean isReadOnly() throws SQLException {
            return realConnection.isReadOnly();
        }

        @Override
        public void setCatalog(String catalog) throws SQLException {
            realConnection.setCatalog(catalog);
        }

        @Override
        public String getCatalog() throws SQLException {
            return realConnection.getCatalog();
        }

        @Override
        public void setTransactionIsolation(int level) throws SQLException {
            realConnection.setTransactionIsolation(level);
        }

        @Override
        public int getTransactionIsolation() throws SQLException {
            return realConnection.getTransactionIsolation();
        }

        @Override
        public java.sql.SQLWarning getWarnings() throws SQLException {
            return realConnection.getWarnings();
        }

        @Override
        public void clearWarnings() throws SQLException {
            realConnection.clearWarnings();
        }

        @Override
        public java.sql.Statement createStatement(int resultSetType, int resultSetConcurrency) throws SQLException {
            return realConnection.createStatement(resultSetType, resultSetConcurrency);
        }

        @Override
        public java.sql.PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency) throws SQLException {
            return realConnection.prepareStatement(sql, resultSetType, resultSetConcurrency);
        }

        @Override
        public java.sql.CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency) throws SQLException {
            return realConnection.prepareCall(sql, resultSetType, resultSetConcurrency);
        }

        @Override
        public java.util.Map<String, Class<?>> getTypeMap() throws SQLException {
            return realConnection.getTypeMap();
        }

        @Override
        public void setTypeMap(java.util.Map<String, Class<?>> map) throws SQLException {
            realConnection.setTypeMap(map);
        }

        @Override
        public void setHoldability(int holdability) throws SQLException {
            realConnection.setHoldability(holdability);
        }

        @Override
        public int getHoldability() throws SQLException {
            return realConnection.getHoldability();
        }

        @Override
        public java.sql.Savepoint setSavepoint() throws SQLException {
            return realConnection.setSavepoint();
        }

        @Override
        public java.sql.Savepoint setSavepoint(String name) throws SQLException {
            return realConnection.setSavepoint(name);
        }

        @Override
        public void rollback(java.sql.Savepoint savepoint) throws SQLException {
            realConnection.rollback(savepoint);
        }

        @Override
        public void releaseSavepoint(java.sql.Savepoint savepoint) throws SQLException {
            realConnection.releaseSavepoint(savepoint);
        }

        @Override
        public java.sql.Statement createStatement(int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
            return realConnection.createStatement(resultSetType, resultSetConcurrency, resultSetHoldability);
        }

        @Override
        public java.sql.PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
            return realConnection.prepareStatement(sql, resultSetType, resultSetConcurrency, resultSetHoldability);
        }

        @Override
        public java.sql.CallableStatement prepareCall(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
            return realConnection.prepareCall(sql, resultSetType, resultSetConcurrency, resultSetHoldability);
        }

        @Override
        public java.sql.PreparedStatement prepareStatement(String sql, int autoGeneratedKeys) throws SQLException {
            return realConnection.prepareStatement(sql, autoGeneratedKeys);
        }

        @Override
        public java.sql.PreparedStatement prepareStatement(String sql, int[] columnIndexes) throws SQLException {
            return realConnection.prepareStatement(sql, columnIndexes);
        }

        @Override
        public java.sql.PreparedStatement prepareStatement(String sql, String[] columnNames) throws SQLException {
            return realConnection.prepareStatement(sql, columnNames);
        }

        @Override
        public java.sql.Clob createClob() throws SQLException {
            return realConnection.createClob();
        }

        @Override
        public java.sql.Blob createBlob() throws SQLException {
            return realConnection.createBlob();
        }

        @Override
        public java.sql.NClob createNClob() throws SQLException {
            return realConnection.createNClob();
        }

        @Override
        public java.sql.SQLXML createSQLXML() throws SQLException {
            return realConnection.createSQLXML();
        }

        @Override
        public boolean isValid(int timeout) throws SQLException {
            return realConnection.isValid(timeout);
        }

        @Override
        public void setClientInfo(String name, String value) throws java.sql.SQLClientInfoException {
            realConnection.setClientInfo(name, value);
        }

        @Override
        public void setClientInfo(java.util.Properties properties) throws java.sql.SQLClientInfoException {
            realConnection.setClientInfo(properties);
        }

        @Override
        public String getClientInfo(String name) throws SQLException {
            return realConnection.getClientInfo(name);
        }

        @Override
        public java.util.Properties getClientInfo() throws SQLException {
            return realConnection.getClientInfo();
        }

        @Override
        public java.sql.Array createArrayOf(String typeName, Object[] elements) throws SQLException {
            return realConnection.createArrayOf(typeName, elements);
        }

        @Override
        public java.sql.Struct createStruct(String typeName, Object[] attributes) throws SQLException {
            return realConnection.createStruct(typeName, attributes);
        }

        @Override
        public void setSchema(String schema) throws SQLException {
            realConnection.setSchema(schema);
        }

        @Override
        public String getSchema() throws SQLException {
            return realConnection.getSchema();
        }

        @Override
        public void abort(java.util.concurrent.Executor executor) throws SQLException {
            realConnection.abort(executor);
        }

        @Override
        public void setNetworkTimeout(java.util.concurrent.Executor executor, int milliseconds) throws SQLException {
            realConnection.setNetworkTimeout(executor, milliseconds);
        }

        @Override
        public int getNetworkTimeout() throws SQLException {
            return realConnection.getNetworkTimeout();
        }

        @Override
        public <T> T unwrap(Class<T> iface) throws SQLException {
            return realConnection.unwrap(iface);
        }

        @Override
        public boolean isWrapperFor(Class<?> iface) throws SQLException {
            return realConnection.isWrapperFor(iface);
        }
    }
}