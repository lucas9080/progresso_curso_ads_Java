package revisao;
import java.util.*;


public class lacosRep {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cod = new Scanner(System.in);
		
		int num, soma = 0;
		
		System.out.println("Digite números para somar: Digite zero para sair. ");
		num = cod.nextInt();
		
		while(num != 0) {
			soma = soma + num;
			System.out.print("Digite um número: ");
			num = cod.nextInt();
			
		}
		
		System.out.println("A soma total é: " + soma);

	}

}
