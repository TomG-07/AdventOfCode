package day2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Day2 {

    private static String checkPoints = "roygbv";
    private static int maxSteps = 6;

    //Part 1
    public static int moveGivenFile(char[] fileInput) {

        int distanceTraveled = 0;
        String current = "r";
        for (char nextPos : fileInput) {
            int startingPoint = checkPoints.indexOf(current);
            int destinationPoint = checkPoints.indexOf(nextPos);

            int distance = destinationPoint - startingPoint;

            if (distance <= 0) {
                distanceTraveled += (maxSteps - Math.abs(distance));
            } else {
                distanceTraveled += distance;
            }

            current = String.valueOf(nextPos);
        }

        return distanceTraveled;
    }

    //Part 2
    public static char[] rearrangeFileInput(char[] fileInput) {
        char current = 'r';

        String result = "";
        List<Character> fileInputList = new String(fileInput)
                .chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.toCollection(ArrayList::new));


        while (!fileInputList.isEmpty()) {
            for (int i = 0; i < maxSteps; i++) {
                int possibleTravelDistance = (checkPoints.indexOf(current) - i + maxSteps) % maxSteps;
                Character possibleMove = checkPoints.charAt(possibleTravelDistance);

                if (fileInputList.contains(possibleMove)) {
                    result += possibleMove;
                    current = possibleMove;
                    fileInputList.remove(possibleMove);
                    break;
                }
            }
        }
        try (PrintWriter out = new PrintWriter("src/main/java/day2/Part2Result")){
            out.println(result);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return result.toCharArray() ;
    }


    public static char[] readTextFileInput(String path) {
        try {
            return Files.readString(Path.of(path))
                    .replaceAll("\\s+", "")
                    .toCharArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
