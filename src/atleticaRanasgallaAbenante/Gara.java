/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atleticaRanasgallaAbenante;
import java.util.*;
/**
 *
 * @author utente
 */
public abstract class Gara {
    protected ArrayList<Atleta> partecipanti;
    protected String nome;
/**
 * costruttore classe astratta Gara
 * @param partecipanti array di atleti
 * @param nome nome della gara
 */
    public Gara(ArrayList<Atleta> partecipanti, String nome) {
        this.partecipanti = partecipanti;
        this.nome = nome;
    }
/**
 * metodo astratto per l'iscrizione dell'atleta alla gara
 * @param atleta 
 */
    public void iscrizione(Atleta atleta){}
/**
 * metodo astratto per fare la graduatoria
 */
    public void graduatoria(){}
    public void simulazione(){}
}
