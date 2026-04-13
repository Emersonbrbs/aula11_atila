import static java.lang.IO.*;

void main() {
    IO.println("-------- Tabuada --------");

    //int num = IO.print("Digite o numero da tabuada: ");

    int num = Integer.parseInt(readln("Digite o numero da tabuada: "));

    // Vamos usar o loop while - enquanto
    // Valor inicial do loop
    int i = 1;
    while (i <= 10) {
        IO.println(i + " X " + num + " = " + (i * num));
        i++;

    }
    IO.println("-------- Fim da Tabuada --------");
}