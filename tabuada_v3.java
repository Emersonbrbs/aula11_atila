import static java.lang.IO.*;

void main() {
    IO.println("---------- Taboada ----------");

    int num = Integer.parseInt(readln("Digite o número da Tabuada: "));

    int i = 1;

    do {

        IO.println(i + " X " + num + " = " + (i * num));
        i++;

    } while (i <= 10);
    IO.println("---------Fim da Taboada ----------");
}


