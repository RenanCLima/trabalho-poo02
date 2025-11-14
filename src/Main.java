public class Main  {
    public static void main(String[] args) {

        // Contas exemplo de transferência
        ContaCorrente contaCorrenteTransferencia = new ContaCorrente(0,"Banco Teste",0);
        contaCorrenteTransferencia.imprimirExtrato();

        // Conta Corrente
        ContaCorrente contaCorrente1 = new ContaCorrente(1, "Renan César", 1300.50);
        contaCorrente1.imprimirExtrato();
        contaCorrente1.depositar(1000);
        /*
            try {
                contaCorrente1.sacar(5000);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        */
        contaCorrente1.sacar(1000);
        contaCorrente1.transferir(contaCorrenteTransferencia, 1250.32);
        contaCorrente1.imprimirExtrato();


        // Conta Poupança
        ContaPoupanca contaPoupanca1 = new ContaPoupanca(1,"Narciso Valley",10000);
        contaPoupanca1.imprimirExtrato();
        contaPoupanca1.depositar(1000);
        /*
            try {
                contaPoupanca1.sacar(20000);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        */
        contaPoupanca1.sacar(5000);
        contaPoupanca1.transferir(contaCorrenteTransferencia, 5000);
        contaPoupanca1.imprimirExtrato();


        contaCorrenteTransferencia.imprimirExtrato();


    }}