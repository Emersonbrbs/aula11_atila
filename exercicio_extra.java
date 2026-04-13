import static java.lang.IO.readln;

void main() {

    int soma = 0;
    int maior = 0;
    int menor = 0;
    int pares = 0;
    int impares = 0;
    int i = 1;


    // 5 2 7 10 8 50 500 4 67 0
    for ( i = 1; i <= 10; i++) {
        int num = Integer.parseInt(readln("Digite um numero: "));
        soma += num; //653
        if(num % 2 == 0) {
            pares += 1;
        } else {
            impares += 1;
        }

        if(i == 1){
            maior = num;
            menor = num;
        }
        maior = num;
        menor = num;
        if(num > maior){
            maior = num;
        }
        if(num < num){
            menor = num;
        }
    }
    float media = (float) soma / 10;
    IO.println("Maior = " + maior);
    IO.println("Menor = " + menor);
    IO.println("Média = " + media);
    IO.println("soma = " + soma);
    IO.println("pares = " + pares);
    IO.println("impares = " + impares);




    float media = (float) soma / 10;

}






