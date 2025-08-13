import java.util.Arrays;

public class dna {
//A program to check a String of DNA for a specific protein.

  public static void checkIfProtein(String dna) {
      int indexStart = dna.indexOf("ATG");
      int indexStop = dna.indexOf("TGA");
      if (indexStart != -1 && indexStop != -1) {
	System.out.println("Has the start-stop markers.");
        String protein = dna.substring(indexStart + 3, indexStop);
	if (protein.length() % 3 == 0) {
	  System.out.println("Protein found: " + protein);
	} else {
	  System.out.println("No protein found.");
        }
      }
  }

  public static void main(String[] args) {

    //  -. .-.   .-. .-.   .

    //    \   \ /   \   \ /

    //   / \   \   / \   \

    //  ~   `-~ `-`   `-~ `-

    String dna1 = "ATGCGATACGCTTGA";
    String dna2 = "ATGCGATACGTGA";
    String dna3 = "ATTAATATGTACTGA";

    String[] strandsOfDna = {dna1, dna2, dna3};

    for (String dna : strandsOfDna) {
      System.out.println("Length of strand: " + dna.length());
      System.out.println("Index of start condon: " + dna.indexOf("ATG"));
      System.out.println("Index of stop condon: " + dna.indexOf("TGA"));
      checkIfProtein(dna);
    }
  }
}
