package model;

import java.util.ArrayList;
import java.util.List;

public class Tabuada implements ImprimeTabuada {

    private  int tabuada = 0;
    private List<String> resultados; //NOVA LISTA PARA GUARDAR OS RESULTADOS

    public List<String> getResultados() {
        return resultados;
    }

    public int getTabuada() {
        return tabuada;
    }

    public void setTabuada(int tabuada) {
        this.tabuada = tabuada;
    }

    public Tabuada(int tabuada) {
        this.tabuada = tabuada;
        this.resultados = new ArrayList<String>();
    }

    public void imprimirTabuada(){
        for(int i = 1; i <= 10; i++){
            int resultado = tabuada * i;
            String linha = tabuada + " x " + i + " = " + resultado;
            System.out.println(linha);
            resultados.add(linha);//GUARDA CADA LINHA IMPRESSA NO ARRAY RESULTADOS
       }
    }

    @Override
    public String toString() {
        return "Número escolhido: " + getTabuada();
    }
}
