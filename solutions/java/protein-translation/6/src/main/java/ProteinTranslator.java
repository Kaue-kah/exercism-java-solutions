import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

class ProteinTranslator {

    private final String[] codons = {"AUG", "UUU", "UUC", "UUA", "UUG", "UCU", "UCC", "UCA", "UCG",
            "UAU", "UAC", "UGU", "UGC", "UGG"};

    private final String[] amimoAcids = {"Methionine", "Phenylalanine", "Phenylalanine", "Leucine", "Leucine", "Serine",
                                         "Serine", "Serine", "Serine", "Tyrosine", "Tyrosine", "Cysteine", "Cysteine",
                                        "Tryptophan"};

    List<String> translate(String rnaSequence) {


        ArrayList<String> sequence = new ArrayList<>();

        for (int i = 0; i < rnaSequence.length(); i+=3) {
            if (rnaSequence.substring(i).length() < 3)
                throw new IllegalArgumentException("Invalid codon");

            String codon = rnaSequence.substring(i,i+3);

            if (codon.equals("UAA") || codon.equals("UAG") || codon.equals("UGA")) break;

            int index = translateCodon(codon);

            if (index == -1)
                throw new IllegalArgumentException("Invalid codon");

            sequence.add(amimoAcids[translateCodon(codon)]);
        }

        return sequence;
    }

    int translateCodon(String codon){
        return Arrays.asList(codons).indexOf(codon);
    }
}
