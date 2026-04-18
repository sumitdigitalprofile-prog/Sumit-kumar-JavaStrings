public class StringPractice {
    public static void main(String[] args) {

        // Declaring and initializing two String variables
        String firstName = "sumit";
        String lastName  = "kumar";

        // 1. length() - get the number of characters
        System.out.println("Length of firstName: " + firstName.length());
        // Output: 4

        // 2. concat() - join two strings together
        String fullName = firstName.concat(" ").concat(lastName);
        System.out.println("Full name (concat): " + fullName);
        // Output: john doe

        // 3. toUpperCase() and toLowerCase()
        System.out.println("Uppercase: " + fullName.toUpperCase());
        // Output: JOHN DOE
        System.out.println("Lowercase: " + fullName.toLowerCase());
        // Output: john doe

        // 4. substring() - extract part of a string
        String greeting = "Hello, World!";
        System.out.println("Substring (0 to 5): " + greeting.substring(0, 5));
        // Output: Hello

        // 5. equals() and equalsIgnoreCase()
        String name1 = "Java";
        String name2 = "java";
        System.out.println("equals(): "           + name1.equals(name2));
        // Output: false
        System.out.println("equalsIgnoreCase(): " + name1.equalsIgnoreCase(name2));
        // Output: true

        // 6. replace() - replace characters or substrings
        String sentence = "I love cats and cats love me.";
        String replaced = sentence.replace("cats", "dogs");
        System.out.println("After replace(): " + replaced);
        // Output: I love dogs and dogs love me.

        // 7. charAt() - get a character at a specific index
        String word = "Programming";
        System.out.println("charAt(0): " + word.charAt(0));
        // Output: P
        System.out.println("charAt(4): " + word.charAt(4));
        // Output: r
    }
}
