public class Main {
    public static void main(String[] args) {
        AbstractFactory  factoryCoins = new GameBoyItemFactory(); 
        AbstractFactory factoryNintendo  = new NintendoDSItemFactory();

        factoryCoins.createCoin().getCoins();
        factoryCoins.creaQuetionBlock().getQuetionBlocks();
        System.out.println("==========================================");
        factoryNintendo.createCoin().getCoins();
        factoryNintendo.creaQuetionBlock().getQuetionBlocks();
    }
}
