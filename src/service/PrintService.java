package service;

import java.util.ArrayList;
import java.util.List;

public class PrintService<T> {
	
	
	
	public PrintService() {
		
	}
	
	

	public List<T> getLista() {
		return lista;
	}

	


	private List <T> lista= new ArrayList<>();
	
	
	public void addValue(T value) {
		lista.add(value);
		
	}
	
	public T first() {
		return lista.get(0);
		
	}
	
	public void print () {
		System.out.printf("[");
		if (!lista.isEmpty()) {
			System.out.print(lista.get(0));
		}
		for (int i=1; i< lista.size(); i++) {
			System.out.printf(", "+ lista.get(i));
		}
		System.out.print("]");
		
	}
}

