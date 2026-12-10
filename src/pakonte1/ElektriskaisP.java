package pakonte1;

import java.util.Random;

public class ElektriskaisP extends Pokemon {

	public ElektriskaisP(String vards, String treneris, int veids) {
		super(vards, treneris, 1, iegutHP(veids), iegutSpeju(veids), iegutUzbrukumus(veids), iegutBojajumus(veids));
	}

	private static int iegutHP(int veids) {
		int[] hp = { 35, 60, 65, 65 };
		return hp[veids];
	}
	
	  private static String iegutSpeju(int veids) {
	        String[] spejas = {
	            "Static",
	            "Static",
	            "Elektrības absorbcija",
	            "Static"
	        };

	        return spejas[veids];
	    }

}
