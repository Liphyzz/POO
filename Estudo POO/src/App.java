import view.CursoView;

public class App {
    public static void main(String[] args) throws Exception {
        // Instanciando objeto das classes

        //Pessoa pes1 = new Pessoa("Fulano", "123.456.789.00", "10/10/1010");
        //pes1.exibirInfo();
        //NÃO É MAIS POSSÍVEL (CLASSE PESSOA SE TORNOU ABSTRATA)↑

        new CursoView().menu();

    }
}

