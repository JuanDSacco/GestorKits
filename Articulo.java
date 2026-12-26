
public class Articulo {

	private final String codigo;
	private String descripcion;
	private double costo;
	
	public Articulo(String codigo, String descripcion, double costo) {
		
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
		
		if(costo>0) {
			this.costo=costo;			
		} else {
			throw new IllegalArgumentException("El costo debe ser mayor a cero");
		} 
	}
	
	public String getCodigo(){
		return codigo;
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public double getCosto() {
		return costo;
	}
	
	public void modificarCosto(double nuevoCosto) {
		if(nuevoCosto>0) {
			costo=nuevoCosto;
		}else {
			throw new IllegalArgumentException("El costo debe ser mayor a cero");
		}
	}
	
	public void modificarDescripcion(String nuevaDescripcion) {
		if(nuevaDescripcion != null && !nuevaDescripcion.isBlank()) {
			descripcion=nuevaDescripcion;
		}else {
			throw new IllegalArgumentException("Descripcion inválida");
		}
	}
	
	public void mostrarDatos() {
		System.out.println("Codigo: "+getCodigo());
		System.out.println("Descripcion: "+getDescripcion());
		System.out.println("Costo: $"+getCosto());
	}
	
}
