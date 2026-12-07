package practice24.z2;


interface Chair {
    void sit();
}

class VictorianChair implements Chair {
    @Override
    public void sit() {
        System.out.println("Вы сели на элегантный Викторианский стул.");
    }
}

class MultifunctionalChair implements Chair {
    @Override
    public void sit() {
        System.out.println("Вы сели на Многофункциональный стул с массой настроек (не спрашивайте зачем ему они).");
    }
}

class MagicChair implements Chair {
    @Override
    public void sit() {
        System.out.println("Вы сели на Магический стул. Он умеет летать");
    }
}

interface ChairAbstractFactory {
    Chair createChair();
}

class VictorianChairFactory implements ChairAbstractFactory {
    @Override
    public Chair createChair() {
        return new VictorianChair();
    }
}

class MultifunctionalChairFactory implements ChairAbstractFactory {
    @Override
    public Chair createChair() {
        return new MultifunctionalChair();
    }
}

class MagicChairFactory implements ChairAbstractFactory {
    @Override
    public Chair createChair() {
        return new MagicChair();
    }
}

class ChairFactoryProducer {
    public static Chair getChair(ChairAbstractFactory factory) {
        return factory.createChair();
    }
}

