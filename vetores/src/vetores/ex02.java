package vetores;
import java.util.*;

//Crie um programa que preencha automaticamente (use uma estrutura de repetição) um vetor numérico com 10 posições, conforme abaixo:

//posição 0 - 5
//posição 1 - 10
//posição 2 - 15
//posição 3 - 20
//posição 4 - 25
//posição 5 - 30
//posição 6 - 35
//posição 7 - 40
//posição 8 - 45
//posição 9 - 50

public class ex02 {

	public static void main(String[] args) {                                    
		// TODO Auto-generated method stub
		
		Scanner cod = new Scanner(System.in);
		
		int[] pos = new int[10];
		
		for(int i = 0; i < pos.length; i++) {
			
			int result = i + 1;
			pos[i] = result + pos[i];	
			
			System.out.println(pos[i] * 5);	
			
		}

	}

}
