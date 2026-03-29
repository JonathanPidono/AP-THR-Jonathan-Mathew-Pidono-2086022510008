package Question2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class question2 {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String detectiveName = scanner.nextLine();
        String names = scanner.nextLine();
        String[] tokens = names.trim().split(" ");

        Queue<String> suspects = new LinkedList<>();
        for (int i = 0; i < tokens.length; i++) suspects.add(tokens[i]);

        Stand detective = null;
        switch (detectiveName) {
            case "Jotaro":  
                detective = new Jotaro(); break;
            case "Okuyasu": 
                detective = new Okuyasu(); break;
            case "Koichi":  
                detective = new Koichi(); break;
            case "Rohan":
                detective = new Rohan();  break;
            case "Josuke":  
                detective = new Josuke(); break;
        }

        Stack<String> arrested = detective.arrest(suspects);

        if (arrested.isEmpty()) {
            System.out.println(detectiveName + " exposed no one.");
            System.out.println("Arrested: " + arrested);
        } else {
            System.out.println(detectiveName + " exposed someone!");
            System.out.println("Arrested: " + arrested);
        }

        scanner.close();
    }

    static class Stand{
        public boolean expose(String name) { 
            return false; 
        }

        public Stack<String> arrest(Queue<String> suspects) {
            String[] names = suspects.toArray(new String[0]);
            Stack<String> arrested = new Stack<>();
            for (int i = 0; i < names.length; i++) {
                if (expose(names[i])) arrested.push(names[i]);
            }
            return arrested;
        }
    }

    static class Jotaro extends Stand {
        @Override
        public boolean expose(String name) { 
            return name.length() <= 3; 
        }
    }

    static class Okuyasu extends Stand {
        @Override
        public boolean expose(String name) {
            for (int i = 0; i < name.length() - 1; i++) {
                if (name.charAt(i) == name.charAt(i + 1)) return true;
            }
            return false;
        }
    }

    static class Koichi extends Stand {
        @Override
        public boolean expose(String name) {
            int vowels = 0;
            for (int i = 0; i < name.length(); i++) {
                if ("aeiou".indexOf(name.charAt(i)) >= 0) vowels++;
            }
            return vowels >= 3;
        }
    }

    static class Rohan extends Stand {
        @Override
        public boolean expose(String name) {
            int l = 0, r = name.length() - 1;
            while (l < r) {
                if (name.charAt(l++) != name.charAt(r--)) return false;
            }
            return true;
        }
    }

    static class Josuke extends Stand {
        @Override
        public boolean expose(String name) {
            return !name.isEmpty() && name.charAt(0) == 'k';
        }
    }

}