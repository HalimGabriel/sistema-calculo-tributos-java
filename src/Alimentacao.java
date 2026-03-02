public class Alimentacao implements Produtos {

    @Override
    public double imposto(double valor) {
        return valor * 0.01;
    }

}