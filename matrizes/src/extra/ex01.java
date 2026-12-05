package extra;
import java.util.*;

public class ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner cod = new Scanner(System.in);
		
		int[][] arrMt = new int[4][4];
		
		
		
		for(int i = 0; i < arrMt.length; i++) {
			for(int j = 0; j < arrMt.length; j++) {
				System.out.println("Digite quanto números maiores de 10 você quer: ");
				arrMt[i][j] = cod.nextInt();
				
			}
		}
	}

}
