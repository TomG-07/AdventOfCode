package Day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Day4 {

    //Abomination of code
    //Part1 and Part2 - Switch Input Method
    public static int getMinInputs() {
        int minPrinterInputs = 0;
        List<String> barcodes = readFileInputOneLine();

        for (String barcode : barcodes) {
            for (int j = 1; j <= barcode.length(); j++) {
                List<String> chunks = new ArrayList<>();
                for (int k = 0; k < barcode.length(); k += j) {
                    int end = Math.min(barcode.length(), k + j);
                    chunks.add(barcode.substring(k, end));

                }
                if (allMatchUpToShortest(chunks)) {
                    minPrinterInputs += chunks.get(0).length();
                    break;
                }
            }
        }

        return minPrinterInputs;
    }

    private static boolean allMatchUpToShortest(List<String> list) {
        if (list == null || list.size() <= 1) {
            return true;
        }

        int maxLen = list.get(0).length();

        for (int i = 0; i < maxLen; i++) {
            char expected = '?';
            for (String s : list) {
                if (i >= s.length()) {
                    continue;
                }
                char current = s.charAt(i);
                if (current == '?') {
                    continue;
                }
                if (expected == '?') {
                    expected = current;
                } else if (current != expected) {
                    return false;
                }
            }
        }

        return true;
    }


    public static List<String> readFileInputEachLine() {
        try (Stream<String> lines = Files.lines(Paths.get("src/main/resources/Day4Input.txt"))) {
            return lines.map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<String> readFileInputOneLine(){
        List<String> oneLine = new ArrayList<>();
        try {
            String content = Files.readString(Paths.get("src/main/resources/Day4Input.txt"))
                    .replaceAll("\\R", "");
            oneLine.add(content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return oneLine;
    }

}


