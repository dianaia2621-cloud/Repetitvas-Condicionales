package ejerciciosrepetitivascondicionales;

import java.util.Scanner;

public class Ejercicios {

	public static void main(String[] args) {
		// ej01();
		// ej02();
		// ej03();
		// ej04();
		// ej05();
		// ej06();
		// ej07();
		// ej08();
		// ej09();
		// ej10();
		// ej11();
		// ej12();
		// ej13();
		// ej14();
		// ej15();
		// ej16();
		// ej17();
		// ej18();
		// ej19();
		// ej20();
		// ej21();
		// ej22();
		// ej23();
		// ej24();
		// ej25();
		// ej26();
		// ej27();
		// ej28();
		// ej29();
		// ej30();
		// ej31();
		// ej32();

	}

	public static void ej01() {
		/*
		 * El error era que la variable num no estaba declarada El if terminaba en punto
		 * y coma y no tenia definido bloque de codigo entre llaves
		 */

		 int num = 8;
		if (num % 2 == 0) {
			System.out.println("La salida es par");
		}
	}

	public static void ej02() {
		/*
		 * El error era que no tenia declaradas las entradas de x, z y no tenia
		 * definidos los bloques de codigo entre llaves para los if y else
		 */
		int x = 2;
		int z;
		if (x != 3) {
			if (x == 1) {
				z = 1;
			} else {
				z = x;
			}
		} else {
			z = 0;
		}
		System.out.println("El valor de Z es: " + z);
	}

	public static void ej03() {
		/*
		 * El error era que no tenia condicion completa en la segunda parte del OR
		 * letra=='d'
		 */
		char letra = 'c';
		if (letra == 'c' || letra == 'd') {
			System.out.println("Dentro del if");
		} else {
			System.out.println("Dentro del else");
		}
	}

	public static void ej04() {
		/*
		 * la salida que tiene el codigo es todas las condiciones son ciertas
		 */
		int numero1 = 3;
		int numero2 = 4;
		boolean algo = false;
		if (numero1 == 3 && numero2 == 4) {
			System.out.println("La condicion 1 es cierta");
		} else {
			System.out.println("La condicion 1 es falsa");
		}
		if (numero1 == 1 || numero2 == 4) {
			System.out.println("La condicion 2 es cierta");
		} else {
			System.out.println("La condicion 2 es falsa");
		}
		if (!algo) {
			System.out.println("La condicion 3 es cierta");
		} else {
			System.out.println("La condicion 3 es falsa");
		}

	}

	public static void ej05() {
		int numero = 1;
		while (numero <= 10) {
			System.out.println(numero);
			numero++;
		}

	}

	public static void ej06() {
		int numero = 1;
		do {
			System.out.println(numero);
			numero++;
		} while (numero <= 10);

	}

