import java.util.Locale;

class Bob {

    boolean isQuestion(String input){
        return (input.charAt(input.trim().length()-1) == '?');
    }

    boolean isYelling(String input){
        return input.equals(input.toUpperCase());
    }

    boolean isSilence(String input){
        return (input == null || input.isEmpty());
    }

    String hey(String input) {
        if (isQuestion(input) && isYelling(input))
            return "This is what he says if you yell a question at him.";
        if (isQuestion(input))
            return "Sure.";
        if (isYelling(input))
            return "Whoa, chill out!";
        if (isSilence(input))
            return "Fine. Be that way!";

        return "Whatever.";
    }

}