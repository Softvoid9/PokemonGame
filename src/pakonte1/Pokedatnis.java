package pakonte1;

import java.awt.Image;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Pokedatnis {
	private static final String BILZU_MAPE = "pokemon_bildes";
	public void saktSpeli() {
		while (true) {
			String[] izveles = { "Spēlēt diviem spēlētājiem", "Par pokemoniem" , "Iziet" };

			int izvele = JOptionPane.showOptionDialog(null, "Pokemonu spēle", "Galvenā izvēlne",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

			if (izvele == 0) {
				speletDiviem();
			} else if (izvele == 1){
				parPokemoniem();
			}else {
				break;
			}
		}
	}
	public void parPokemoniem() {
		String noteikumi = "SPĒLES NOTEIKUMI:\n"
				+ "1. Divi spēlētāji ievada savus vārdus un izvēlas atšķirīgus Pokemonu tipus (Elektriskais vai Ūdens).\n"
				+ "2. Katrs spēlētājs izvēlas vienu Pokemonu no sava tipa saraksta.\n"
				+ "3. Gājienos spēlētāji izvēlas uzbrukumu. Elektriskie pokemoni dod dubultus bojājumus Ūdens pokemoniem.\n"
				+ "4. Dažām spējām ir īpašs efekts (piemēram, paralīze vai dzīvību atjaunošana pie zema HP).\n"
				+ "5. Uzvar tas, kura Pokemons pirmais paliek dzīvs (HP > 0).\n\n"
				+ "Izvēlies, kurus Pokemonus vēlies apskatīt:";
		
		String[] kategorijas = { "Skatīt Ūdens pokemonus", "Skatīt Elektriskos pokemonus", "Atpakaļ" };
		
		while (true) {
			int izvele = JOptionPane.showOptionDialog(null, noteikumi, "Par pokemoniem",
					JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, kategorijas, kategorijas[0]);
			
			if (izvele == 0) {
				skatitTipaPokemonus(1);
			}else if (izvele == 1) {
				skatitTipaPokemonus(0);
			} else {
				break;
			}
		}
	}
	public void skatitTipaPokemonus(int tips) {
		String[] elektriskie = { "Pikachu", "Raichu", "Jolteon", "Electabuzz" };
		String[] udens = { "Squirtle", "Blastoise", "Gyarados", "Lapras" };
		
		String[] elektriskieFaili = { "Pikachu.png", "Raichu.png", "Jolteon.png", "Electabuzz.png" };
		String[] udensFaili = { "Squirtle.png", "Blastoise.png", "Gyarados.png", "Lapras.png" };
		
		String[] vardi = (tips == 0) ? elektriskie : udens;
		String[] faili = (tips == 0) ? elektriskieFaili : udensFaili;
		String virsraksts = (tips == 0) ? "Elektriskie pokemoni" : "Ūdens pokemoni";

		while (true) {
			String[] opcijas = new String[vardi.length + 1];
			System.arraycopy(vardi, 0, opcijas, 0, vardi.length);
			opcijas[vardi.length] = "Atpakaļ";

			int izvele = JOptionPane.showOptionDialog(null, "Izvēlies pokemonu, kuru apskatīt:", virsraksts,
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcijas, opcijas[0]);

			if (izvele < 0 || izvele == vardi.length) {
				break;
			}
			Pokemon paraugs = (tips == 0)
					? new ElektriskaisP(vardi[izvele], "Paraugs", izvele)
					: new UdensP(vardi[izvele], "Paraugs", izvele);

			ImageIcon ikona = ieladetPikemonaBildes(faili[izvele]);

			String apraksts = "Vārds: " + paraugs.dabutVards() + "\n"
					+ "Tips: " + ((tips == 0) ? "Elektriskais" : "Ūdens") + "\n"
					+ "HP: " + paraugs.dabutMaksDzivibas() + "\n"
					+ "Spēja: " + paraugs.dabutSpeja() + "\n"
					+ "Uzbrukumi:\n" + paraugs.raditInformaciju().substring(paraugs.raditInformaciju().indexOf("Uzbrukumi:\n") + 11);
			
			if (ikona != null) {
				JOptionPane.showMessageDialog(null, apraksts, paraugs.dabutVards(),
						JOptionPane.INFORMATION_MESSAGE, ikona);
			} else {
				JOptionPane.showMessageDialog(null,
						apraksts + "\n(Bilde nav atrasta mapē '" + BILZU_MAPE + "/" + faili[izvele] + "')",
						paraugs.dabutVards(), JOptionPane.INFORMATION_MESSAGE);
			}
		}
		
	}
	
	private ImageIcon ieladetPikemonaBildes(String failaNosaukums) {
		File fails = new File(BILZU_MAPE, failaNosaukums);
		if (!fails.exists()) {
			return null;
		}
		ImageIcon originalaIkona = new ImageIcon(fails.getAbsolutePath());
		if (originalaIkona.getIconWidth() <= 0) {
			return null;
		}
		Image merogotsAttels = originalaIkona.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
		return new ImageIcon(merogotsAttels);
	}
	
	public void speletDiviem() {
		String treneris1 = JOptionPane.showInputDialog("1. spēlētāja vārds:");

		if (treneris1 == null || treneris1.trim().isEmpty()) {
			return;
		}

		String treneris2 = JOptionPane.showInputDialog("2. spēlētāja vārds:");

		if (treneris2 == null || treneris2.trim().isEmpty()) {
			return;
		}

		String[] tipi = { "Elektriskais Pokemons", "Ūdens Pokemons" };

		int tips1 = JOptionPane.showOptionDialog(null, treneris1 + ", izvēlies Pokemona tipu:", "1. spēlētājs",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipi, tipi[0]);

		if (tips1 < 0) {
			return;
		}

		int tips2 = 1 - tips1;

		Pokemon pokemon1 = izveletiesPokemonu(treneris1, tips1);
		Pokemon pokemon2 = izveletiesPokemonu(treneris2, tips2);

		if (pokemon1 == null || pokemon2 == null) {
			return;
		}

		JOptionPane.showMessageDialog(null, pokemon1.raditInformaciju() + "\n------------------\n"
				+ pokemon2.raditInformaciju() + "\nSākums cīņai!");

		cinities(pokemon1, pokemon2);
	}

	public Pokemon izveletiesPokemonu(String treneris, int tips) {
		String[] elektriskie = { "Pikachu", "Raichu", "Jolteon", "Electabuzz" };
		String[] udens = { "Squirtle", "Blastoise", "Gyarados", "Lapras" };

		String[] pokemonuVardi;

		if (tips == 0) {
			pokemonuVardi = elektriskie;
		} else {
			pokemonuVardi = udens;
		}

		int izvele = JOptionPane.showOptionDialog(null, treneris + ", izvēlies savu Pokemonu:", "Pokemona izvēle",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, pokemonuVardi, pokemonuVardi[0]);

		if (izvele < 0) {
			return null;
		}
		if (tips == 0) {
			return new ElektriskaisP(pokemonuVardi[izvele], treneris, izvele);
		} else {
			return new UdensP(pokemonuVardi[izvele], treneris, izvele);
		}

	}

	public void cinities(Pokemon p1, Pokemon p2) {
		Pokemon aktivais = p1;
		Pokemon pretinieks = p2;

		while (p1.irDzivs() && p2.irDzivs()) {

			if (aktivais.vaiJizlaizGajiens()) {
				JOptionPane.showMessageDialog(null, aktivais.dabutVards() + " ir paralizēts un izlaiž gājienu!");
			} else {
				int uzbrukums = aktivais.izveletiesUzbrukumu();

				if (uzbrukums < 0) {
					uzbrukums = 0;
				}

				int bojajumi = aktivais.aprekinatBojajumus(uzbrukums, pretinieks);

				pretinieks.sanemtBojajumus(bojajumi);

				aktivais.aktivizetSpeju(pretinieks);

				JOptionPane.showMessageDialog(null,
						aktivais.dabutVards() + " izmanto " + aktivais.dabutUzbrukumu(uzbrukums) + "!\n\n"
								+ pretinieks.dabutVards() + " saņem " + bojajumi + " bojājumus." + "\n\n"
								+ p1.dabutVards() + ": " + p1.dabutDzivibas() + "/" + p1.dabutMaksDzivibas() + " DP"
								+ "\n" + p2.dabutVards() + ": " + p2.dabutDzivibas() + "/" + p2.dabutMaksDzivibas()
								+ " DP");
			}
			Pokemon pagaidu = aktivais;
			aktivais = pretinieks;
			pretinieks = pagaidu;
		}
	}

	public static void main(String[] args) {
		Pokedatnis spele = new Pokedatnis();
		spele.saktSpeli();
	}

}
