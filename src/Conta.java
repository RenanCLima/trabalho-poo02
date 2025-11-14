abstract class Conta{
    // Atributos
    private int numero;
    private String titular;
    private double saldo;

    // Construtor
    public Conta(int numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Métodos Abstratos
    abstract void atualizarSaldo();

    // Métodos
    public void depositar(double valor){
        this.saldo += valor;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Saldo atual: " + saldo + ", tentativa de saque: " + valor);
        }
        saldo -= valor;
    }

    // Getters and Setters
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumero() {
        return numero;
    }

}
