public class Caminhao extends Veiculo{
    public Caminhao(String placa, double combustivel){
        super(placa,combustivel);
    }

    @Override
    public void viajar(double distancia){
        //Consome o dobro#
        
        setCombustivel(getCombustivel() - (distancia * 2));
    }
}