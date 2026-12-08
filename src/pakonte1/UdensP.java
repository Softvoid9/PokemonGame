package pakonte1;

import java.util.Random;

public class UdensP extends Pokemon {
	private Random rand = new Random();

	public UdensP(String vards, String treneris) {
		super(vards, treneris);
	}
	
	public void uzbrukt(Pokemon pretinieks) {
		
		int bojajumi = 10 + rand.nextInt(21);
		
		 System.out.println(
				 dabutVards() + " izmanto udena uzbrukumu!");
		 pretinieks.sanemtBojajumus(bojajumi);
	}
	
	public void runatUden() {
        System.out.println(dabutVards() + " saka: Splash!");
    }

}
