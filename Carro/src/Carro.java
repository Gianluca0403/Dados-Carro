public class Carro {
    int cavalos;
    String cor;
    String transmissao;
    String montadora;
    int capacidaTanque;
    int combustivel;
    int KmLitros;

    void abastecer(int litros){

        combustivel = combustivel + litros;

    }

    int AutonomiaKm(){

        int autonomia = KmLitros * combustivel;
        return autonomia;

    }


}
