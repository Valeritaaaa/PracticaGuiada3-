public class NintendoDSItemFactory implements AbstractFactory {

    @Override
    public Coin createCoin() {
        return new NintendoDSCoin();
    }

    @Override
    public QuetionBlock creaQuetionBlock() {
        return new NintendoDSQuetionBlock();
    }
    
}
