public class Camera implements Eletronico{
    private String modelo;
    private double preco;
    private boolean statusLigado;

    public Camera(String modelo, double preco){
        this.modelo = modelo;
        this.preco = preco;
        this.statusLigado = false;
    }

    @Override
    public void ligar() {
        this.statusLigado = true;
    }

    @Override
    public void desligar() {
        this.statusLigado = false;
    }

    @Override
    public boolean verificarStatus() {
        if (this.statusLigado) {
            System.out.println("O aparelho está ligado");
        } else {
            System.out.println("O aparelho está desligado");
        }

        return statusLigado;
    }
}
