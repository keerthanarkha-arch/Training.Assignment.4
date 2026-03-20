package assignmentm8;

public class longestword {
    public static void main(String[] args) {
        String str = "Java programming is interesting";
        String[] words = str.split(" ");

        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Longest word: " + longest);
    }
}

