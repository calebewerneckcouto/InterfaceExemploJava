package Classes;

import Interfaces.Moeda;

public class Dolar implements Moeda{

	@Override
	public double valor() {
		
		 return 5.20; // Exemplo: 1 dólar = 5.20 reais
	}
	
	 @Override
	    public String toString() {
	        return String.format("%.2f",valor());
	    }

}
