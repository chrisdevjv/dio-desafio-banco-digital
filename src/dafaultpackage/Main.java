package dafaultpackage;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Conta cc = new ContaCorrente();
        cc.depositar(100);

        Conta poupanca = new ContaPoupanca();

        cc.transferir(100, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        Banco b1 = new Banco("Santander");

        b1.adicionarCliente("Ana", 28);
        b1.adicionarCliente("Bruno", 35);
        b1.adicionarCliente("Clara", 22);
        b1.adicionarCliente("Daniel", 41);
        b1.adicionarCliente("Fernanda", 30);

        b1.imprimirClientes();


    }
}