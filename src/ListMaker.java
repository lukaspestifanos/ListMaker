import java.util.ArrayList;

public class ListMaker {
    private ArrayList<String> list = new ArrayList<>();

    public void run() {
        String command;
        boolean running = true;

        System.out.println("Welcome to the List Maker Program!");
        System.out.println();

        while (running) {
            displayListAndMenu();
            command = SafeInput.getRegExString("Enter your command", "[AaDdIiPpQq]");

            switch (command.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    if (confirmQuit()) {
                        running = false;
                    }
                    break;
            }
        }

        System.out.println("Thank you for using List Maker. Goodbye!");
    }

    private void displayListAndMenu() {
        System.out.println("\n" + "=".repeat(50));
        printList();
        System.out.println("=".repeat(50));
        System.out.println("Menu Options:");
        System.out.println("  A – Add an item to the list");
        System.out.println("  D – Delete an item from the list");
        System.out.println("  I – Insert an item into the list");
        System.out.println("  P – Print (display) the list");
        System.out.println("  Q – Quit the program");
        System.out.println("=".repeat(50));
    }

    private void addItem() {
        String item = SafeInput.getNonZeroLenString("Enter the item to add");
        list.add(item);
        System.out.println("Item added: \"" + item + "\"");
    }

    private void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        displayNumberedList();
        int index = SafeInput.getRangedInt("Enter the item number to delete", 1, list.size());
        String deletedItem = list.remove(index - 1);
        System.out.println("Item deleted: \"" + deletedItem + "\"");
    }

    private void insertItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Use Add instead.");
            addItem();
            return;
        }

        displayNumberedList();
        int position = SafeInput.getRangedInt("Enter the position to insert at (1-" + (list.size() + 1) + ")", 1, list.size() + 1);
        String item = SafeInput.getNonZeroLenString("Enter the item to insert");
        list.add(position - 1, item);
        System.out.println("Item \"" + item + "\" inserted at position " + position);
    }

    private void printList() {
        if (list.isEmpty()) {
            System.out.println("*** The list is currently empty ***");
        } else {
            System.out.println("\nCurrent List:");
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
            System.out.println();
        }
    }

    private void displayNumberedList() {
        System.out.println("\nCurrent List:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    private boolean confirmQuit() {
        return SafeInput.getYNConfirm("Are you sure you want to quit?");
    }
}