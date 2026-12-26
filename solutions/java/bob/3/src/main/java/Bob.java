import java.util.Locale;

class Bob {

    boolean isQuestion(String input){
        return (input.charAt(input.trim().length()-1) == '?');
    }

    boolean isYelling(String input){
        return  input.chars().anyMatch(Character::isLetter) &&
                input.equals(input.toUpperCase());
    }

    boolean isSilence(String input){
        return (input == null || input.isBlank());
    }

    String hey(String input) {
        if (isSilence(input))
            return "Fine. Be that way!";
        if (isQuestion(input) && isYelling(input))
            return "Calm down, I know what I'm doing!" ;
        if (isQuestion(input))
            return "Sure.";
        if (isYelling(input))
            return "Whoa, chill out!";

        return "Whatever.";
    }

}