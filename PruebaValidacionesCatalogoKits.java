import java.util.HashMap;

public class CatalogoKits {

	private final HashMap<String,Kit> kits;
	
	public CatalogoKits() {
		kits = new HashMap<>();
	}
	
	public boolean agregarKit(Kit kit) {
		if(kits.containsKey(kit.getCodigo())) {
			return false;
		} else {
			kits.put(kit.getCodigo(),kit);
			return true;
		}
	}
	
	public Kit buscarKit(String codigo) {
		return kits.get(codigo);
	}
	
	public boolean eliminarKit(String codigo) {
		return kits.remove(codigo) != null;
	}
	
	public void listarKits() {
		if(kits.isEmpty()) {
			System.out.println("No hay ningún kit registrado");
		}else {
			for(Kit kit : kits.values()){
				kit.mostrarDatos();
			}
		}
	}
	
	public static void main(String[] args) {

	    CatalogoKits catalogoKits = new CatalogoKits();

	    Kit k1 = new Kit("KIT001", "Kit de frente");
	    Kit k2 = new Kit("KIT001", "Kit de suspensión");

	    Articulo a1 = new Articulo("ABC123", "Parrilla", 1500);
	    Articulo a2 = new Articulo("ABC124", "Paragolpe", 600);

	    k1.agregarArticulo(a1);
	    k1.agregarArticulo(a2);
	    
	    catalogoKits.agregarKit(k1);	    
	    catalogoKits.agregarKit(k2);
	    
	    catalogoKits.listarKits();
	    
	    Kit busqueda = catalogoKits.buscarKit("KIT001");
	    if(busqueda != null) {
	    	busqueda.mostrarDatos();	    	
	    }else {
	    	System.out.println("Codigo de Kit inexistente");
	    }
	    
	    boolean eliminar = catalogoKits.eliminarKit("KIT001");
	    
	    System.out.println("Valor: "+eliminar);
	    
	    catalogoKits.listarKits();
	    
	    boolean eliminar2 = catalogoKits.eliminarKit("KIT001");
	    
	    System.out.println("Valor: "+eliminar2);
	    
	}
	
	
}
