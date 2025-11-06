#include <stdio.h>
#include <string.h>

int main() {
    char data[100], div[30], temp[30], quot[100], rem[30], div1[30];
    int datalen, divlen, i, j;

    printf("Enter data: ");
    scanf("%s", data);

    printf("Enter divisor: ");
    scanf("%s", div);

    datalen = strlen(data);
    divlen = strlen(div);

    // Copy divisor into div1
    strcpy(div1, div);

    // Append r zeros to data (r = divlen-1)
    for (i = 0; i < divlen - 1; i++) {
        data[datalen + i] = '0';
    }
    data[datalen + divlen - 1] = '\0';

    // Copy first divlen bits into temp
    for (i = 0; i < divlen; i++) {
        temp[i] = data[i];
    }

    // Division
    for (i = 0; i < datalen; i++) {
        quot[i] = temp[0];
        if (quot[i] == '1') {
            for (j = 0; j < divlen; j++) {
                temp[j] = (temp[j] == div1[j]) ? '0' : '1'; // XOR
            }
        }
        // Shift left temp by 1, bring next data bit
        for (j = 0; j < divlen - 1; j++) {
            temp[j] = temp[j + 1];
        }
        temp[divlen - 1] = data[i + divlen];
    }

    // Remainder
    for (i = 0; i < divlen - 1; i++) {
        rem[i] = temp[i];
    }

    printf("Quotient is: ");
    for (i = 0; i < datalen; i++) {
        printf("%c", quot[i]);
    }
    printf("\n");

    printf("Remainder is: ");
    for (i = 0; i < divlen - 1; i++) {
        printf("%c", rem[i]);
    }
    printf("\n");

    printf("Final data is: ");
    for (i = 0; i < datalen; i++) {
        printf("%c", data[i]);
    }
    for (i = 0; i < divlen - 1; i++) {
        printf("%c", rem[i]);
    }
    printf("\n");

    return 0;
}
