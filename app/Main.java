package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = Entrada.abrirEntrada();

        Sistema s = new Sistema();
        boolean carregou = Entrada.carregar(s);

        int op = Entrada.menu(input);

        while (op != 0) {
            switch(op) {
                case 1:
                    boolean alterou = Entrada.menu_cadastro(s, input);
                    if (alterou && carregou) Entrada.salvar(s);
                    break;
                case 2:
                    Entrada.menu_relatorios(s, input);
                    break;
            }
            op = Entrada.menu(input);
        }

        Entrada.fecharEntrada(input);
    }
}
