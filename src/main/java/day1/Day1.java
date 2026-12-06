package day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class Day1 {

    public static int[] getMostCommonIDs() {
        int[] iDs = readTextFileInput();
        int maxIdAmount = 3;
        int[] mostCommonIDs = new int[maxIdAmount];
        int currHighestIdIteration = 0;

        Map<Integer, Integer> idMap = new HashMap<>();

        for (int iD : iDs) {
            if (!idMap.containsKey(iD)) {
                idMap.put(iD, 1);
            } else {
                idMap.put(iD, idMap.get(iD) + 1);
            }
        }

        while (currHighestIdIteration < maxIdAmount) {
            int currHighestid = Collections.max(idMap.entrySet(), Map.Entry.comparingByValue()).getKey(); //Method can be changed to min for part 2 of Day 1 (get 3 least common IDs)
            mostCommonIDs[currHighestIdIteration] = currHighestid;
            idMap.remove(currHighestid);
            currHighestIdIteration++;

        }
        return mostCommonIDs;
    }

    public static int getMultiplicationResult(int[] mostCommonIds) {
        int result = 1;
        for (int mostCommonId : mostCommonIds) {

            result *= mostCommonId;
        }
        return result;
    }

    private static int[] readTextFileInput() {
        try (Stream<String> lines = Files.lines(Paths.get("src/main/resources/Day1Input.txt"))) {
            return lines
                    .filter(line -> !line.isBlank())
                    .mapToInt(line -> Integer.parseInt(line.trim()))
                    .toArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
