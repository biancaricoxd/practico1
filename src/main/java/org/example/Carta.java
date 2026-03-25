package org.example;

public class Carta {

     String palo;
     String valor;
     int posicionOriginal;

     public Carta (String palo, String valor, int posicionOriginal){
     this.palo = palo;
     this.valor = valor;
     this.posicionOriginal = posicionOriginal;
   }
    @Override
    public String toString() {
        return valor + " de " + palo + " (Orig: " + posicionOriginal + ")";
    }

    public int getPosicionOriginal() {
        return posicionOriginal;
    }
}



