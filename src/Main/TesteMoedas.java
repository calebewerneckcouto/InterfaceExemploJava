package Main;

import Classes.Dolar;
import Classes.Euro;
import Classes.Real;
import Interfaces.Moeda;

public class TesteMoedas {
	
	public static void main(String[] args) {
		Moeda m1 = new Real();
		Moeda m2 = new Dolar();
		Moeda m3 = new Euro();
		
		 // Testando sobrescrita
        System.out.println("Valor do Real: R$ " + m1.valor());
        System.out.println("Valor do Dólar: R$ " + m2.valor());
        System.out.println("Valor do Euro: R$ " + m3.valor());
		
	}
			

}
