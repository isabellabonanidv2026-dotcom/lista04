package Ex03;

public class Ex03 {
public static void main(String[] args) {

int[] numeros = {2,4,6,8,10}; 

int maior = numeros[0];

for (int i = 1; i < numeros.length; i++) {
if (numeros[i] > maior) {
 maior = numeros[i];
		            }
		        }

 System.out.println("Número maior " + maior);
		    }
		}
