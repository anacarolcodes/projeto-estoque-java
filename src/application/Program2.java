package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;

public class Program2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		Locale.setDefault(Locale.US);
		
		Product p;
		System.out.print("Enter product code: ");
		int code = sc.nextInt();
		System.out.print("Enter product name: ");
		sc.nextLine();
		String name = sc.nextLine();
		System.out.print("Enter unit price: ");
		double precoUnid = sc.nextDouble();
		System.out.print("Is there initial stock (y/n)?");
		char qual = sc.next().charAt(0);
			if(qual == 'y') {
				System.out.print("Enter initial quantity: ");
				int quantity=sc.nextInt();
				 p = new Product(code, name, quantity, precoUnid);
			}
			else {
				p = new Product(code, name, precoUnid);
			}
			System.out.println();
			System.out.println(p);
			
			System.out.print("Enter new name: ");
			sc.nextLine();
			String newName = sc.nextLine();
			p.setNome(newName);
			
			System.out.println();
			System.out.println("Dados atualizados:");
			System.out.println(p);
			
			System.out.println();
			System.out.println("Add stock:");
			int stock = sc.nextInt();
			p.addStock(stock);
			System.out.println("Quantidade atual: " + p.getQuantidade());
			System.out.printf("Valor total atualizado: R$ %.2f%n", p.getTotalValue());
			
			System.out.println();
			System.out.println("remove stock:");
			int removeStock = sc.nextInt();
			p.removeStock(removeStock);
			System.out.println("Quantidade atual: " + p.getQuantidade());
			System.out.printf("Valor total atualizado: R$ %.2f%n", p.getTotalValue());
			
			sc.close();
				}		
	}


