#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int main() {
    int i, j, casos = 0, diamante;
    char lista[1010];
    scanf("%d", &casos);

    while(casos--){
        scanf("%s", lista);
        diamante = 0;
        for (i = 0; i < strlen(lista); i++) {
            if(lista[i] == '\0') {
                break;
            } 
            if (lista[i] == '<'){
                for (j = i; j < strlen(lista); j++){
                    if (lista[j] == '>') {
                        diamante++;
                        lista[j] = '0';
                        break;
                    }
                }
            }
        }
        printf("%d\n", diamante);
    }
    return 0;
}