public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.numeroConta = "001";
        conta1.titular = "Dennis";
        
        ContaBancaria conta2 = new ContaBancaria();
        conta2.numeroConta = "002";
        conta2.titular = "Bruno";
        
        conta1.depositar(20000);
        conta1.sacar(2000);
        conta1.consultarSaldo();
        
        conta2.depositar(10000);
        conta2.sacar(1500);
        conta2.consultarSaldo();
    }
}