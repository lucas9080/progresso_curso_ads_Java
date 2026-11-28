package revisao;
import java.util.*;

public class Fatorial {
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.print(fatorial(3));

	}
	
	public static int fatorial(int numero) {
		
		int result = 1;
		for(int i = numero; i >=1; i--) {
			result *= numero;
			
		}
		
		return result;
		
	}
	
	

}
