class ResistorColor {
    int colorCode(String color) {
        String[] colors = colors();
        return java.util.Arrays.asList(colors).indexOf(color);
    }

    String[] colors() {
        String[] colors = {"black",
                          "brown",
                          "red",
                          "orange",
                          "yellow",
                          "green",
                          "blue",
                          "violet",
                          "grey",
                          "white"};

        return colors;
    }
}
