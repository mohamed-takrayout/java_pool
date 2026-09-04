package ex05;

public class Menu {
    private final TransactionsService service = new TransactionsService();
    private final java.util.Scanner sc = new java.util.Scanner(System.in);

    private boolean isDevProfile = false;

    public Menu(String mode) {
        if (mode.equals("--profile=dev")) {
            isDevProfile = true;
        } else if (mode.equals("--profile=default")) {
            isDevProfile = false;
        }
    }

    private void displayDevMenu() {
        System.out.println("1. Add a user");
        System.out.println("2. View user balance");
        System.out.println("3. Perform a transfer");
        System.out.println("4. View all transactions for a specific user");
        System.out.println("5. DEV - remove a transfer by ID");
        System.out.println("6. DEV - check transfer validity");
        System.out.println("7. Finish execution");
    }

    private void displayDefaultMenu() {
        System.out.println("1. Add a user");
        System.out.println("2. View user balance");
        System.out.println("3. Perform a transfer");
        System.out.println("4. View all transactions for a specific user");
        System.out.println("5. Finish execution");
    }

    private void addUser() {
        System.out.println("Enter a user name and a balance");
        String name = sc.next();
        int balance = sc.nextInt();
        User user = service.addUser(name, balance);
        System.out.println("User with id = " + user.getId() + " is added");
    }

    private void viewUserBalance() {
        System.out.println("Enter a user ID");
        try {
            int userId = sc.nextInt();
            User user = service.getUserById(userId);
            System.out.println(user.getName() + " - " + user.getBalance());
        } catch (UserNotFoundException e) {
            System.err.println(e.getMessage());
            sc.nextLine();
        }
    }

    private void performTransfer() {
        System.out.println("Enter a sender ID, a recipient ID, and a transfer amount");
        try {
            int senderId = sc.nextInt();
            int recipientId = sc.nextInt();
            int amount = sc.nextInt();
            service.performTransfer(senderId, recipientId, amount);
            System.out.println("The transfer is completed");
        } catch (UserNotFoundException | IllegalTransactionException e) {
            System.err.println(e.getMessage());
            sc.nextLine();
        }
    }

    private void viewUserTransactions() {
        System.out.println("Enter a user ID");
        try {
            int userId = sc.nextInt();
            Transaction[] transactions = service.getTransactionsByUser(userId);
            for (Transaction transaction : transactions) {
                User otherUser;
                if (transaction.getSender().getId() == userId) {
                    otherUser = transaction.getRecipient();
                } else {
                    otherUser = transaction.getSender();
                }
                System.out.printf("To %s(id = %d) %d with id = %s\n", otherUser.getName(),
                        otherUser.getId(), transaction.getTransferAmount(),
                        transaction.getIdentifier());
            }
        } catch (UserNotFoundException e) {
            System.err.println(e.getMessage());
            sc.nextLine();
        }
    }

    private void removeTransferById() {
        System.out.println("Enter a user ID and a transfer ID");
        try {
            int userId = sc.nextInt();
            String transferIdStr = sc.next();
            java.util.UUID transferId = java.util.UUID.fromString(transferIdStr);
            Transaction removed = service.removeTransactionById(userId, transferId);
            User otherUser;
            if (removed.getSender().getId() == userId) {
                otherUser = removed.getRecipient();
            } else {
                otherUser = removed.getSender();
            }
            if (removed.getTransferAmount() < 0) {
                removed.setTransferAmount(removed.getTransferAmount() * -1);
            }
            System.out.printf("Transfer To %s(id = %d) %d removed\n", otherUser.getName(),
                    otherUser.getId(), removed.getTransferAmount());
        } catch (UserNotFoundException | TransactionNotFoundException e) {
            System.err.println(e.getMessage());
            sc.nextLine();
        }
    }

    private void checkTransferValidity() {
        Transaction[] unpairedTransactions = service.getUnpairedTransactions();
        System.out.println("Check results:");
        if (unpairedTransactions.length == 0) {
            System.out.println("All transfers are valid");
        } else {
            for (Transaction tr : unpairedTransactions) {
                User sender = tr.getSender();
                User recipient = tr.getRecipient();
                System.out.printf(
                        "%s(id = %d) has an unacknowledged transfer id = %s from %s(id = %d) for %d\n",
                        recipient.getName(), recipient.getId(), tr.getIdentifier(), sender.getName(), sender.getId(),
                        tr.getTransferAmount());
            }
        }
    }

    public void run() {
        int choice;
        while (true) {
            if (isDevProfile) {
                displayDevMenu();
            } else {
                displayDefaultMenu();
            }
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> addUser();
                case 2 -> viewUserBalance();
                case 3 -> performTransfer();
                case 4 -> viewUserTransactions();
                case 5 -> {
                    if (isDevProfile) {
                        removeTransferById();
                    } else {
                        sc.close();
                        return;
                    }
                }
                case 6 -> {
                    if (isDevProfile) {
                        checkTransferValidity();
                    } else {
                        System.out.println("Invalid choice. Please try again.");
                    }
                }
                case 7 -> {
                    if (isDevProfile) {
                        sc.close();
                        return;
                    } else {
                        System.out.println("Invalid choice. Please try again.");
                    }
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
            System.out.println("---------------------------------------------------------");

        }
    }

}
