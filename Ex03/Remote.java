package Ex03;

import java.util.Stack;

public class Remote {
    private Command[] buttons;
    private Stack<Command> history = new Stack<>();

    public Remote(int size) {
        buttons = new Command[size];
    }

    public void setCommand(int slot, Command command) {
        buttons[slot] = command;
        System.out.println("Đã gán " + command.getClass().getSimpleName() + " cho nút " + slot);
    }

    public void pressButton(int slot) {
        if (buttons[slot] != null) {
            buttons[slot].execute();
            history.push(buttons[slot]);
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            Command last = history.pop();
            System.out.print("Undo: ");
            last.undo();
        }
    }
}
