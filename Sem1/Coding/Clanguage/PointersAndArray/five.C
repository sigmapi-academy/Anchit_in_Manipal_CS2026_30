#include<stdio.h>

int main(int argc, char const *argv[])
{
    int a[2][3][4] = {
			{
				{1, 2, 3, 4},
				{5, 6, 7, 8},
				{9, 10, 11, 12}
			},
			{
				{13, 14, 15, 16},
				{17, 18, 19, 20},
				{21, 22, 23, 24}
			}
	};
    int (*p)[3][4] = a;
    printf("\n3D Array elements: \n");
    int i, j, k;
    for(i = 0; i < 2; i++){
        printf("\nBlock %d\n", i);
        for(j = 0; j < 3; j++){
            for(k = 0; k < 4; k++){
                printf("%d\t", *(*(*(p+i)+j)+k));
            }
            printf("\n");
        }
    }
    return 0;
}
