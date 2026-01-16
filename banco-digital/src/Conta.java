public class Conta {
    
    public Conta() {
        this.agencia = Conta.AGENCIAPADRAO;
        this.numero = SEQUENCIAL++;
    }
    private static int SEQUENCIAL = 1;
    protected static final int AGENCIAPADRAO = 0001;
    protected int agencia;
    protected int numero;
    protected double saldo;

    public void sacar(double valor) {
        this.saldo -= valor;

    }
    
    public void depositar(double valor) {
        this.saldo += valor;
    }

    public void transferir(double valor, Conta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);

    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }
    
    public double getSaldo() {
        return saldo;
    }

    public void imprimirExtrato() {
        System.out.println("Saldo: " + this.getSaldo());
    }
}
