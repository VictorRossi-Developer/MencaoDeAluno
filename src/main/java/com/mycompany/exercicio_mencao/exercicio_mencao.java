package com.mycompany.exercicio_mencao;

import java.util.Scanner;

public class exercicio_mencao {

    public static void main(String[] args) {

        Scanner sc1 = new Scanner(System.in);
        System.out.println("Qual sua nota de acordo com seus acertos?");

        int resposta = sc1.nextInt();

        switch(resposta) {
            case 1:
            case 2:
            case 3:
            case 4:
                
                System.out.println("Você tirou um I");
                break;
                
            case 5:
            case 6:
                
                System.out.println("Você tirou um R");
                break;
                
            case 7:
            case 8:
                
                System.out.println("Você tirou um B"); 
                break;
                
            case 9:
            case 10:
                System.out.println("Você tirou um MB"); //
                break;
                
            default:
                System.out.println("Nota inválida. Por favor, insira uma nota entre 1 e 10.");
                break;
        }
        sc1.close();
    }
}