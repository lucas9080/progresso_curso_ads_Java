package vetores;
import java.util.*;

//3. Crie um programa que preencha automaticamente (use uma estrutura de repetição) um vetor numérico com 10 posições, conforme abaixo:
// 0 1 2 3 4 5 6 7 8 9
// 9 8 7 6 5 4 3 2 1 0





public class ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] vetInt = new int[10];

		
		for(int i = 0; i <= 9; i++) {
			
			vetInt[i] = 9 - i;
			System.out.println(vetInt[i]);
			
			
		}
		


	
	}

}
