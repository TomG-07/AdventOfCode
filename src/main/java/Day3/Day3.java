package Day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day3 {

    //Part2 probably the most inefficient way to solve this problem but it works ig
    public static int getTreeCount() {
        List<List<String>> grid = readFileInput();
        int totalSquares = 0;
        int height;
        int width;

        for (int row1 = 0; row1 < grid.size(); row1++) {
            for (int row2 = row1 + 1; row2 < grid.size(); row2++) {
                List<String> lineA = grid.get(row1);
                List<String> lineB = grid.get(row2);

                for (int col1 = 0; col1 < lineA.size(); col1++) {
                    for (int col2 = col1 + 1; col2 < lineA.size(); col2++) {
                        if (lineA.get(col1).equals("#") && lineA.get(col2).equals("#") && lineB.get(col1).equals("#") && lineB.get(col2).equals("#")) {
                            height = col2 - col1;
                            width = row2 - row1;
                            if (height == width) {
                                totalSquares++;
                            }

                        }

                    }
                }


            }

        }

        return totalSquares;
    }


    public static List<List<String>> readFileInput() {
        try (Stream<String> lines = Files.lines(Path.of("src/main/resources/Day3Input.txt"))) {
            return lines
                    .filter(line -> !line.isEmpty())
                    .map(line -> Arrays.asList(line.split("")))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
