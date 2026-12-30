import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FreeAgents freeAgents = new FreeAgents();
        FreeAgents.Team billing = freeAgents.new Team(freeAgents.new BillingAgent());
        FreeAgents.Team technical = freeAgents.new Team(freeAgents.new TechnicalAgent());
        FreeAgents.Team general = freeAgents.new Team(freeAgents.new GeneralAgent());
        int nextCall = 1;

        System.out.println("New call: 1 Billing, 2 Technical, 3 General");
        System.out.println("Finish call: 4 Billing, 5 Technical, 6 General");
        System.out.println("0 Exit");

        while (true) {
            System.out.print("Enter your choice: ");
            if (!scanner.hasNext()) break;
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Please enter a number from 0 to 6.");
                continue;
            }
            int callType = scanner.nextInt();
            if (callType == 0) break;

            switch (callType) {
                case 1:
                    billing.assignCall(nextCall++);
                    break;
                case 2:
                    technical.assignCall(nextCall++);
                    break;
                case 3:
                    general.assignCall(nextCall++);
                    break;
                case 4:
                    billing.finishCall();
                    break;
                case 5:
                    technical.finishCall();
                    break;
                case 6:
                    general.finishCall();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 0 to 6.");
            }
        }
        scanner.close();
    }
}
