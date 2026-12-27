import java.util.HashMap;

public class Catalogo {

	private final HashMap<String,Articulo> articulos;
	
	public Catalogo() {
		articulos = new HashMap<>();
	}
	
	public boolean agregarArticulo(Articulo articulo) {
		
		if(articulos.containsKey(articulo.getCodigo())) {
			return false;
		} else {
			articulos.put(articulo.getCodigo(), articulo);
			return true;
		}
	}
	
	public Articulo buscarArticulo(String codigo) {
		return articulos.get(codigo);
	}
	
	public boolean eliminarArticulo(String codigo) {
		return articulos.remove(codigo) != null;
	}
	
	public void listarArticulos() {
		if(articulos.isEmpty()) {
			System.out.println("El catálogo se encuentra vacío");
		}else {
			for(Articulo articulo : articulos.values()) {
				articulo.mostrarDatos();
			}			
		}
	}
}
