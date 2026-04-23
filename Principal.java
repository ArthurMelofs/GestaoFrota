public class Principal {
    public static void main(String[] args) {

        // Criando os veículo //
        
        Carro carro = new Carro("ABC-1234", 100);
        Caminhao caminhao = new Caminhao("XYZ-9999", 100);

        //Ambos viajam 30km//
        
        carro.viajar(30);
        caminhao.viajar(30);

        //Exibindo resultados//
        
        System.out.println("Carro - Combustível restante: " + carro.getCombustivel());
        System.out.println("Caminhão - Combustível restante: " + caminhao.getCombustivel());

        // Quem gastou mais
        
        if (carro.getCombustivel() < caminhao.getCombustivel()) {
            System.out.println("Carro gastou mais combustível.");
        } else if (caminhao.getCombustivel() < carro.getCombustivel()) {
            System.out.println("Caminhão gastou mais combustível.");
        } else {
            System.out.println("Ambos gastaram a mesma quantidade.");
        }
    }
}