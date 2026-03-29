package Question1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class question1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine().trim();

        String[] result = processPairs(input);

        if (result.length > 0) {
            System.out.println(Arrays.toString(result));
        }
        
        scanner.close();
    }

    private static final String[] monthsOrder = {
        "january","february","march","april","may","june",
        "july","august","september","october","november","december"
    };

    private static int getMonthOrder(String month) {
        for (int i = 0; i < monthsOrder.length; i++) {
            if (monthsOrder[i].equalsIgnoreCase(month)) {
                return i + 1;
            }
        }
        return -1;
    }

    public static String[] processPairs(String input) {
        String[] words = input.trim().split("\\s+");

        if (words.length % 2 != 0) {
            System.out.println("Jumlah kata harus genap (berpasangan)!");
            return new String[0];
        }

        for (int i = 1; i < words.length; i += 2) {
            if (getMonthOrder(words[i]) == -1) {
                System.out.println("'" + words[i] + "' bukan nama bulan yang valid!");
                return new String[0];
            }
        }

        Stack<String[]> pairStack = new Stack<>();
        for (int i = 0; i + 1 < words.length; i += 2) {
            pairStack.push(new String[]{words[i], words[i + 1]});
        }

        List<String[]> poppedPairs = new ArrayList<>();
        while (!pairStack.isEmpty()) {
            poppedPairs.add(pairStack.pop());
        }

        poppedPairs.sort((a, b) -> {
            int monthA = getMonthOrder(a[1]);
            int monthB = getMonthOrder(b[1]);
            return Integer.compare(monthA, monthB);
        });

        Stack<String> resultStack = new Stack<>();
        for (String[] pair : poppedPairs) {
            resultStack.push(pair[0]);
            resultStack.push(pair[1]);
        }

        String[] result = new String[resultStack.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = resultStack.pop();
        }

        return result;
    }
}