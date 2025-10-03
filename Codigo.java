package Booble;

public class Codigo {

	public static void main(String[] args) {
		int vet[] = {3,6,2,1,8,4};
		  
		  int aux;
		  boolean controle;
		 
		  
		  for(int i = 0; i<vet.length; i++) {
			  controle = true;
			  for(int j = 0; j < (vet.length - 1); j++) {
				  
				  if(vet[j] > vet[j +1]) {
					  aux = vet[j];
					  vet[j] = vet[j + 1];
					  vet[j + 1] = aux;
					  controle = false;
				  } 
			  } 
			  if(controle) {
				  break;
			  }
		  } 
		  
		  for(int i = 0; i<vet.length; i++) {
			  System.out.println(vet[i] + " ");
		  }

	}

}
