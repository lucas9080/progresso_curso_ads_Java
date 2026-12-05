package devDojo;

public class aula38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] arrayInt = new int[3][];
		
		
		//Fazendo referencia ao array das posições abaixo;
		// a posição zero do array, está apontando para um vetor de 2 posições
		arrayInt[0] = new int[2];
		//A posição um do array, está apontando para um vetor de 3 posições
		arrayInt[1] = new int[3];
		//A posição 2 do array, está apontando para um vetor de 6 posições;
		arrayInt[2] = new int[] {1, 2, 3, 4, 5, 6};
		
		int[][] arrayInt2 = {{0 ,0}, { 1, 2, 3}, {1,2,3,4,5,6}};
		
		for(int[] arrayBase: arrayInt2) {
			System.out.println("\n-------------");
			for(int num: arrayBase) {
				System.out.println(num + " ");
			}
		
		}

	}

}
