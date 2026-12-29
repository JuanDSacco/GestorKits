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
	
}
