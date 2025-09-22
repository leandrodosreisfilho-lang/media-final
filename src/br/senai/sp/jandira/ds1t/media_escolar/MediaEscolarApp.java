package br.senai.sp.jandira.ds1t.media_escolar;

import br.senai.sp.jandira.ds1t.media_escolar.model.Calculador;

public class MediaEscolarApp {
    public static void main (String[] args) {
        System.out.println("Iniciando...");

        Calculador calculador = new Calculador();
        calculador.coletarDados();
    }
}
