import static java.lang.IO.*;

void main() {
    IO.println("---------- Taboada ----------");

    int num = Integer.parseInt(readln( "Digite o número da Tabuada: "));

    for(int i = 1; i <= 10; i++){
        IO.println(i + " X " + num + " = " + (i * num));

    }
    IO.println("---------- Fim da Taboada ----------");
}