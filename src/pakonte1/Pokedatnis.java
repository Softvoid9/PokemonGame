package pakonte1;

import javax.swing.JOptionPane;

public class Pokedatnis {
	public void saktSpeli() {
		while (true) {
			String[] izveles = { "Spēlēt diviem spēlētājiem", "Iziet" };

			int izvele = JOptionPane.showOptionDialog(null, "Pokemonu spēle", "Galvenā izvēlne",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

			if (izvele == 0) {
				speletDiviem();
			} else {
				break;
			}
		}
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
		 
	 }

	public static void main(String[] args) {
		  Pokedatnis spele = new Pokedatnis();
	      spele.saktSpeli();
	}

}
