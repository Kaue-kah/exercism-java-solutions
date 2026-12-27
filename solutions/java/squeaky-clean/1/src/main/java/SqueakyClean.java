class SqueakyClean {

    static String underscores(String phrase){
        return phrase.replace(" ","_");
    }

    static String camelCase (String phrase){
        String[] words = phrase.split("-");

        StringBuilder cleanWord = new StringBuilder();

        cleanWord.append(words[0]);

        for (int i = 1; i < words.length; i++){
            if (cleanWord.isEmpty()) continue;

            cleanWord.append(Character.toUpperCase(words[i].charAt(0)));
            cleanWord.append(words[i].substring(1));
        }

        return cleanWord.toString();
    }

    static String convertLeetSpeak(String phrase){
        return phrase.replace('4','a')
                    .replace('3', 'e')
                    .replace('0', 'o')
                    .replace('1','l')
                    .replace('7', 't');
    }

    static String lettersFilter(String phrase){
        StringBuilder phraseOnlyLetters = new StringBuilder();
        for(char c : phrase.toCharArray()){
            if (Character.isLetter(c) || c == '_')
                phraseOnlyLetters.append(c);
        }

        return phraseOnlyLetters.toString();
    }

    static String clean(String identifier) {
        return lettersFilter(convertLeetSpeak(camelCase(underscores(identifier))));
    }
}
