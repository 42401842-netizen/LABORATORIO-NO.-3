/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaz;

import lab3u1controlremotounivapp.Dispositivo;

/**
 *
 * @author xavis
 */
public class ControlRemotoUniversal {
    // Campo que almacena una referencia al dispositivo que queremos controlar
    // Gracias al polimorfismo, aquí puede guardarse una Television, un Stereo o un DVR
    private Dispositivo dispositivoActual;

    /**
     * Método conectar:
     * Recibe cualquier objeto que herede de Dispositivo y lo "vincula" al control.
     */
    public void conectar(Dispositivo d) {
        this.dispositivoActual = d; // Asigna la referencia recibida al campo privado
        System.out.println("Control Remoto Universal conectado a: " + d.getNombre());
    }

    /**
     * Método encender:
     * Envía la orden de encendido al dispositivo que esté conectado actualmente.
     */
    public void encender() {
        // Validación de seguridad: verifica que haya un dispositivo conectado antes de actuar
        if (dispositivoActual != null) {
            dispositivoActual.encender(); // Ejecuta la implementación específica de la subclase
        }
    }

    /**
     * Método apagar:
     * Envía la orden de apagado al dispositivo vinculado.
     */
    public void apagar() {
        if (dispositivoActual != null) {
            dispositivoActual.apagar(); // Ejecuta la implementación específica de la subclase
        }
    }

    /**
     * Método estado:
     * Muestra información útil sobre el dispositivo actual en la consola.
     */
    public void estado() {
        if (dispositivoActual != null) {
            // Uso de un operador ternario para mostrar "Encendido" o "Apagado" de forma elegante
            System.out.println("Estado de: " + dispositivoActual.getNombre() + 
                               " esta " + (dispositivoActual.estaEncendido() ? "Encendido" : "Apagado"));
        }
    }
}
