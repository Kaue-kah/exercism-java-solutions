import java.util.Arrays;

class ResistorColor {
    public static final String[] colorResistors =
            {"black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white"};

    int colorCode(String color) {
        return Arrays.binarySearch(colorResistors, color);
    }

    String[] colors() {
        return colorResistors;
    }
}
