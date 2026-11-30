package model;

import java.util.Comparator;

/** Ordem do ranking de cursos de uma área. */
public class ComparadorDesempenho implements Comparator<Curso> {
    /** Maior média primeiro; no empate, a ordem natural do curso (nome e código). */
    @Override
    public int compare(Curso c1, Curso c2) {
        double media1 = c1.calcularMedia();
        double media2 = c2.calcularMedia();

        if (media1 > media2) return -1;
        if (media1 < media2) return 1;

        return c1.compareTo(c2);
    }
}
