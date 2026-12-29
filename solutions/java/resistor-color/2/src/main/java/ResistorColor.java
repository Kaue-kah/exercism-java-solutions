import java.util.Arrays;

class ResistorColor {
    public static final String[] colorResistors =
            {"black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white"};

    int colorCode(String color) {
        for(int i = 0; i < colorResistors.length; i++){
            if (colorResistors[i].equalsIgnoreCase(color))
                return i;
        }
        return -1;
    }

    String[] colors() {
        return colorResistors;
    }
}
