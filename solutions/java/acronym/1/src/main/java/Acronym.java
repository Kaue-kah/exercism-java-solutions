class Acronym {

    private String phrase;

    Acronym(String phrase) {
        this.phrase= phrase;
    }

    String get() {
        String[] words = phrase.split("[ -]+");

        StringBuilder phraseAcronym = new StringBuilder();
        for (String s : words) {
            phraseAcronym.append(s.charAt(0));
        }

        return phraseAcronym.toString().toUpperCase();
    }

}

