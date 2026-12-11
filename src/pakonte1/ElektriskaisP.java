package pakonte1;

public class ElektriskaisP extends Pokemon {

	public ElektriskaisP(String vards, String treneris, int veids) {
		super(vards, treneris, 1, iegutHP(veids), iegutSpeju(veids), iegutUzbrukumus(veids), iegutBojajumus(veids));
	}
	public int aprekinatTipaModifikatoru(int pamataBojajumi, Pokemon pretinieks) {
        int rezultats = pamataBojajumi;

        if (pretinieks instanceof UdensP) {
            rezultats *= 2;
        }

        return rezultats;
    }
	private static int iegutHP(int veids) {
		int[] hp = { 35, 60, 65, 65 };
		return hp[veids];
	}
	
	  private static String iegutSpeju(int veids) {
	        String[] spejas = {
	            "Statiskā elektrība",
	            "Statiskā elektrība",
	            "Elektrības absorbcija",
	            "Statiskā elektrība"
	        };

	        return spejas[veids];
	    }
	  private static String[] iegutUzbrukumus(int veids) {
	        String[][] uzbrukumi = {
	            {"Zibens šoks", "Zibens bulta", "Ātrais uzbrukums"},
	            {"Zibens sitiens", "Zibens bulta", "Volta trieciens"},
	            {"Zibens šoks", "Izlāde", "Pērkons"},
	            {"Zibens sitiens", "Zibens bulta", "Pērkons"}
	        };

	        return uzbrukumi[veids];
	    }
	  private static int[] iegutBojajumus(int veids) {
	        int[][] bojajumi = {
	            {15, 25, 10},
	            {20, 25, 35},
	            {15, 25, 35},
	            {20, 25, 35}
	        };

	        return bojajumi[veids];
	    }

}
