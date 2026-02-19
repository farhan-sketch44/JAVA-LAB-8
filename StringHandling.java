import java.util.Scanner;

class StringHandling {

    // i) Convert to Upper Case
    static String toUpper(String s) {
        return s.toUpperCase();
    }

    // ii) Reverse string
    static String reverse(String s) {
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }
        return rev;
    }

    // iii) Insert one string into another (at end)
    static String insert(String s1, String s2) {
        return s1 + s2;
    }

    // iv) Check character position
    static void checkChar(String s, char ch) {
        int pos = s.indexOf(ch);
        if (pos != -1)
            System.out.println("Character found at position: " + (pos + 1));
        else
            System.out.println("Character not found");
    }

    // v) Check palindrome
    static void palindrome(String s) {
        String rev = reverse(s);
        if (s.equalsIgnoreCase(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }

    // vi) Count words, vowels, consonants
    static void countAll(String s) {
        int words = s.split(" ").length;
        int vowels = 0, consonants = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);

        System.out.println("Upper Case: " + toUpper(s1));
        System.out.println("Reverse: " + reverse(s1));
        System.out.println("After Insertion: " + insert(s1, s2));
        checkChar(s1, ch);
        palindrome(s1);
        countAll(s1);

        sc.close();
    }
}
