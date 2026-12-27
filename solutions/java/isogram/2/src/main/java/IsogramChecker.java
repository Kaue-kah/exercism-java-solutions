import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

class IsogramChecker {

     boolean isIsogram(String phrase) {
        Set<Character> letters = new HashSet<>();

        for (char c : phrase.toLowerCase().toCharArray()){
            if (c != ' ' && c != '-'){
                if (!letters.add(c)) {
                    return false;
                }
            }
        }

        return true;
    }
}
