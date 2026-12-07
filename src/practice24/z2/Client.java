package practice24.z2;

public class Client {

    public void sit(Chair chair) {
        chair.sit();
    }

    public static void main(String[] args) {
        Client client = new Client();

        Chair victorian = ChairFactoryProducer.getChair(new VictorianChairFactory());
        client.sit(victorian);

        Chair multifunctional = ChairFactoryProducer.getChair(new MultifunctionalChairFactory());
        client.sit(multifunctional);

        Chair magic = ChairFactoryProducer.getChair(new MagicChairFactory());
        client.sit(magic);
    }
}