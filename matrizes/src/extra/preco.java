package extra;
import java.util.*;

public class preco {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cod = new Scanner(System.in);
		
		String[] produto = {"laranja", "banana", "maracujá"};
		System.out.println("Digite o produto que você quer: ");
		String prod = cod.nextLine();
		
		for(int i = 0; i < produto.length; i++) {
			if(prod.equals(produto[i])) {
				System.out.println("Está disponível");
			}
		}
		
	}

}
