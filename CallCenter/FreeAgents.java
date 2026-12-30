import java.util.LinkedList;
import java.util.Queue;

//Free Agents
public class FreeAgents {
    public class Team {
        private final CallCenter agent;
        private final Queue<Integer> waiting = new LinkedList<>();
        private Integer currentCall = null; // null means the agent is free

        public Team(CallCenter agent) {
            this.agent = agent;
        }

        public void assignCall(int callId) {
            if (currentCall == null) {
                currentCall = callId;
                System.out.print("Call #" + callId + " - ");
                agent.receiveCall();
            } else {
                waiting.offer(callId);
                System.out.println("Call #" + callId + " is waiting.");
            }
        }

        public void finishCall() {
            if (currentCall == null) {
                System.out.println("Agent is already free.");
                return;
            }
            System.out.println("Call #" + currentCall + " finished.");
            currentCall = null;
            if (!waiting.isEmpty()) {
                assignCall(waiting.poll());
            }
        }
    }

    public class BillingAgent implements CallCenter {
        public void receiveCall() {
            System.out.println("Billing Agent received the call.");
        }
    }

    public class TechnicalAgent implements CallCenter {
        public void receiveCall() {
            System.out.println("Technical Agent received the call.");
        }
    }

    public class GeneralAgent implements CallCenter {
        public void receiveCall() {
            System.out.println("General Agent received the call.");
        }
    }

    
}