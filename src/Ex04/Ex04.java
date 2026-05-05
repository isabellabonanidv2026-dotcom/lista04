package Ex04;

public class Ex04 {

	public static void main(String[] args) {
	int[] numeros = {5,10,15,20,25}; 

int contador = 0;
for (int i = 0; i < numeros.length; i++) {
if (numeros[i] % 2 == 0) { 
 contador++;
 }
}
System.out.println("pares " + contador);
 }
}	