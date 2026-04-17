public class GameBoyItemFactory implements AbstractFactory {

    @Override
    public Coin createCoin() {
        return new GameBoyCoin(); 
    }

    @Override
    public QuetionBlock creaQuetionBlock() {
        return new GameBoyQuetionBlok(); 
    }
    
}
