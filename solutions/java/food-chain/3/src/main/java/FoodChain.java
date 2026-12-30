class FoodChain {

    private static final String[] animals = {"fly", "spider", "bird", "cat", "dog", "goat", "cow"};

    private static final String [] sheSwallowed = {"She swallowed the spider to catch the fly.",
            "She swallowed the bird to catch the spider that wriggled and jiggled and tickled inside her.",
            "She swallowed the cat to catch the bird.",
            "She swallowed the dog to catch the cat.",
            "She swallowed the goat to catch the dog.",
            "She swallowed the cow to catch the goat."};

    private static final String[] animalPhrase = { "It wriggled and jiggled and tickled inside her.",
            "How absurd to swallow a bird!",
            "Imagine that, to swallow a cat!",
            "What a hog, to swallow a dog!",
            "Just opened her throat and swallowed a goat!",
            "I don't know how she swallowed a cow!"
    };


    private String regularVerse(int n){
        StringBuilder currentVerse = new StringBuilder();

        currentVerse.append("I know an old lady who swallowed a ").append(animals[n-1]).append(".\n");

        if(n>1)
            currentVerse.append(animalPhrase[n-2]).append("\n");

        if (n >= 2){
            for (int i = n; i > 1; i--){
                currentVerse.append(sheSwallowed[i-2]).append("\n");
            }
        }

        currentVerse.append("I don't know why she swallowed the fly. Perhaps she'll die.");

        return currentVerse.toString();
    }

    private String finalVerse(){
        return "I know an old lady who swallowed a horse.\n" +
                "She's dead, of course!";
    }

    String verse(int verse) {
        if (verse >= 1 && verse <= 7)
            return regularVerse(verse);
        if (verse == 8)
            return finalVerse();

        return "";
    }

    String verses(int startVerse, int endVerse) {
        StringBuilder currentVerses = new StringBuilder();

        for (int i = startVerse; i <= endVerse; i++){
            currentVerses.append(verse(i));

            if (i < endVerse)
                currentVerses.append("\n\n");
        }

        return currentVerses.toString();
    }
}












