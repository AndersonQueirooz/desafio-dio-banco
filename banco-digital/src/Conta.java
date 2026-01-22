public class Conta {
    
    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.agencia = Conta.AGENCIAPADRAO; // Inicializa a agência com o valor padrão
        this.numero = SEQUENCIAL++; // Atribui o número sequencial e incrementa para a próxima conta
    }
    private static int SEQUENCIAL = 1; // Atributo estático para gerar números sequenciais para a conta
    protected static final int AGENCIAPADRAO = 0001; // Atributo estático para agência padrão
    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;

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

    protected void imprimirInfosComuns() {
        System.out.println("=== Extrato Conta Poupança ===");
        System.out.println(String.format("Titular: %s", this.cliente.getNome()));
        System.out.println(String.format("Agência: %d", this.getAgencia()));
        System.out.println(String.format("Número: %d", this.getNumero()));
        System.out.println(String.format("Saldo: %.2f", this.getSaldo()));        
    }
}
