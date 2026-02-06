/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 * Clase abstracta
 * @author xavis
 */ 
public abstract class Dispositivo {
    // Definición de campos con modificador protected
    // Esto permite que las subclases (como Television) accedan directamente a estas variables
    protected boolean encendido; // Estado actual del dispositivo (true = prendido, false = apagado)
    protected String nombre;     // Nombre identificador del dispositivo

    /**
     * Constructor de la clase base Dispositivo.
     * Se encarga de inicializar los valores comunes para cualquier aparato electrónico.
     */
    public Dispositivo(String nombre) {
        this.encendido = false; // Por defecto, todos los dispositivos se crean apagados
        this.nombre = nombre;   // Asigna el nombre recibido por parámetro
    }  

    /**
     * Métodos abstractos:
     * No tienen cuerpo ({ }) porque obligan a cada subclase a definir 
     * su propia lógica de encendido y apagado.
     */
    public abstract void encender();
    public abstract void apagar();

    /**
     * Método concreto (Getter):
     * Devuelve el nombre del dispositivo. Es útil para reportes o mensajes en consola.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método concreto de consulta:
     * Permite a otras clases saber si el dispositivo tiene energía sin modificar el atributo.
     */
    public boolean estaEncendido() {
        return encendido; 
    }
}
