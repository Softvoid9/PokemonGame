package pakonte1;

import java.util.Random;

import javax.swing.JOptionPane;

public abstract class Pokemon {

	private String vards;
	private String treneris;
	private int limenis;
	private int dzivibas;
	private int maksDzivibas;

	private String speja;
	private String[] uzbrukumi;
	private int[] bojajumi;

	private boolean izlaistGajienu = false;
	private boolean spejaIzmantota = false;
	
	private boolean kritisksTrieciens = false;
	private static final int promasaIespeja = 25;
	private static final int kritiskaIespeja = 15;
	
	private Random rand = new Random();

	public Pokemon(String vards, String treneris, int limenis, int dzivibas, String speja, String[] uzbrukumi,
			int[] bojajumi) {
		this.vards = vards;
		this.treneris = treneris;
		this.limenis = limenis;
		this.dzivibas = dzivibas;
		this.maksDzivibas = dzivibas;
		this.speja = speja;
		this.uzbrukumi = uzbrukumi;
		this.bojajumi = bojajumi;
	}
	public void atjaunotKaujai() {
		this.dzivibas = this.maksDzivibas;
		this.izlaistGajienu = false;
		this.spejaIzmantota = false;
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

	public int dabutMaksDzivibas() {
		return maksDzivibas;
	}

	public String dabutSpeja() {
		return speja;
	}

	public String dabutUzbrukumu(int indekss) {
		return uzbrukumi[indekss];
	}

	public void sanemtBojajumus(int bojajumi) {
		if (bojajumi > 0) {
			dzivibas = Math.max(0, dzivibas - bojajumi);
		}
	}

	public int izarstet(int daudzums) {
		if (daudzums <= 0) {
			return 0;
		}
		int pirms = dzivibas;
		dzivibas = Math.min(maksDzivibas, dzivibas + daudzums);
		return dzivibas - pirms;
	}

	public boolean irDzivs() {
		return dzivibas > 0;
	}

	public void izlaistNakamGajienu() {
		izlaistGajienu = true;
	}

	public boolean vaiJizlaizGajiens() {
		if (izlaistGajienu) {
			izlaistGajienu = false;
			return true;
		}

		return false;
	}

	public int izveletiesUzbrukumu() {
		String[] izveles = new String[uzbrukumi.length];

		for (int i = 0; i < uzbrukumi.length; i++) {
			izveles[i] = uzbrukumi[i] + " - " + bojajumi[i] + " bojajumi";
		}

		int izvele = JOptionPane.showOptionDialog(null, vards + " uzbrukumu izvele:", "Pokemonu cinas",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

		return izvele;
	}

	public abstract int aprekinatTipaModifikatoru(int pamataBojajumi, Pokemon pretinieks);
	
	public boolean bijaKritisks() {
		return kritisksTrieciens;
	}

	public int aprekinatBojajumus(int uzbrukumaIndekss, Pokemon pretinieks) {
		kritisksTrieciens = false;
		
		if (rand.nextInt(100) < promasaIespeja) {
			return 0;
		}
		
		int rezultats = aprekinatTipaModifikatoru(bojajumi[uzbrukumaIndekss], pretinieks);
		
		if (rand.nextInt(100) < kritiskaIespeja) {
			kritisksTrieciens = true;
			rezultats = rezultats * 3 / 2;
		}
		
		
		if (pretinieks.dabutSpeja().equals("Iebiedēšana")) {
			rezultats -= 5;
		}

		if (rezultats < 1) {
			rezultats = 1;
		}

		return rezultats;
	}

	public void aktivizetSpeju(Pokemon pretinieks) {
		if (speja.equals("Plūdi") && dzivibas <= maksDzivibas / 3 && !spejaIzmantota) {
			spejaIzmantota = true;
			JOptionPane.showMessageDialog(null, vards + " aktivizēja 'Plūdi': uzbrukumi tagad ir par 7 stiprāki!");
		}
		if (speja.equals("Statiskā elektrība") && rand.nextInt(100) < 20) {
			pretinieks.izlaistNakamGajienu();
			JOptionPane.showMessageDialog(null, pretinieks.dabutVards() + " ir paralizets!");
		}
		if (speja.equals("Elektrības absorbcija") && dzivibas <= maksDzivibas / 2 && !spejaIzmantota) {
			int atjaunots = izarstet(10);
			spejaIzmantota = true;
			if(atjaunots > 0) {
				JOptionPane.showMessageDialog(null,vards + " aktivizēja 'Elektrības absorbcija' un atjaunoja " + atjaunots + " DP!");
			}
				
		}
		if (speja.equals("Ūdens absorbcija") && dzivibas <= maksDzivibas / 2 && !spejaIzmantota) {
			int atjaunots = izarstet(10);
			spejaIzmantota = true;
			if(atjaunots > 0) {
				JOptionPane.showMessageDialog(null,vards + " aktivizēja 'Ūdens absorbcija' un atjaunoja " + atjaunots + " DP!");
			}
		}
	}
	
	public String raditInformaciju() {
		String teksts = "Pokemon: " + vards 
				+ "\nTreneris: " + treneris 
				+ "\nLimenis: " + limenis 
				+ "\nHP: " + dzivibas + "/" + maksDzivibas 
				+ "\nSpeja: " + speja 
				+ "\nUzbrukumi:\n";

		for (int i = 0; i < uzbrukumi.length; i++) {
			teksts += uzbrukumi[i] + " - " + bojajumi[i] + " bojajumi\n";
		}

		return teksts;
	}
}
