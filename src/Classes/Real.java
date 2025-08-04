package Classes;

import Interfaces.Moeda;

public class Real implements Moeda {

	@Override
	public double valor() {
		
		return 1.80; // Valor base do real
	}
	
	 @Override
	    public String toString() {
	        return String.format("%.2f",valor());
	    }

}
