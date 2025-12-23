package application;

import java.util.Locale;
import java.util.Scanner;

import service.PrintService;

public class Program_Generics {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc= new Scanner(System.in);
		
		System.out.println("How many values ?");
		int n= sc.nextInt();
		PrintService<Integer> print = new PrintService<>();
		
		for (int i= 0; i<n; i++) {
			print.addValue(sc.nextInt());
		}
		
		
		print.print();
		System.out.printf("\nFirst: "+ print.first());
		
		
		
		sc.close();

	}

}
