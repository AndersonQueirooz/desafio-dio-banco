public class ContaPoupanca extends Conta {
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        System.out.println(String.format("Agência: %d", this.getAgencia()));
        System.out.println(String.format("Número: %d", this.getNumero()));
        super.imprimirExtrato();
    }
}
