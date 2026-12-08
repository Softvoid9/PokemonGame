package pakonte1;
import javax.swing.JOptionPane;

public class Pokedatnis {
	
	public void saktSpeli() {
        while (true) {
            String[] izveles = {
                "Spelet diviem speletajiem",
                "Iziet"
            };

            int izvele = JOptionPane.showOptionDialog(
                null,
                "Pokemonu spele",
                "Galvena izvelne",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                izveles,
                izveles[0]
            );

            if (izvele == 0) {
                speletDiviem();
            } else {
                break;
            }
        }
    }
	
	public static void main(String[] args) {
		

	}

}
