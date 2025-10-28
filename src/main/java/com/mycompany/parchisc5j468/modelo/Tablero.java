/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parchisc5j468.modelo;

import java.awt.Component;
import java.awt.Graphics;
import javax.swing.ImageIcon;

/**
 *
 * @author Maria Jesús
 */
public class Tablero {
    private Celda[] tablero;
    private Casa casaJugador1;
    private Casa casaJugador2;
    
    public Tablero(){
        tablero=new Celda[68];
        iniciar();
    }
    
    public void iniciar(){
        int x = 351;
        int y = 589;
        
        for (int indice = 0; indice < 4; indice ++){
        tablero [indice] = new Celda (new Posicion(x,y));
        tablero [indice].setFicha(new Ficha(new Posicion (x, y), new ImageIcon("./src/main/resources/img/pieceblack.png"),"negra"));
        y -= 30;
        }
        tablero[4] = new CeldaEspecialColor(new Posicion(x,y),"salida Amarillo","Amarillo");
        tablero[4].setFicha(new Ficha (new Posicion(x,y), new ImageIcon("./src/main/resources/img/pieceblue.png"),"negra"));
        y -= 30; 
        for (int indice = 5; indice < 8; indice ++){
        tablero [indice] = new Celda (new Posicion(x,y));
        tablero [indice].setFicha(new Ficha(new Posicion (x, y), new ImageIcon("./src/main/resources/img/pieceblack.png"),"negra"));
        y -= 30;
        }
        x = 383;
        y = 349;
         for (int indice = 8; indice < 11; indice ++){
        tablero [indice] = new Celda (new Posicion(x,y));
        tablero [indice].setFicha(new Ficha(new Posicion (x, y), new ImageIcon("./src/main/resources/img/pieceblack.png"),"negra"));
        x += 30;
        }
        tablero[11] = new CeldaEspecial(new Posicion(x,y),"zona segura");
        tablero[11].setFicha(new Ficha (new Posicion(x,y), new ImageIcon("./src/main/resources/img/pieceblue.png"),"negra"));
    }
    
    public void crearCasas(String colorJugador1){
        if(colorJugador1.equals("Amarillo")){
            casaJugador1 = new Casa("Amarillo");
            casaJugador1.setFicha(0, new Ficha(new Posicion(455,462),new ImageIcon("./src/main/resources/img/pieceyellow.png"),"Amarillo"));
            casaJugador1.setFicha(1, new Ficha(new Posicion(540,462),new ImageIcon("./src/main/resources/img/pieceyellow.png"),"Amarillo"));
            casaJugador1.setFicha(2, new Ficha(new Posicion(455,526),new ImageIcon("./src/main/resources/img/pieceyellow.png"),"Amarillo"));
            casaJugador1.setFicha(3, new Ficha(new Posicion(540,526),new ImageIcon("./src/main/resources/img/pieceyellow.png"),"Amarillo"));
            casaJugador2 = new Casa("Rojo");
            casaJugador2.setFicha(0, new Ficha(new Posicion(40,54),new ImageIcon("./src/main/resources/img/piecered.png"),"rojo"));
            casaJugador2.setFicha(1, new Ficha(new Posicion(131,54),new ImageIcon("./src/main/resources/img/piecered.png"),"rojo"));
            casaJugador2.setFicha(2, new Ficha(new Posicion(40,124),new ImageIcon("./src/main/resources/img/piecered.png"),"rojo"));
            casaJugador2.setFicha(3, new Ficha(new Posicion(131,124),new ImageIcon("./src/main/resources/img/piecered.png"),"rojo"));
        }
        if(colorJugador1.equals("Azul")) {
            casaJugador1 = new Casa("Azul");
            casaJugador1.setFicha(0, new Ficha(new Posicion(455,54),new ImageIcon("./src/main/resources/img/pieceblue.png"),"Azul"));
            casaJugador1.setFicha(1, new Ficha(new Posicion(540,54),new ImageIcon("./src/main/resources/img/pieceblue.png"),"Azul"));
            casaJugador1.setFicha(2, new Ficha(new Posicion(455,124),new ImageIcon("./src/main/resources/img/pieceblue.png"),"Azul"));
            casaJugador1.setFicha(3, new Ficha(new Posicion(540,124),new ImageIcon("./src/main/resources/img/pieceblue.png"),"Azul"));
            casaJugador2 = new Casa("Verde");
            casaJugador2.setFicha(0, new Ficha(new Posicion(40,462),new ImageIcon("./src/main/resources/img/piecegreen.png"),"Verde"));
            casaJugador2.setFicha(1, new Ficha(new Posicion(131,462),new ImageIcon("./src/main/resources/img/piecegreen.png"),"Verde"));
            casaJugador2.setFicha(2, new Ficha(new Posicion(40,526),new ImageIcon("./src/main/resources/img/piecegreen.png"),"Verde"));
            casaJugador2.setFicha(3, new Ficha(new Posicion(131,526),new ImageIcon("./src/main/resources/img/piecegreen.png"),"Verde"));
        }
        
    }
    
    public void dibujar(Component component, Graphics g){
        casaJugador1.dibujar(component, g);
        casaJugador2.dibujar(component, g);
        
        for (int indice = 0; indice < tablero.length; indice ++){
         if (tablero[indice] != null) {
            if (tablero[indice].getFicha() != null) {
                tablero[indice].getFicha().dibujar(component, g);
                }    
            }  
        }
    }
}
