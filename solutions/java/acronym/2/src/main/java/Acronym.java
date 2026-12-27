class Acronym {

    private String phrase;

    Acronym(String phrase) {
        this.phrase= phrase;
    }

    String get() {
        String[] words = phrase.split("[ -]+");

        StringBuilder phraseAcronym = new StringBuilder();
        for (String s : words) {
            for (char c : s.toCharArray()){
                if (Character.isLetter(c)) {
                    phraseAcronym.append(c);
                    break;
                }
            }
        }

        return phraseAcronym.toString().toUpperCase();
    }

}

