public class AsciiTranslator {
  /** Converts each character to its 8-bit ASCII code, separated by spaces. */
    public static String toBinary(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c > 127) {
                throw new IllegalArgumentException("Not an ASCII character: " + c);
            }
            String bits = Integer.toBinaryString(c);
            // Pad with leading zeros to make 8 bits
            String padded = String.format("%8s", bits).replace(' ', '0');

            if (i > 0) {
                result.append(' ');
            }
            result.append(padded);
        }
        return result.toString();
    }

    public static void main(String[] args) {
         Scanner = new Scanner(System.in);
        System.out.println("=== ASCII Binary Translator ===");

        while (true) {
            System.out.print("\nEnter letters or numbers (or 'exit' to quit): ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                System.out.println("Binary: " + toBinary(input));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }  
    
}
