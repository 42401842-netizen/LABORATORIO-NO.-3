/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Interfaz;

import lab3u1controlremotounivapp.DVR;
import lab3u1controlremotounivapp.Stereo;
import lab3u1controlremotounivapp.Television;

/**
 *
 * @author xavis
 */
public class LAB3U1ControlRemotoUnivApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Crear el control
        ControlRemotoUniversal control = new ControlRemotoUniversal();
        
        // Crear objetos
        Television tv = new Television();
        Stereo st = new Stereo();
        DVR dvr = new DVR();

        // Prueba con Stereo
        control.conectar(st);
        control.estado();
        control.encender();
        st.subirVolumen();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();
        st.subirVolumen();
        control.encender();
        control.estado();
        
    }
    
}
