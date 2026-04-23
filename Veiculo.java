public class Veiculo{
    private String placa;
    private double combustivel;

    public Veiculo(String placa, double combustivel){
        this.placa = placa;
        this.combustivel = combustivel;
    }

    public void viajar(double distancia){
        combustivel -= distancia;
    }
    
    public double getCombustivel(){
        return combustivel;
    }
    public String getPlaca(){
        return placa;
    }
    public void setCombustivel(double combustivel){
        this.combustivel = combustivel;
    }
}