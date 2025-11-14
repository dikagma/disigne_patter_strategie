import java.util.Scanner;

public class InterchangerStrategyDynamiquement {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Context context=new Context();
        while (true){
            System.out.println("Quelle strategie voullez-vous appliquer ? ");
            String nomStrategie = scanner.nextLine();
            Class  StrategieClass=Class.forName(nomStrategie);
            Strategy strategy = (Strategy) StrategieClass.newInstance();
            context.setStrategy(strategy);
            context.perform();

        }
    }
}
