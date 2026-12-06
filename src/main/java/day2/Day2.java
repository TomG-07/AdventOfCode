package day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {

    private static String checkPoints = "roygbv";
    private static int maxSteps = 6;
    private static char[] fileInput = readTextFileInput();

    public static int move() {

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


    private static char[] readTextFileInput() {
        try {
            return Files.readString(Path.of("src/main/resources/Day2Input.txt"))
                    .replaceAll("\\s+", "")
                    .toCharArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
