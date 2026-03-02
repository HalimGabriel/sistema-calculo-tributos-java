public class Vestuario implements Produtos {

    @Override
    public double imposto(double valor) {
        return valor * 0.025;
    }

}