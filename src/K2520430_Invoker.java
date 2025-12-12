import java.util.ArrayList;
import java.util.List;

class K2520430_Invoker {
    private List<K2520430_ICommand> history = new ArrayList<>();
    public void executeCommand(K2520430_ICommand command) {
        command.execute();
        history.add(command);
    }
}