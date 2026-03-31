package prjCaseAtv01;

import java.util.Scanner;

public class AtividadeCase02 {

	public static void main(String[] args) {
		 Scanner receba = new Scanner (System.in);
		 int option;
		 double preco = 0;
		 int quantidade;
		 
		 System.out.println("Menu Restaurante");
		 System.out.println("1 - Hamburguer (R$15)");
		 System.out.println("2 - Pizza (R$20)");
		 System.out.println("3 - Refrigerante (R$5)");
	     System.out.println("Caso deseja comprar, escolha uma opção");
	     
	     option = receba.nextInt();
	     System.out.println("Digite a quantidade");
	     quantidade = receba.nextInt();
	     
	     switch (option) {
	     case 1:
	    	 preco = 15 * quantidade;
	    	break;
	     case 2:
	    	 preco = 20 * quantidade;
	    	break;
	     case 3:
	    	 preco = 5 * quantidade;
	    	break;
	    	default : 
	    		System.out.println("Opção Inválida");
	     }	 
	     if (quantidade>3) {
	     System.out.println("Voce recebeu 10% de desconto por comprar 3 itens!");
	     System.out.println("Total da compra : R$" + preco * 0.90);
	}else {
		System.out.println("Total da compra : R$ " + preco);
	}
	     receba.close();
	    
		}

	}
