import java.util.Scanner;

public class MenuPrincipal {

	public static void main(String args[]) {
		
		Catalogo catalogo = new Catalogo();
		CatalogoKits catalogoKits = new CatalogoKits();
		Scanner teclado = new Scanner(System.in);
		
		int opcion;
		
		do {
			System.out.println("Ingrese un numero: \n 1 - Gestión de Articulos \n 2 - Gestión de Kits \n 3 - Salir");
			opcion = teclado.nextInt();
			switch(opcion) {
			case 1: 
				System.out.println("Gestión de Artículos");
				break;
			case 2:
				System.out.println("Gestión de Kits");
				break;
			case 3: 
				System.out.println("Salir");
				break;
			default: System.out.println("Opción inválida");
			} 
		}while (opcion!=3);
		
		

	}
	
}
