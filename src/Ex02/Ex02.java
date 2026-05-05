package Ex02;

public class Ex02{
    public static void main(String[] args) {
        
       
    	
   int[] numeros = {2,4,6,8,10};
   int total = 0;

  for (int i = 0; i < numeros.length; i++) {
total += numeros[i];
    	        }

  System.out.println("A soma dos elementos é: " + total);
    }
}