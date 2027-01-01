import java.util.Scanner;

public class MenuPrincipal {
	
	private static void gestionarArticulos(Catalogo catalogo, Scanner teclado) {
		
		int opcion;
		do {
			System.out.print("--- Gestión de Artículos --- \n\n 1 - Registrar Artículo \n 2 - Buscar Artículo \n 3 - Modificar Artículo \n 4 - Eliminar Artículo \n 5 - Listar Artículos \n 6 - Volver al Menú Principal \n\n Ingrese un número: ");
			opcion = teclado.nextInt();
			System.out.println();
			switch(opcion) {
			case 1:
				System.out.println("--- Registrar Articulo ---");
				System.out.print("Ingrese el código del artículo: ");
				String codigo = teclado.next();
				teclado.nextLine();
				System.out.print("Ingrese la descripción del artículo: ");
				String descripcion = teclado.nextLine();
				System.out.print("Ingrese el costo del artículo: ");
				double costo = teclado.nextDouble();
				teclado.nextLine();	
				System.out.print("Ingrese el código original del artículo: ");
				String codigoOriginal = teclado.nextLine();
				System.out.println();
		
				try {
					Articulo articulo = new 	Articulo(codigo,descripcion,costo,codigoOriginal);	
					
					if(catalogo.agregarArticulo(articulo)) {
						System.out.println("El artículo se registro correctamente");
					}else {
						System.out.println("No se pudo registrar el artículo");			
					}
					System.out.println();
					
				}catch (IllegalArgumentException e) {
				    System.out.println(e.getMessage());
				}
				
				break;
			case 2:
				System.out.println("2 - Buscar Articulo");
				break;
			case 3:
				System.out.println("3 - Modificar Articulo");
				break;
			case 4:
				System.out.println("4 - Eliminar Articulo");
				break;
			case 5:
				System.out.println("5 - Listar Articulos");
				break;
			case 6:
				System.out.println("6 - Volver al Menú Principal");
				break;
			default: System.out.println("Opción inválida");
			}
		}while(opcion != 6);
	}

	public static void main(String args[]) {
		
		Catalogo catalogo = new Catalogo();
		CatalogoKits catalogoKits = new CatalogoKits();
		Scanner teclado = new Scanner(System.in);
		
		int opcion;
		
		do {
			System.out.print("--- MENÚ PRINCIPAL --- \n\n 1 - Gestión de Articulos \n 2 - Gestión de Kits \n 3 - Salir \n\n Ingrese un numero: ");
			opcion = teclado.nextInt();
			System.out.println();
			switch(opcion) {
			case 1: 
				gestionarArticulos(catalogo,teclado);
				break;
			case 2:
				System.out.println("Gestión de Kits");
				break;
			case 3: 
				System.out.println("Salir");
				break;
			default: System.out.println("Opción inválida");
			} 
		}while (opcion != 3);

	}
	
}
