public class MainCarro {
    public static void main(String[] args) {

        Carro civic = new Carro();
        civic.cavalos = 150;
        civic.cor = "Preta";
        civic.montadora = "Honda";
        civic.transmissao = "Manual";
        civic.capacidaTanque = 50;
        civic.combustivel = 0;
        civic.KmLitros = 10;

        Carro clio = new Carro();
        clio.cavalos = 80;
        clio.cor = "Azul";
        clio.montadora = "Renault";
        clio.transmissao = "Manual";
        clio.capacidaTanque = 30;
        clio.combustivel = 15;
        clio.KmLitros = 15;

        System.out.println("Dados do civic");
        System.out.println("Cavalos: " + civic.cavalos + ",Combustivel: " + civic.combustivel );

        System.out.println("Dados do Clio");
        System.out.println("Cavalos: " + clio.cavalos + " ,Combustivel: " + clio.combustivel);

        civic.abastecer(40);
        int SobraCivic = civic.abastecer(20);

        clio.abastecer(10);

        System.out.println("----- DEPOIS DO ABASTECIMENTO ------");

        System.out.println("Dados do civic");
        System.out.println("Cavalos: " + civic.cavalos + ",Combustivel: " + civic.combustivel + " Sobrou: " + SobraCivic);

        System.out.println("Dados do Clio");
        System.out.println("Cor: " + clio.cor + " ,Combustivel: " + clio.combustivel);

        System.out.println("----- AUTONOMIA ------");

        System.out.println("Autonomia: " + civic.AutonomiaKm());
        System.out.println("Autonomia: " + clio.AutonomiaKm());
    }
}
