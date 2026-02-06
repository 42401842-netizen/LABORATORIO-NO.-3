/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 * Subclase que hereda de la clase abstracta Dispositivo
 * @author xavis
 */
public class Television extends Dispositivo{
    // Declaración de campo específico de la subclase
    private int canal;

    /**
     * Constructor vacío: 
     * Inicializa el televisor con el nombre predeterminado y el canal 2.
     */
    public Television() {
        // Llama al constructor de la superclase (ej. Electrodomestico) para asignar el nombre
        super("Televisor"); 
        this.canal = 2; 
    }

    /**
     * Constructor con parámetro: 
     * Permite instanciar la TV definiendo un canal específico desde el inicio.
     */
    public Television(int canalInicial) {
        super("Televisor");
        this.canal = canalInicial;
    }

    /**
     * Sobrescribe el método encender de la superclase.
     * Controla el estado y muestra el canal actual al prender la unidad.
     */
    @Override
    public void encender() {
        // Nota: Aquí hay un pequeño error lógico en (encendido != false), 
        // lo ideal sería (encendido == false) o (!encendido) para cambiar el estado.
        if (encendido != false) { 
            encendido = true;
            System.out.println("TV fue encendida. Canal actual " + canal);
        } else {
            System.out.println("TV ya estaba encendida. Canal actual " + canal);
        }
    }

    /**
     * Sobrescribe el método apagar de la superclase.
     * Cambia el estado del atributo booleano a falso.
     */
    @Override
    public void apagar() {
        if (encendido == true) {
            encendido = false;
            System.out.println("La TV ha sido apagada");
        } else {
            System.out.println("La TV ya estaba apagada");
        }
    }

    /**
     * Método específico de Television: subirCanal()
     * Aumenta el valor numérico del canal solo si el aparato está encendido.
     */
    public void subirCanal() {
        if (encendido) {
            canal++; // Incrementa el canal en 1
            System.out.println("Se cambio el canal de la TV al " + canal);
        } else {
            // Validación de seguridad: no permite cambios si no hay energía
            System.out.println("La TV esta apagada. No se puede cambiar de canal");
        }
    }
}
