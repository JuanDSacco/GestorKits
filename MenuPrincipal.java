import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuPrincipal {
	
	private static void gestionarArticulos(Catalogo catalogo, Scanner teclado) {
		
		int opcion = 0;
		do {
			System.out.print("--- Gestión de Artículos --- \n\n 1 - Registrar Artículo \n 2 - Buscar Artículo \n 3 - Modificar Artículo \n 4 - Eliminar Artículo \n 5 - Listar Artículos \n 6 - Volver al Menú Principal \n\n Ingrese un número: ");
			try {
				opcion = teclado.nextInt();
				System.out.println();
				
				switch(opcion) {
				//--------------------------------------------------------------------------------------------------------//
				case 1:		
					try {
						System.out.println("--- Registrar Articulo ---");
						System.out.println();
						System.out.print("Ingrese el código del artículo: ");
						String codigo = teclado.next();
						teclado.nextLine();
						System.out.print("Ingrese la descripción del artículo: ");
						String descripcion = teclado.nextLine();
						double costo = 0;
						boolean costoValido = false;
						do {
							try {
								System.out.print("Ingrese el costo del artículo: ");
								costo = teclado.nextDouble();
								if(costo>0) {
									costoValido = true;
								}else {
									System.out.println("El costo debe ser mayor a cero");
								}
							}catch (InputMismatchException e) {
								System.out.println("Debe ingresar un valor numérico");
								teclado.nextLine();
							}													
						}while(!costoValido);
						teclado.nextLine();	
						
						System.out.print("Ingrese el código original del artículo: ");
						String codigoOriginal = teclado.nextLine();
						System.out.println();
						
						Articulo articulo = new Articulo(codigo,descripcion,costo,codigoOriginal);	
						if(catalogo.agregarArticulo(articulo)) {
							System.out.println("El artículo se registro correctamente");
						}else {
							System.out.println("No se pudo registrar el artículo");					
						}					
					}catch(IllegalArgumentException e) {	
						System.out.println(e.getMessage());
					}
					System.out.println();
					break;
				//--------------------------------------------------------------------------------------------------------//
				case 2:
					System.out.println("--- Buscar Artículo ---");
					System.out.println();
					System.out.print("Ingrese el código del artículo: ");
					String codigo = teclado.next();
					System.out.println();					
					Articulo articulo = catalogo.buscarArticulo(codigo);
					if(articulo != null) {
						System.out.println("Datos del artículo");
						articulo.mostrarDatos();
					}else {
						System.out.println("El código no coincide con ningún artículo existente");
						System.out.println();
					}
					break;
				//--------------------------------------------------------------------------------------------------------//
				case 3:
					System.out.println("--- Modificar Articulo ---");
					System.out.println();
					System.out.print("Ingrese el código del artículo: ");
					String codigo1 = teclado.next();
					System.out.println();
					Articulo articulo1 = catalogo.buscarArticulo(codigo1);
					
					if(articulo1 != null) {
						System.out.println("Artículo "+codigo1);
						System.out.print(" 1 - Modificar costo \n 2 - Modificar descripción \n 3 - Modificar código original \n 4 - Volver \n\n Ingrese un número: ");
						int opcion1;
						opcion1 = teclado.nextInt();
						do {
							switch(opcion1) {
							case 1:
								System.out.println("- Modificar costo -");
								break;
							case 2:
								System.out.println("- Modificar descripción -");
								break;
							case 3:
								System.out.println("- Modificar código original -");
								break;
							case 4:
								System.out.println("VOLVER");
								break;
							default:
								System.out.println("Ingrese una opción válida");
							}
						}while(opcion1 != 4);
					}else {
						System.out.println("El código no coincide con ningún artículo existente");
					}

					
					
					
					
					
					
					
					
					
		
					
					
					
					
					
					
					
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
			}catch(InputMismatchException e) {
				System.out.println("Debe ingresar una opción numérica");
				teclado.hasNextLine();
			}
		}while(opcion != 6);
	}

	public static void main(String args[]) {
		
		Catalogo catalogo = new Catalogo();
		CatalogoKits catalogoKits = new CatalogoKits();
		Scanner teclado = new Scanner(System.in);
		
		int opcion = 0;
		
		do {
			System.out.print("--- MENÚ PRINCIPAL --- \n\n 1 - Gestión de Articulos \n 2 - Gestión de Kits \n 3 - Salir \n\n Ingrese un número: ");
			try {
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
			}catch(InputMismatchException e) {	
				System.out.println("Debe ingresar una opción numérica");
				teclado.nextLine();
				System.out.println();
			}
			}while (opcion != 3);

	}
	
}
