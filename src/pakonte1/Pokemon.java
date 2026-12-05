package pakonte1;

public abstract class Pokemon {

	private String vards;
	private String treneris;
	private int limenis;
	private int dzivibas;
	private int maksDzivibas;

	public Pokemon(String vards, String treneris) {
		this.vards = vards;
		this.treneris = treneris;
		this.limenis = 1;
		this.dzivibas = 100;
		this.maksDzivibas = 100;
	}
	 public String dabutVards() {
	        return vards;
	    }

	    public String dabutTreneris() {
	        return treneris;
	    }

	    public int dabutLimenis() {
	        return limenis;
	    }

	    public int dabutDzivibas() {
	        return dzivibas;
	    }
	    
	    public void lietotVards(String vards) {
	        if (vards != null && !vards.trim().isEmpty()) {
	            this.vards = vards;
	        }
	    }

	    public void lietotLimenis(int limenis) {
	        if (limenis > 0) {
	            this.limenis = limenis;
	        }
	    }
}
