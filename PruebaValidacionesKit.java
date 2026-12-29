import java.util.ArrayList;

public class Kit {

	private final String codigo;
	private String descripcion;
	private final ArrayList<Articulo> articulos;
	
	public Kit(String codigo,String descripcion) {
		
		articulos = new ArrayList<>();
		
		if(codigo != null && codigo.matches("[a-zA-Z0-9]+")) {
			this.codigo=codigo;			
		} else {
			throw new IllegalArgumentException("Código inválido");
		}
		if(descripcion != null && !descripcion.isBlank()) {
			this.descripcion=descripcion;			
		}else {
			throw new IllegalArgumentException("Descripcion inválida");
		}
	}
	
	public String getCodigo() {
		return codigo;
	}
	
	public String getDescripcion() {
		return descripcion;
	}

	public boolean agregarArticulo(Articulo articulo) {
		if(articulo != null) {
			articulos.add(articulo);
			return true;
		}else {
			return false;
		}
	}
	
	public boolean eliminarArticulo(String codigo) {
		for(int i = 0; i < articulos.size(); i++) {
			if(articulos.get(i).getCodigo().equals(codigo)) {
				articulos.remove(i);
				return true;
			}
		} return false;
	}
	
	
	public double calcularCostoTotal() {
		double acumulador = 0;
		for(int i = 0; i < articulos.size(); i++) {
			acumulador += articulos.get(i).getCosto();
		}
		return acumulador;
	}
	
	public void mostrarDatos() {
		System.out.println("Código del Kit: "+getCodigo());
		System.out.println("Descripcion Kit: "+getDescripcion());
		System.out.println();
		for(Articulo articulo : articulos) {
			articulo.mostrarDatos();
		}
		System.out.println("Costo total: "+calcularCostoTotal());
		System.out.println();
	}
	
	public static void main (String args[]) {
		Kit kit1 = new Kit ("HK25785","Suspension");
		
		Articulo a1 = new Articulo ("78155","Parrilla de suspension",75000);
		Articulo a2 = new Articulo ("56988","Amortiguador Derecho",85000,"75896523");
		Articulo a3 = new Articulo ("56989","Amortiguador Izquierdo",85000);
		
		
		kit1.agregarArticulo(a1);
		kit1.agregarArticulo(a2);
		kit1.agregarArticulo(a3);
		
		kit1.mostrarDatos();
		
		kit1.eliminarArticulo("56989");
		
		kit1.mostrarDatos();
		
		a1.modificarCosto(80000);

		kit1.mostrarDatos();

	}
	
	
}
