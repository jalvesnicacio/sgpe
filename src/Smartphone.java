public class Smartphone implements Eletronico, Conectavel{
    private String modelo;
    private double preco;
    private boolean statusLigado;
    private String redeConectada;

    public Smartphone(String modelo, double preco){
        this.modelo = modelo;
        this.preco = preco;
        this.statusLigado = false;
        this.redeConectada = "";
    }
    @Override
    public void conectar(String rede) {
        if(this.statusLigado){
            this.redeConectada = rede;
            System.out.println("Smartphone modelo " + this.modelo + "conectado à rede "+ this.redeConectada);
        }
        else{
            System.out.println("O aparelho encontra-se desligado");
        }
    }

    @Override
    public void desconectar() {
        if(this.statusLigado){
            this.redeConectada = "";
            System.out.println("Smartphone modelo " + this.modelo + "está offline.");
        }
        else{
            System.out.println("O aparelho encontra-se desligado");
        }
    }

    @Override
    public boolean estaConectado() {
        if (this.redeConectada.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public void ligar() {
        this.statusLigado = true;
        System.out.println("Smartphone ligado: " + this.modelo);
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
