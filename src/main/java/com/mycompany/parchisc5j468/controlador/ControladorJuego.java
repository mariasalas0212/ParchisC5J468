/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parchisc5j468.controlador;

import com.mycompany.parchisc5j468.modelo.Ficha;
import com.mycompany.parchisc5j468.modelo.Posicion;
import com.mycompany.parchisc5j468.vista.GUIJuego;
import com.mycompany.parchisc5j468.vista.GUIPrincipal;
import com.mycompany.parchisc5j468.vista.PanelControl;
import com.mycompany.parchisc5j468.vista.PanelJuego;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;

/**
 *
 * @author Maria Jesús
 */
public class ControladorJuego implements ActionListener, MouseListener{
    private GUIJuego guiJuego;
    private PanelJuego panelJuego;
    private PanelControl panelControl;
    private GUIPrincipal guiPrincipal;
    private Ficha ficha;
    
    public ControladorJuego(GUIPrincipal guiPrincipal){
        this.guiPrincipal=guiPrincipal;
        guiJuego=new GUIJuego(this);
        panelJuego=guiJuego.getPanelJuego();
        panelControl=guiJuego.getPanelControl();
        guiJuego.setVisible(true);
        ficha=new Ficha(new Posicion(100,100),new ImageIcon("./src/main/resources/img/pieceyellow.png"),"Amarillo");
        //453,468
    }
    
    public void dibujar(Component c, Graphics g){
        ficha.dibujar(c, g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()){
            case "Dado":
                System.out.println("Presiono el dado");
                break;
            case "Atras":
                guiJuego.dispose();
                guiPrincipal.setVisible(true);
                break;
        }
    }
    
    public void mouseClicked(MouseEvent e){
        System.out.println("X "+ e.getX()+" Y "+ e.getY());
        ficha.getPosicion().setX(e.getX());
        ficha.getPosicion().setY(e.getY());
        panelJuego.repaint();
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        
    }

    @Override
    public void mouseExited(MouseEvent e) {
        
    }

    @Override
    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
