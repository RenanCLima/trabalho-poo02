public class ContaCorrente extends Conta implements OperacoesBancarias {
    // Atributos
    private double taxaOperacao = 0.005;

    // Construtor
    public ContaCorrente(int numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
    }
    @Override
    void atualizarSaldo() {

    }

    // Métodos Interface OperacoesBancarias
    public void transferir(Conta destino, double valor) throws SaldoInsuficienteException {
        // transferir considera taxa no saque (já implementada)
        this.sacar(valor);
        destino.depositar(valor);
    }
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        System.out.println("Número: " + getNumero());
        System.out.println("Titular: " + getTitular());
        System.out.printf("Saldo atual: R$ %.2f%n", getSaldo());
        System.out.printf("Taxa por saque: %.1f%% %n", taxaOperacao * 100);
        System.out.println("=============================");
    }

    @Override
    public void sacar(double valor) {
        double taxa = valor * taxaOperacao;
        double total = valor + taxa;
        if (total > getSaldo()) {
            throw new SaldoInsuficienteException(String.format(
                    "Saldo insuficiente. Saldo atual: R$ %.2f, tentativa (valor+taxa): R$ %.2f (valor: R$ %.2f, taxa: R$ %.2f)",
                    getSaldo(), total, valor, taxa));
        }
        setSaldo(getSaldo() - total);
    }

    // Getter
    public double getTaxaOperacao() {
        return taxaOperacao;
    }
}