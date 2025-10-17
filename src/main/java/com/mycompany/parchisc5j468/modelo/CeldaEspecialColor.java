/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parchisc5j468.modelo;

/**
 *
 * @author Maria Jesús
 */
public class CeldaEspecialColor extends CeldaEspecial{
    private String color;
    
    public CeldaEspecialColor(Posicion posicion, String tipo, String color) {
        super(posicion,tipo);
        this.color=color;
    }
    
}
