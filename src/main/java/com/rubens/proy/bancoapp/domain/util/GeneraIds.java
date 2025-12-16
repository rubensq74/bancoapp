package com.rubens.proy.bancoapp.domain.util;

import java.security.SecureRandom;

public class GeneraIds {


    private static final SecureRandom RANDOM = new SecureRandom();
    public static String generarCodigo() {
        // Primera parte fija
        String parteFija = "00001";

        // Generar 5 números aleatorios (00000–99999)

        int numeroAleatorio = RANDOM.nextInt(100000); // 0 a 99999

        // Formatear a 5 dígitos con ceros a la izquierda
        String parteAleatoria = String.format("%05d", numeroAleatorio);

        // Unir ambas partes con guion → "00001-12345"
        return parteFija + "-" + parteAleatoria;
    }

}
