package prjCaseAtv01;

import java.util.Scanner;

public class AtividadeCase01 {
	public static void main(String[] args) {
		 Scanner receba = new Scanner (System.in);
		 char option;
		 double preco = 0;
		 int quantidade;
		 
		 System.out.println("Menu Lanchonete Senai");
		 System.out.println("A - Café (R$4)");
		 System.out.println("B - Suco (R$6)");
		 System.out.println("C - Sanduiche(R$10)");
	     System.out.println("Escolha a opção");
	     
	     option = receba.next().charAt(0);
	     System.out.println("Digite a quantidade");
	     quantidade = receba.nextInt();
	     
	     switch (option) {
	     case 'A':
	    	 preco = 4 * quantidade;
	    	break;
	     case 'B':
	    	 preco = 6 * quantidade;
	    	break;
	     case 'C':
	    	 preco = 10 * quantidade;
	    	break;
	    	default : 
	    		System.out.println("Opção Inválida");
	     }
	     System.out.println("Total da compra : R$" + preco);
	     receba.close();
	     receba.nextLine(); 
	}
	}
