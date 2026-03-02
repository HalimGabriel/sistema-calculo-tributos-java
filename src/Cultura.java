public class Cultura implements Produtos {

    @Override
    public double imposto(double valor) {
        return valor * 0.04;
    }

}