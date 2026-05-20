public static void main(String[] args) {
    double[] tetas = {0.0, 0.0, 0.0};
    double alpha = 0.1;

    Perceptron perceptron = new Perceptron(tetas, alpha);

    int[][] atributos = {
            {1, 0, 0},
            {1, 0, 1},
            {1, 1, 0},
            {1, 1, 1}
    };

    int[] respostas = {0, 0, 1, 1};

    System.out.println("Treinamento");
    System.out.println("Alpha: " + alpha);
    System.out.println("Tetas iniciais: t0=0.0, t1=0.0, t2=0.0");

    perceptron.treinar(atributos, respostas, 2);
}