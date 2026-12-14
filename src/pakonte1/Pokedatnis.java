package pakonte1;

import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Pokedatnis {
	private static final String BILZU_MAPE = "pokemon_bildes";
	private static final String[] elektriskie = { "Pikachu", "Raichu", "Jolteon", "Electabuzz" };
	private static final String[] udens = { "Squirtle", "Blastoise", "Gyarados", "Lapras" };
	private static final String[] elektriskieFaili = { "Pikachu.png", "Raichu.png", "Jolteon.png", "Electabuzz.png" };
	private static final String[] udensFaili = { "Squirtle.png", "Blastoise.png", "Gyarados.png", "Lapras.png" };

	public void saktSpeli() {
		while (true) {
			String[] izveles = { "Spēlēt diviem spēlētājiem", "Noteikumi", "Par pokemoniem", "Iziet" };

			int izvele = JOptionPane.showOptionDialog(null, "Pokemonu spēle", "Galvenā izvēlne",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

			if (izvele == 0) {
				speletDiviem();
			} else if (izvele == 1) {
				radadītNoteikumi();
			} else if (izvele == 2) {
				parPokemoniem();
			} else {
				break;
			}
		}
	}

	public void radadītNoteikumi() {
		String noteikumi = "SPĒLES NOTEIKUMI:\n"
				+ "1. Divi spēlētāji ievada savus vārdus un izvēlas atšķirīgus Pokemonu tipus.\n"
				+ "2. Katrs spēlētājs izvēlas vienu Pokemonu no sava tipa saraksta.\n"
				+ "3. Gājienos spēlētāji izvēlas uzbrukumu. Elektriskie pokemoni dod dubultus bojājumus Ūdens pokemoniem.\n"
				+ "4. Dažām spējām ir īpašs efekts.\n" + "5. Uzvar tas, kura Pokemons pirmais paliek dzīvs.\n";

		JOptionPane.showMessageDialog(null, noteikumi, "Noteikumi", JOptionPane.INFORMATION_MESSAGE);
	}

	public void parPokemoniem() {
		String[] kategorijas = { "Ūdens pokemoni", "Elektriskie pokemoni", "Atpakaļ" };
		while (true) {
			int izvele = JOptionPane.showOptionDialog(null, "Izvēlies, kurus pokemonus apskatīt:", "Par pokemoniem",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, kategorijas, kategorijas[0]);

			if (izvele == 0) {
				skatitTipaPokemonus(1);
			} else if (izvele == 1) {
				skatitTipaPokemonus(0);
			} else {
				break;
			}
		}
	}

	public void skatitTipaPokemonus(int tips) {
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

			Pokemon paraugs = (tips == 0) ? new ElektriskaisP(vardi[izvele], "Paraugs", izvele)
					: new UdensP(vardi[izvele], "Paraugs", izvele);

			ImageIcon ikona = ieladetPikemonaBildes(faili[izvele]);

			String apraksts = "Vārds: " + paraugs.dabutVards() + "\n" + "Tips: "
					+ ((tips == 0) ? "Elektriskais" : "Ūdens") + "\n" + "HP: " + paraugs.dabutMaksDzivibas() + "\n"
					+ "Spēja: " + paraugs.dabutSpeja() + "\n" + "Uzbrukumi:\n"
					+ paraugs.raditInformaciju().substring(paraugs.raditInformaciju().indexOf("Uzbrukumi:\n") + 11);

			if (ikona != null) {
				JOptionPane.showMessageDialog(null, apraksts, paraugs.dabutVards(), JOptionPane.INFORMATION_MESSAGE,
						ikona);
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

	private String ievaditTreneraVardu(String zinojums) {
		while (true) {
			String vards = JOptionPane.showInputDialog(zinojums);

			if (vards == null) {
				return null;
			}

			if (vards.matches("[\\p{L}]+")) {
				return vards;
			}

			JOptionPane.showMessageDialog(null,
					"Vārdā drīkst izmantot tikai burtus (bez cipariem, atstarpēm un simboliem)!", "Nepareiza ievade",
					JOptionPane.WARNING_MESSAGE);
		}
	}

	public void speletDiviem() {
		String treneris1 = ievaditTreneraVardu("1. spēlētāja vārds:");

		if (treneris1 == null) {
			return;
		}

		String treneris2 = ievaditTreneraVardu("2. spēlētāja vārds:");

		if (treneris2 == null) {
			return;
		}

		String[] tipi = { "Elektriskais Pokemons", "Ūdens Pokemons" };

		int tips1 = JOptionPane.showOptionDialog(null, treneris1 + ", izvēlies Pokemona tipu:", "1. spēlētājs",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipi, tipi[0]);

		if (tips1 < 0) {
			return;
		}

		int tips2 = 1 - tips1;

		int indekss1 = izveletiesPokemonaIndeksu(treneris1, tips1);

		if (indekss1 < 0) {
			return;
		}
		int indekss2 = izveletiesPokemonaIndeksu(treneris2, tips2);

		if (indekss2 < 0) {
			return;
		}

		Pokemon pokemon1 = (tips1 == 0) ? new ElektriskaisP(elektriskie[indekss1], treneris1, indekss1)
				: new UdensP(udens[indekss1], treneris1, indekss1);

		Pokemon pokemon2 = (tips2 == 0) ? new ElektriskaisP(elektriskie[indekss2], treneris2, indekss2)
				: new UdensP(udens[indekss2], treneris2, indekss2);

		boolean pirmaCina = true;
		while (true) {
			if (!pirmaCina) {
				pokemon1.atjaunotKaujai();
				pokemon2.atjaunotKaujai();
			}
			pirmaCina = false;

			paraditPokemonuArBildes(tips1, indekss1, pokemon1.raditInformaciju(),
					"1. spēlētāja pokemons: " + pokemon1.dabutVards());
			paraditPokemonuArBildes(tips2, indekss2, pokemon2.raditInformaciju(),
					"2. spēlētāja pokemons: " + pokemon2.dabutVards());

			JOptionPane.showMessageDialog(null, pokemon1.raditInformaciju() + "\n------------------\n"
					+ pokemon2.raditInformaciju() + "\nSākums cīņai!");

			cinities(pokemon1, pokemon2);
			
			String[] revansaIzveles = { "Spēlēt vēlreiz (tie paši spēlētāji)", "Galvenā izvēlne" };
			int revanss = JOptionPane.showOptionDialog(null, "Vai vēlaties revanšu ar tiem pašiem treneriem un pokemoniem?", "Cīņa beigusies",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null,
					revansaIzveles,
					revansaIzveles[0]);
			
			if (revanss != 0) {
				break;
			}
		}

	}

	private void paraditPokemonuArBildes(int tips, int indekss, String teksts, String virsraksts) {
		String failaNosaukums = (tips == 0) ? elektriskieFaili[indekss] : udensFaili[indekss];
		ImageIcon ikona = ieladetPikemonaBildes(failaNosaukums);

		if (ikona != null) {
			JOptionPane.showMessageDialog(null, teksts, virsraksts, JOptionPane.INFORMATION_MESSAGE, ikona);
		} else {
			JOptionPane.showMessageDialog(null,
					teksts + "\n(Bilde nav atrasta mapē '" + BILZU_MAPE + "/" + failaNosaukums + "')", virsraksts,
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	public int izveletiesPokemonaIndeksu(String treneris, int tips) {
		String[] pokemonuVardi = (tips == 0) ? elektriskie : udens;

		return JOptionPane.showOptionDialog(null, treneris + ", izvēlies savu Pokemonu:", "Pokemona izvēle",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, pokemonuVardi, pokemonuVardi[0]);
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
				
				String rezultats;
				if (bojajumi == 0) {
					rezultats = "Garām! Uzbrukums netrāpīja.";
				} else {
				aktivais.aktivizetSpeju(pretinieks);
				
				rezultats = (aktivais.bijaKritisks() ? "Kritisks trieciens!\n" : "") + pretinieks.dabutVards()+ " saņem " + bojajumi + " bojājumus.";
				
				}	
				
				JOptionPane.showMessageDialog(null,
						aktivais.dabutVards() + " izmanto " + aktivais.dabutUzbrukumu(uzbrukums) + "!\n\n" + rezultats + "\n\n"
								+ p1.dabutVards() + ": " + p1.dabutDzivibas() + "/" + p1.dabutMaksDzivibas() + " DP"
								+ "\n" + p2.dabutVards() + ": " + p2.dabutDzivibas() + "/" + p2.dabutMaksDzivibas()
								+ " DP");
			}
			Pokemon pagaidu = aktivais;
			aktivais = pretinieks;
			pretinieks = pagaidu;
		}
		Pokemon uzvaretajs = p1.irDzivs() ? p1 : p2;
		JOptionPane.showMessageDialog(null,
				"Uzvarēja " + uzvaretajs.dabutTreneris() + " ar pokemonu " + uzvaretajs.dabutVards() + "!", "Uzvara!",
				JOptionPane.INFORMATION_MESSAGE);
	}

	public static void main(String[] args) {
		Pokedatnis spele = new Pokedatnis();
		spele.saktSpeli();
	}

}
