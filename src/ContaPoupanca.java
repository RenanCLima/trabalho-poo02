public class ContaPoupanca extends Conta implements OperacoesBancarias {
    // Atributos
    private double rendimentoMensal = 0.003;

    // Construtor
    public ContaPoupanca(int numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        super.sacar(valor);
    }

    @Override
    public void transferir(Conta destino, double valor) throws SaldoInsuficienteException {
        this.sacar(valor);
        destino.depositar(valor);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        System.out.println("Número: " + getNumero());
        System.out.println("Titular: " + getTitular());
        System.out.printf("Saldo atual: R$ %.2f%n", getSaldo());
        System.out.printf("Rendimento mensal: %.1f%% %n", rendimentoMensal * 100);
        System.out.println("=============================");
    }

    @Override
    public void atualizarSaldo() {
        double rendimento = getSaldo() * rendimentoMensal;
        setSaldo(getSaldo() + rendimento);
    }

    // Getter
    public double getRendimentoMensal() {
        return rendimentoMensal;
    }
}
