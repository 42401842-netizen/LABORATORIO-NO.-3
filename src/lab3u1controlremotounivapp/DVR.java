/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 *
 * @author xavis
 */
public class DVR extends Dispositivo{
    // Campo específico: controla el estado de la función de grabación
    private boolean listoParaGrabar;

    /**
     * Constructor de la clase DVR:
     * Registra el nombre en la superclase e inicializa la grabación como desactivada.
     */
    public DVR() {
        super("DVR"); // Llama al constructor de Dispositivo pasándole "DVR"
        this.listoParaGrabar = false;
    }

    /**
     * Sobrescribe encender():
     * Cambia el estado de energía a verdadero si el equipo estaba apagado.
     */
    @Override
    public void encender() {
        if(encendido == false){
            this.encendido = true; // Acceso al campo protected heredado
            System.out.println("DVR encendido.");
        }
        else{
            System.out.println("DVR ya estaba encendido.");
        }

    }

    /**
     * Sobrescribe apagar():
     * Además de cortar la energía, asegura que la grabación se detenga por seguridad.
     */
    @Override
    public void apagar() {
        if(encendido == true){
            this.encendido = false;
            this.listoParaGrabar = false; // Reset de seguridad al apagar el equipo
            System.out.println("DVR apagado.");
        }
        else{
            System.out.println("DVR ya estaba apagado.");
        }
    }

    /**
     * Método específico del DVR:
     * Activa la funcionalidad de grabación validando primero que el equipo tenga energía.
     */
    public void iniciarGrabacion() {
        // Uso del método heredado estaEncendido() para validación de lógica de negocio
        if (estaEncendido()) { 
            this.listoParaGrabar = true; // Activa el flag de grabación
            System.out.println("DVR: Grabando...");
        }
        else{
            System.out.println("No se puede grabar cuando el DVR esta apagado.");
        }
    }
}
