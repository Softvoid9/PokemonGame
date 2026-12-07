package pakonte1;

import java.util.Random;

public class ElektriskaisP extends Pokemon {

	private Random rand = new Random();

	public ElektriskaisP(String vards, String treneris) {
		super(vards, treneris);
	}

	public void uzbrukt(Pokemon pretinieks) {
		
		int bojajumi = 15 + rand.nextInt(16);
		
		 System.out.println(
				 dabutVards() + " izmanto elektrisko uzbrukumu!");
		 pretinieks.sanemtBojajumus(bojajumi);
	}
	public void runatElek() {
	        System.out.println(dabutVards() + " saka: Pika Pika!");
	    }

}
