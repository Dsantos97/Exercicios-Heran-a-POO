public class App {
    public static void main(String[] args) throws Exception {
        Fornecedor f1 = new Fornecedor ("carlos","32762781","marques de herval");
        
        f1.setValorCredito(400);
        f1.setValorDivida(500);
        f1.obterSaldo();
        
    }
}
