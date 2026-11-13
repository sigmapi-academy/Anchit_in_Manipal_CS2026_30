#include<stdio.h>

int main(int argc, char const *argv[])
{
    int a = 10, b= 20, c = 30, d = 40;

    int *p[4] = {&a, &b, &c, &d};

    int i;
    for(i = 0; i < 4; i++){
        printf("%d\n", *p[i]);
    }
    return 0;
}
