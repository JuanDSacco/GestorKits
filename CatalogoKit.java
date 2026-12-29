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
	
	
	
}
