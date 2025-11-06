import java.util.Scanner;

public class CRCPolynomials {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] data = new char[100];
        char[] div = new char[30];
        char[] temp = new char[30];
        char[] quot = new char[100];
        char[] rem = new char[30];
        char[] div1 = new char[30];

        System.out.print("Enter data: ");
        String dataStr = sc.nextLine();
        System.arraycopy(dataStr.toCharArray(), 0, data, 0, dataStr.length());

        System.out.print("Enter divisor: ");
        String divStr = sc.nextLine();
        System.arraycopy(divStr.toCharArray(), 0, div, 0, divStr.length());

        int divlen = divStr.length();
        int datalen = dataStr.length();

        // Copy divisor into div1
        System.arraycopy(div, 0, div1, 0, divlen);

        // Append r zeros to data (r = divlen-1)
        for (int i = 0; i < divlen - 1; i++) {
            data[datalen + i] = '0';
        }

        // Copy first divlen bits into temp
        for (int i = 0; i < divlen; i++) {
            temp[i] = data[i];
        }

        // Division
        for (int i = 0; i < datalen; i++) {
            quot[i] = temp[0];
            if (quot[i] == '1') {
                for (int j = 0; j < divlen; j++) {
                    temp[j] = (temp[j] == div1[j]) ? '0' : '1'; // XOR
                }
            }
            // Shift left temp by 1, bring next data bit
            for (int j = 0; j < divlen - 1; j++) {
                temp[j] = temp[j + 1];
            }
            temp[divlen - 1] = data[i + divlen];
        }

        // Remainder
        for (int i = 0; i < divlen - 1; i++) {
            rem[i] = temp[i];
        }

        System.out.print("Quotient is: ");
        for (int i = 0; i < datalen; i++) {
            System.out.print(quot[i]);
        }
        System.out.println();

        System.out.print("Remainder is: ");
        for (int i = 0; i < divlen - 1; i++) {
            System.out.print(rem[i]);
        }
        System.out.println();

        // Append remainder to original data
        System.out.print("Final data is: ");
        for (int i = 0; i < datalen; i++) {
            System.out.print(data[i]);
        }
        for (int i = 0; i < divlen - 1; i++) {
            System.out.print(rem[i]);
        }
        System.out.println();

        sc.close();
    }
}
