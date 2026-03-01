import model.Tabuada;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Tabuada impressaoTabuada = new Tabuada(5);
        Tabuada impressaoTabuada2 = new Tabuada(2);
        Tabuada impressaoTabuada3 = new Tabuada(10);

        ArrayList<Tabuada> tabuadas = new ArrayList<Tabuada>();

        tabuadas.add(impressaoTabuada);
        tabuadas.add(impressaoTabuada2);
        tabuadas.add(impressaoTabuada3);

        //System.out.println(tabuadas.get(0));

        //Displays the selected number
        //impressaoTabuada.imprimirTabuada();

        for (Tabuada tabuada : tabuadas) {
            System.out.println(tabuada.toString());
            System.out.println("\n");
            tabuada.imprimirTabuada();
        }
    }
}