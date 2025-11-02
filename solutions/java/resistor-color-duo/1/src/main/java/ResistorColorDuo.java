import java.util.*;

class ResistorColorDuo {
    int value(String[] colors) {
        List<String> bandColors = Arrays.asList("black",
                          "brown",
                          "red",
                          "orange",
                          "yellow",
                          "green",
                          "blue",
                          "violet",
                          "grey",
                          "white");

        int val = 0;

        val += bandColors.indexOf(colors[0]);
        val *= 10;
        val += bandColors.indexOf(colors[1]);

        return val;
    }
}
