package com.jogodaforca;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class JogoDaForca {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        String[] palavras = {
                "PROGRAMACAO",
                "COMPUTADOR",
                "DESENVOLVIMENTO",
                "ALGORITMO",
                "JAVA",
                "COLLECTION",
                "VARIAVEL",
                "INTERFACE",
                "HERANCA",
                "POLIMORFISMO"
        };

        int indice = random.nextInt(palavras.length);
        String palavraEscolhida = palavras[indice];

        char[] progresso = new char[palavraEscolhida.length()];
        Arrays.fill(progresso, '_');

        int vidas = 5;
        boolean venceu = false;

        while (vidas > 0 && !venceu) {
            System.out.println(Arrays.toString(progresso));
            System.out.println("Vidas restantes: " + vidas);
            System.out.println("Chute uma letra: ");

            String entrada = sc.next();
            char tentativa = entrada.toUpperCase().charAt(0);

            boolean acertou = false;

            for (int i = 0; i < palavraEscolhida.length(); i++) {
                if (palavraEscolhida.charAt(i) == tentativa) {
                    progresso[i] = tentativa;
                    acertou = true;
                }
            }

            if (!acertou) {
                vidas--;
                System.out.println("Errouuuu!");
            }

            if (String.valueOf(progresso).equals(palavraEscolhida)) {
                venceu = true;
            }
        }

        if (venceu) {
            System.out.println("Parabéns! A palavra era: " + palavraEscolhida);
        } else {
            System.out.println("Acabou para você! A palavra era: " + palavraEscolhida);
        }
    }
}
