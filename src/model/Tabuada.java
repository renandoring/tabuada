package model;

public class Tabuada implements ImprimeTabuada {

    private  int tabuada;

    public int getTabuada() {
        return tabuada;
    }

    public void setTabuada(int tabuada) {
        this.tabuada = tabuada;
    }

    public void imprimirTabuada(){
        for(int i = 1; i <= 10; i++){
            System.out.println(i + " x " + tabuada + " = " + tabuada * i);
        }
    }
}
