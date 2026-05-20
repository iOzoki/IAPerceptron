public class Perceptron {
    private double[] tetas;
    private double alpha;

    public Perceptron(double[] valoresTetas, double valorAlpha) {
        this.tetas = valoresTetas;
        this.alpha = valorAlpha;
    }

    public void treinar(int[][] exemp, int[] gab, int ciclos) {
        for (int c = 1; c <= ciclos; c++) {
            System.out.println("\nCiclo " + c);

            for (int i = 0; i < exemp.length; i++) {
                int[] x = exemp[i];
                int y = gab[i];

                double soma = 0;
                for (int j = 0; j < tetas.length; j++) {
                    soma += tetas[j] * x[j];
                }

                int estimar = soma > 0 ? 1 : 0;
                int erro = y - estimar;

                System.out.println("Entrada " + (i + 1) + " (x1=" + x[1]
                        + ", x2=" + x[2] + "): soma = " + soma + " -> h(x) = "
                        + estimar + " | y = " + y + " | Erro = " + erro + " | Tetas: t0="
                        + tetas[0] + ", t1=" + tetas[1] + ", t2=" + tetas[2]);

                if (erro != 0) {
                    for (int j = 0; j < tetas.length; j++) {
                        tetas[j] += alpha * erro * x[j];
                    }
                    System.out.print(" Atualizou -> ");
                } else {
                    System.out.print(" Manteu -> ");
                }

                System.out.println("Tetas: t0=" + tetas[0] + ", t1=" + tetas[1] + ", t2=" + tetas[2]);
            }
        }
    }


}