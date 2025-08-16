public class Carro {
    int cavalos;
    String cor;
    String transmissao;
    String montadora;
    int capacidaTanque;
    int combustivel;
    int KmLitros;

    int abastecer(int litros){

        int soma = combustivel = combustivel + litros;

        if (soma > capacidaTanque){

            combustivel = capacidaTanque;
            int sobra = soma - capacidaTanque;
            return sobra;

        }else{

            combustivel = soma;
            return 0;

        }
    }

    int AutonomiaKm(){

        int autonomia = KmLitros * combustivel;
        return autonomia;

    }


}