	public static void ej07() {
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}
	}

	public static void ej08() {
		int numero = 1;
		while (numero <= 10) {
			if (numero % 2 != 0) {
				System.out.println(numero);
			}
			numero++;
		}

	}

	public static void ej09() {
		int numero = 1;
		do {
			if (numero % 2 != 0) {
				System.out.println(numero);
			}

			numero++;

		} while (numero <= 10);
	}

	public static void ej10() {
		for (int numero = 1; numero <= 10; numero++) {
			if (numero % 2 != 0) {
				System.out.println(numero);
			}

		}
	}

	public static void ej11() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		int numero = 1;
		while (numero <= n) {
			if (numero % 2 != 0) {
				System.out.println(numero);
			}
			numero++;
		}
	}

	public static void ej12() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		int numero = 1;
		do {
			if (numero % 2 != 0) {
				System.out.println(numero);
			}
			numero++;
		} while (numero <= n);
	}

	public static void ej13() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		int numero = 1;
		for (numero = 0; numero <= n; numero++) {

			if (numero % 2 != 0) {
				System.out.println(numero);
			}
		}
	}

	public static void ej14() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		while (n >= 0) {
			System.out.println(n);
			n--;
		}
	}

	public static void ej15() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		do {
			System.out.println(n);
			n--;
		} while (n >= 0);
	}

	public static void ej16() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		for (int i = n; i >= 0; i--) {
			System.out.println(i);
		}
	}

	public static void ej17() {
		int n = 65;
		while (n <= 90) {
			System.out.println((char) n);
			n++;
		}
	}

	public static void ej18() {
		for (int i = 97; i <= 122; i++) {
			System.out.println((char) i);
		}
	}

	public static void ej19() {
		int n = 65;
		do {
			System.out.println((char) n);
			if (n == 78) {
				System.out.println("Ñ");
			}
			n++;
		} while (n <= 90);
	}

	public static void ej20() {
		String textoDelUsuario;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese un numero: ");
		int n = teclado.nextInt();
		int acumulador = 0;
		for (int i = 1; i <= n; i++) {
			acumulador = acumulador + i;
		}
		System.out.println("La suma de 1 a " + n + " es: " + acumulador);
	}

	/*
	 * Las sentencias en el bucle do While se repiten cuatro veces.
	 */
	public static void ej21() {
		int numero = 100;
		do {
			System.out.println("Tenemos valor: " + numero);
			numero = numero - 25;
		} while (numero > 0);
		numero = numero + 10;
		System.out.println("Ahora tenemos valor: " + numero + "\n FIN \n ");
	}

	public static void ej22() {
		int a = 0;
		for (a = 0; a <= 12; a = a + 3) {
			System.out.println("El dato vale: " + a);
		}
		System.out.println("Ahora el dato vale: " + a);
	}

	public static void ej23() {
		int numero = 9;
//		for(int i=0; i<24; i++) {
//			if(numero%4==0 || i%2==0) {
//				System.out.println(numero+" "+i);
//			}	
//		}

		int i = 0;
		while (i < 24) {
			if (numero % 4 == 0 || i % 2 == 0) {
				System.out.println(numero + " " + i);
			}
			i++;
		}

	}

	public static void ej24() {
//		for(int i=1; i<5; i++) {
//			for(int j=i; j<5; j++) {
//				System.out.println(i+" "+j);
//			}
//		}
		int i = 1;
		while (i < 5) {
			int j = i;
			while (j < 5) {
				System.out.println(i + " " + j);
				j++;
			}
			i++;
		}
	}

	public static void ej25() {
		for (int i = 1; i <= 20; i = i + 2) {
			int a = 0;
			do {
				System.out.println(i + " " + a);
				a = a + i;
			} while (a < 10);
		}
	}

	public static void ej26() {
		int a, b;
		for (a = 2, b = 0; a <= 10 && b < 6; a = a + 2, b++) {
			System.out.println("a=" + a + " b=" + b);
		}
		System.out.println("Al final la variable a=" + a + " y la variable b=" + b);
	}

	public static void ej27() {
		int i = 9;
		for (i = 0; i < 5; i++)
			;
		System.out.println(i);
	}

	public static void ej28() {
		int i = 1;
		for (i = 1; i <= 5; i++) { // Modificado para que el bucle se ejecute mientras i <= 5
			System.out.println(i);
		}
		System.out.println("Fin: " + i); // Esto imprimirá "Fin: 6"
	}

	public static void ej29() {
		Scanner teclado = new Scanner(System.in);
		double numero = 0;
		double acumulador = 0;
		double media = 0;
		int contador = 1;
		while (contador <= 2) {
			System.out.print("Ingrese un numero: ");
			numero = teclado.nextDouble();
			if (numero != 0) {
				acumulador = acumulador + numero;
				media++;
			} else {
				System.out.println("Has introducido 0 y el programa finalizará.");
				break;
			}
			contador++;
		}
		media = acumulador / media;
		System.out.println(contador);
		System.out.printf("La suma es: %.2f y la media es: %.2f", acumulador, media);
		teclado.close();
	}
	/*
	 * 30. Escribe un programa que pida 10 números. Al final se mostrará el
	 * resultado de la suma de los números. Los números negativos no serán tenidos
	 * en cuenta.
	 */

	public static void ej30() {
		int num = 0;
		Scanner teclado = new Scanner(System.in);
		int contador = 1;
		int suma = 0;
		while (contador <= 3) {
			System.out.println("Introduce un numero");
			num = teclado.nextInt();
			contador = contador + 1;
			if (num > 0) {
				suma = suma + num;
			}
		}
		System.out.println(suma);
		teclado.close();
	}

	/*
	 * 31. scribe un programa que pida 2 números: un límite inferior y un límite
	 * superior. Busca y muestra por pantalla los múltiplos de 7 que hay entre ambos
	 * números. Si no encuentra múltiplos de 7 que aparezca un mensaje indicándolo.
	 * 
	 */
	public static void ej31() {
		int numero = 0;
		int numero1 = 1;

		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce el numero");
		numero = teclado.nextInt();
		System.out.println("Introduce otro numero");
		numero1 = teclado.nextInt();
		System.out.println();

		teclado.close();

	}

	/*
	 * Haz un programa que pida al usuario que introduzca 2 números. Si introduce
	 * dos números iguales hacer que continúe introduciendo el segundo hasta que
	 * sean diferentes. El primer número debería ser mayor que el segundo pero si no
	 * es así el programa se encargará de intercambiarlos para terminar mostrando
	 * los números conseguidos.
	 */
	public static void ej32() {
		int numero=0;
		int numero2=1;
		Scanner teclado = new Scanner(System.in);
		if (numero % 4 == 0 ||numero2 % 2 == 0) 
		System.out.println("Introduce el numero: ");
		numero = teclado.nextInt();
		System.out.println("Introduce el otro numero: ");
		numero = teclado.nextInt();
		System.out.println();
		
		teclado.close();
	}
}
