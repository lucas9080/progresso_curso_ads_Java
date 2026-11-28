package metodos;
import java.util.*;

// criar dois valores e verificar qual deles é o maior.

public class qt01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner cod = new Scanner(System.in);
		
		System.out.println("Digite o primeiro número:");
		int v1 = cod.nextInt();
		System.out.println("Digite o segundo número:");
		int v2 = cod.nextInt();
		
		System.out.println("O maior número é: "+ maior(v1, v2));
	}
	
	static int maior(int a, int b) {
		
		int result = 0;
		
		if(a > b) {
			result = a;
		}else {
			result = b;
		}
		
		return result;
		
	}

}
