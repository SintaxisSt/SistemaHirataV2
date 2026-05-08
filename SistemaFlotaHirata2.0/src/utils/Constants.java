// utils/Constants.java
package utils;

import java.awt.Color;
import java.awt.Font;

public class Constants {
    
    // ✅ COLORES
    public static final Color COLOR_PRIMARY = new Color(255, 170, 0);      // Naranja Hirata
    public static final Color COLOR_DARK = new Color(25, 25, 35);           // Gris oscuro muy oscuro
    public static final Color COLOR_LIGHT = new Color(240, 242, 245);       // Gris claro moderno
    public static final Color COLOR_WHITE = Color.WHITE;
    public static final Color COLOR_RED = new Color(231, 76, 60);           // Rojo moderno
    public static final Color COLOR_GREEN = new Color(46, 204, 113);        // Verde moderno
    public static final Color COLOR_BLUE = new Color(52, 152, 219);         // Azul profesional
    public static final Color COLOR_BACKGROUND_SEMI = new Color(0, 0, 0, 200);  // Semi transparente
    public static final Color COLOR_ACCENT = new Color(155, 89, 182);       // Morado acento
    public static final Color COLOR_GRAY = new Color(127, 140, 141);        // Gris neutral
    public static final Color COLOR_CARD_BG = new Color(255, 255, 255);     // Blanco puro para tarjetas
    
    // ✅ FUENTES
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    
    // ✅ RUTAS DE IMÁGENES
    public static final String IMG_CAMION_NEON = "img/camion_neon.png";
    public static final String IMG_CAMION_LARGO = "img/CamionLargo.jpeg";
    public static final String IMG_CAMION = "img/camion.jpeg";
    
    // ✅ MENSAJES
    public static final String MSG_ERROR_CONEXION = "Error de conexión con la base de datos";
    public static final String MSG_SUCCESS_SAVE = "Datos guardados correctamente";
    public static final String MSG_SUCCESS_UPDATE = "Datos actualizados correctamente";
    public static final String MSG_SUCCESS_DELETE = "Datos eliminados correctamente";
    public static final String MSG_ERROR_CAMPOS = "Por favor completa todos los campos";
    public static final String MSG_CONFIRMACION = "¿Estás seguro?";
    
    // ✅ DIMENSIONES
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 800;
    public static final int TEXT_FIELD_WIDTH = 320;
    public static final int TEXT_FIELD_HEIGHT = 45;
    public static final int BUTTON_WIDTH = 320;
    public static final int BUTTON_HEIGHT = 45;
}