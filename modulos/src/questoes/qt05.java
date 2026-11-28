package questoes;
import java.util.*;


/*5. Crie um aplicativo de conversão entre as temperaturas Celsius e Fahrenheit. 
 * Primeiro o usuário deve escolher se vai entrar com a temperatura em Celsius ou Fahrenheit, 
 * depois a conversão escolhida é realizada através de um comando SWITCH. Não esqueça de criar
 *  um método que receberá os parâmetros necessários para realizar a conversão.
			
			Se C é a temperatura em Celsius e F em fahrenheit, as fórmulas de conversão são:
					
					C= 5.(F-32)/9 
					F= (9.C/5) + 32


*/
public class qt05 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner cod = new Scanner(System.in);
		
		System.out.println("Digite qual temperatura deseja converter: ");
		int temp = cod.nextInt();
		
		System.out.println("Quer converter para celsius ou farenheit ? ");
		String op = cod.nextLine();
		
		switch(op) {
		case "c": 
			System.out.println(convertC(temp));
			break;
		case "f": 
			System.out.println(convertF(temp));
			break;
		}

	}
	
	static double convertC(double temp) {
		return temp = 5;
	}
	
	static double convertF(double temp) {
		return temp;
	}

}
