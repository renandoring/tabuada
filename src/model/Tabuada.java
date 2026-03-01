package model;

public class Tabuada implements ImprimeTabuada {

    private  int tabuada = 0;

    public int getTabuada() {
        return tabuada;
    }

    public void setTabuada(int tabuada) {
        this.tabuada = tabuada;
    }

    public Tabuada(int tabuada) {
        this.tabuada = tabuada;
    }

    public void imprimirTabuada(){
        for(int i = 1; i <= 10; i++){
            System.out.println(i + " x " + tabuada + " = " + tabuada * i);
       }
    }

    @Override
    public String toString() {
        return "Número escolhido: " + getTabuada();
    }
}
