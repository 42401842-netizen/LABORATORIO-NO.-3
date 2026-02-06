/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 *
 * @author xavis
 */
public class Stereo extends Dispositivo{
    // Declaración de campo específico para el control de audio
    private int volumen;

    /**
     * Constructor vacío:
     * Al crear un Stereo, se comunica con la superclase "Dispositivo" 
     * y establece un volumen inicial de 6.
     */
    public Stereo() {
        super("Stereo"); // Envía el literal "Stereo" al constructor de Dispositivo
        this.volumen = 6;
    }

    /**
     * Sobrescribe el método encender():
     * Implementa la lógica para cambiar el estado de la variable protegida 'encendido'.
     */
    @Override
    public void encender() {
        // Si NO es cierto que está encendido, lo enciende
        if(encendido != true){
            encendido = true; // Acceso directo al campo protected de la superclase
            System.out.println("Stereo encendido. Volumen: " + volumen);
        }
        else{
            // Mensaje de retroalimentación si ya hay flujo de energía
            System.out.println("Stereo ya estaba encendido. Volumen: " + volumen);
        }
    }

    /**
     * Sobrescribe el método apagar():
     * Cambia el estado a falso y confirma la acción al usuario.
     */
    @Override
    public void apagar() {
        if(encendido == true){
            encendido = false; // Actualiza el estado a apagado
            System.out.println("Stereo apagado.");
        }
        else{
            System.out.println("Stereo ya estaba apagado.");
        }
    }

    /**
     * Método específico: subirVolumen()
     * Incrementa la intensidad del sonido de 1 en 1.
     */
    public void subirVolumen() {
        // Utiliza el método heredado estaEncendido() para validar la operación
        if (estaEncendido()) {
            volumen++; // Incremento simple
            System.out.println("Volumen actual: " + volumen);
        }
        else {
            // Bloqueo de seguridad: no permite modificar volumen si está apagado
            System.out.println("El Stereo debe estar encendido para subir el volumen.");
        }
    }

}
