import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Tabuada;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //CHAMADA JSON E TTO DE UPPERCASE
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .disableHtmlEscaping() //DESABILITA O ESCAPING DO HTML O SINAL DE =, DEIXA DE SER \u003d
                .setPrettyPrinting()
                .create();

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

        try (FileWriter escreva = new FileWriter("tabuadas.json")) {
            escreva.write(gson.toJson(tabuadas));
            escreva.close();
            System.out.println("Tabuadas salvo com sucesso!");
        } catch (IOException ex) {
            System.out.println("Erro na hora de salvar!" + ex.getMessage());
        }

    }
}