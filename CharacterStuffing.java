import java.util.Scanner;

public class CharacterStuffing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] flag = { 'f', 'l', 'a', 'g' };
        char[] data = new char[100];
        char[] frame = new char[200]; // bigger size to hold stuffed data

        System.out.println("Enter the input string:");
        String input = sc.nextLine();
        data = input.toCharArray();
        int n = data.length;

        // Add start flag
        int j = 0;
        for (int i = 0; i < 4; i++) {
            frame[j++] = flag[i];
        }

        for (int i = 0; i < n; i++) {
            // Check for "flag"
            if (i + 3 < n && data[i] == 'f' && data[i + 1] == 'l' && data[i + 2] == 'a' && data[i + 3] == 'g') {
                frame[j++] = 'e';
                frame[j++] = 's';
                frame[j++] = 'c';
                i += 3; // skip the next 3 chars since we processed "flag"
            }
            // Check for "esc"
            else if (i + 2 < n && data[i] == 'e' && data[i + 1] == 's' && data[i + 2] == 'c') {
                frame[j++] = 'e';
                frame[j++] = 's';
                frame[j++] = 'c';
                i += 2; // skip the next 2 chars
            }
            else {
                frame[j++] = data[i];
            }
        }

        // Add end flag
        for (int i = 0; i < 4; i++) {
            frame[j++] = flag[i];
        }

        System.out.print("String after stuffing is: ");
        for (int i = 0; i < j; i++) {
            System.out.print(frame[i]);
        }

        sc.close();
   }
}
