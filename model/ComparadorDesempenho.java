package model;

import java.util.Comparator;

public class ComparadorDesempenho implements Comparator<Curso> {
    public int compare(Curso c1, Curso c2) {
        double media1 = c1.calcularMedia();
        double media2 = c2.calcularMedia();

        if (media1 > media2) return -1;
        if (media1 < media2) return 1;

        return c1.compareTo(c2);
    }
}
