/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parchisc5j468.modelo;

import java.util.ArrayList;

/**
 *
 * @author Maria Jesús
 */
public class BancoPreguntas {
    private ArrayList<Pregunta> listaPreguntas;

    public BancoPreguntas() {
        listaPreguntas= new ArrayList<Pregunta>();
    }
    public void crearPreguntas(){
        agregar(new Pregunta("Bruselas es la capital de Belgica",0));
        agregar(new Pregunta("Carlos se va a quedar en ITM",0));
        agregar(new Pregunta("El tomate es una fruta",0));
        agregar(new Pregunta("Maria llega temprano siempre",1));
        agregar(new Pregunta("Es posible acceder a un atributo directamente desde otra clase",1));
    }
    
    public void agregar (Pregunta pregunta){
        listaPreguntas.add(pregunta);
    }
    
    public Pregunta getPregunta(int posicion){
        return listaPreguntas.get(posicion);
    }
    
}
