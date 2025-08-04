package Classes;

import Interfaces.Moeda;

public class Euro implements Moeda{

	
	
	
	  @Override
	    public String toString() {
	        return String.format("%.2f",valor());
	    }


	@Override
	public double valor() {
		
		 return 6.10; // Exemplo: 1 euro = 6.10 reais
	}

}
