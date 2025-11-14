public class Main {
    public static void main(String[] args) {
     Context context = new Context();
        context.perform();
        context.setStrategy(new AppliquerStrategyImpl1());
        context.perform();
        context.setStrategy(new AppliquerStrategyImpl2());
        context.perform();
    }
}