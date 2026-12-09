package Day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day3 {

    //Part1 probably the most inefficient way to solve this problem but it works ig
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

    //Part2 Even worse
    //TODO: Enhance algorithm
    public static int getTreeCountRotated() {
        List<List<String>> grid = readFileInput();
        int totalSquares = 0;
        List<Tree> trees = new ArrayList();

        for (int i = 0; i < grid.size(); i++) {
            List<String> row = grid.get(i);
            for (int j = 0; j < row.size(); j++) {
                if (row.get(j).equals("#")) {
                    trees.add(new Tree(j, i));
                }

            }
        }

        trees.stream().forEach(tree -> System.out.println(tree));
        System.out.println(trees.size());

        for (int i = 0; i < trees.size(); i++) {
            for (int j = i + 1; j < trees.size(); j++) {
                for (int k = j + 1; k < trees.size(); k++) {
                    for (int l = k + 1; l < trees.size(); l++) {
                        Tree t1 = trees.get(i);
                        Tree t2 = trees.get(j);
                        Tree t3 = trees.get(k);
                        Tree t4 = trees.get(l);

                        int d1 = (t2.x() - t1.x()) * (t2.x() - t1.x()) + (t2.y() - t1.y()) * (t2.y() - t1.y());
                        int d2 = (t3.x() - t1.x()) * (t3.x() - t1.x()) + (t3.y() - t1.y()) * (t3.y() - t1.y());
                        int d3 = (t4.x() - t1.x()) * (t4.x() - t1.x()) + (t4.y() - t1.y()) * (t4.y() - t1.y());
                        int d4 = (t3.x() - t2.x()) * (t3.x() - t2.x()) + (t3.y() - t2.y()) * (t3.y() - t2.y());
                        int d5 = (t4.x() - t2.x()) * (t4.x() - t2.x()) + (t4.y() - t2.y()) * (t4.y() - t2.y());
                        int d6 = (t4.x() - t3.x()) * (t4.x() - t3.x()) + (t4.y() - t3.y()) * (t4.y() - t3.y());

                        int dists[] = {d1, d2, d3, d4, d5, d6};

                        Arrays.sort(dists);

                        if (dists[0] > 0 &&
                                dists[0] == dists[1] &&
                                dists[1] == dists[2] &&
                                dists[2] == dists[3] &&
                                dists[4] == dists[5] &&
                                dists[4] == 2 * dists[0]) {
                            totalSquares++;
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
