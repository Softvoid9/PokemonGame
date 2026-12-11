package pakonte1;


public class UdensP extends Pokemon {

	public UdensP(String vards, String treneris, int veids) {
		super(vards, treneris, 1, iegutHP(veids), iegutSpeju(veids), iegutUzbrukumus(veids), iegutBojajumus(veids));
	}

	public int aprekinatTipaModifikatoru(int pamataBojajumi, Pokemon pretinieks) {
		int rezultats = pamataBojajumi;

		if (dabutDzivibas() <= dabutMaksDzivibas() / 3) {
			rezultats += 10;
		}
		return rezultats;
	}
	
	 private static int iegutHP(int veids) {
	        int[] hp = {44, 79, 95, 130};
	        return hp[veids];
	    }
	 private static String iegutSpeju(int veids) {
	        String[] spejas = {
	            "Plūdi",
	            "Plūdi",
	            "Iebiedēšana",
	            "Ūdens absorbcija"
	        };

	        return spejas[veids];
	    }
	 private static String[] iegutUzbrukumus(int veids) {
	        String[][] uzbrukumi = {
	            {"Ūdens lielgabals", "Burbuļu stars", "Ūdens aste"},
	            {"Ūdens lielgabals", "Ūdens vilnis", "Hidro sūknis"},
	            {"Ūdenskritums", "Ūdens aste", "Hidro sūknis"},
	            {"Ūdens lielgabals", "Sērfošana", "Hidro sūknis"}
	        };

	        return uzbrukumi[veids];
	    }
	 private static int[] iegutBojajumus(int veids) {
	        int[][] bojajumi = {
	            {15, 20, 25},
	            {15, 20, 35},
	            {25, 25, 35},
	            {15, 30, 35}
	        };

	        return bojajumi[veids];
	    }
}