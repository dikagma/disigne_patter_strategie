public class Context {
    Strategy strategy=new AppliquerDefaultStrategyImpl();
    void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    public void perform(){
        this.strategy.performStrategy();
    }
}
