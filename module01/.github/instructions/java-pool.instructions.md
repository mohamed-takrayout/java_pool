---
applyTo: "ex*/**/*.java"
description: "Use when working on the Java Pool exercises in this repository. Enforces the assignment-specific rules for each exercise, including allowed APIs, class contracts, output discipline, and repository cleanliness."
---

# Java Pool Module 01 Instructions

Use these rules for all exercises in this project, including `ex00`, `ex01`, `ex02`, `ex03`, and `ex04`.

## 1. Follow the exercise specification first

- Read the subject for the current exercise before writing or changing code.
- Each exercise has its own required classes, fields, constructors, methods, and behavior.
- Do not invent extra features or API surface not explicitly required by the exercise.
- If a class, method, or field is not described in the specification, do not add it unless it is required for compilation or the exercise explicitly allows it.

## 2. Respect the allowed functions and restrictions

- Use only the Java constructs and standard library features allowed by the exercise.
- Do not use frameworks, external libraries, or helper packages unless the subject explicitly says they are permitted.
- Follow the exercise-level restriction on data structures, access modifiers, and method signatures.
- If the subject forbids a function or class, do not use it even if it is technically valid Java.
- Treat each exercise as an independent task with different rules; do not reuse an API from another part unless it is explicitly allowed.

## 3. Preserve the required project structure

- Keep each exercise in its corresponding folder: `ex00`, `ex01`, `ex02`, `ex03`, `ex04`.
- Preserve the package structure and class names required by the assignment.
- Keep public and private access consistent with the specification.
- Maintain the expected naming of classes, files, methods, and variables.

## 4. Match the expected behavior, not just compilation

- The solution must behave according to the exercise specification.
- Do not add debug output, extra logging, or demonstration text unless explicitly required by the task.
- Do not print precomputed values or fake results instead of implementing the logic correctly.
- Prefer exact behavior over convenience code.

## 5. Keep the solution simple and correct

- Prefer the smallest correct implementation that satisfies the exercise.
- Avoid unnecessary abstractions or over-engineering.
- Do not add unrelated features or polished extras that are outside the subject.
- Keep code readable and consistent with Java conventions.

## 6. Handle errors and edge cases as required

- Implement the required exception behavior and validation rules from the subject.
- If the exercise defines custom exceptions, use them correctly and keep their semantics aligned with the specification.
- Handle invalid states exactly as described; do not silently ignore broken input.

## 7. Output discipline

- Only print what the exercise expects.
- No extra banners, labels, or explanatory output unless the subject explicitly asks for it.
- If the exercise requires a specific format, match it exactly.
- When the assignment does not specify output content, keep the program minimal and aligned with the required behavior.

## 8. Repository and environment rules

- Work only inside the current exercise folder and its files unless the subject requires otherwise.
- Do not create unrelated files or directories.
- Use the latest stable Java version available on the system, with the compiler and runtime matching the project requirements.
- Keep the repository clean and avoid leaving temporary or debug artifacts behind.

## 9. General rule of thumb

Before writing code, ask:

- What does this specific exercise require?
- What is the allowed API and forbidden API for this part?
- Does the class and method contract match the subject exactly?
- Will this implementation produce the required behavior without extra output or unsupported features?

If you are unsure, re-read the exercise subject and align with its rules instead of guessing.


here are more specific rules for each exercise:
Java Module 01 – Internal Money Transfer System
Project Overview

Build a console‑based internal money transfer system.
The system manages users, processes money transfers, and tracks transactions in debit/credit pairs. It includes a menu for interaction and special development features for debugging unpaired transactions.

Key concepts: OOP, collections (custom arrays and linked lists), Singleton pattern, exception handling, and layered architecture (models, storage, business logic, UI).
General Rules

    Use the latest LTS version of Java.

    Your code must run with both JVM and GraalVM.

    Follow Oracle Java coding standards (readable, well‑formatted code).

    Use System.out for all console output.

    No pre‑calculated outputs; perform the actual logic.

    All solutions must be in your Git repository.

    Only submit files explicitly required by each exercise.

    Ask for help from peers or StackOverflow.

Project Structure

Each exercise resides in its own directory (ex00/, ex01/, … ex05/).
Within each directory, place only the files required for that exercise.
A Program.java containing a main method must be included in each exercise to demonstrate the functionality.
EXERCISE 00 – Models

Turn‑in directory: ex00/
Files to turn in: User.java, Transaction.java, TransferCategory.java, Program.java
User.java

    Fields:

        private int id – unique identifier (read‑only, set via constructor)

        private String name

        private int balance – cannot be negative

    Constructor: public User(String name, int balance)

        Initially sets id = 0 (will be generated later in Exercise 01)

    Methods:

        Getters for all fields.

        Setter for balance with validation: throw IllegalArgumentException if new balance < 0.

        No setter for id.

Transaction.java

    Fields:

        private UUID id – unique identifier (use UUID.randomUUID())

        private User recipient

        private User sender

        private TransferCategory category – enum (DEBIT, CREDIT)

        private int amount – positive for INCOME (CREDIT), negative for OUTCOME (DEBIT)

    Constructor: public Transaction(UUID id, User recipient, User sender, TransferCategory category, int amount)

    Methods: Getters for all fields; no setters (immutable).

TransferCategory enum

    Values: DEBIT, CREDIT

Program.java

    Create at least two users and one transaction.

    Print all fields to the console (use System.out.println).

    Demonstrate balance validation.

EXERCISE 01 – ID Generator

Turn‑in directory: ex01/
Files to turn in: UserIdsGenerator.java, User.java (modified), Program.java
UserIdsGenerator.java (Singleton)

    Fields:

        private static UserIdsGenerator instance

        private int lastGeneratedId – starts at 0 (or 1)

    Methods:

        public static UserIdsGenerator getInstance() – returns the single instance.

        public int generateId() – returns ++lastGeneratedId.

User.java (updated)

    Modify the constructor to automatically set the id using UserIdsGenerator.getInstance().generateId().

    The id remains read‑only (no setter).

Program.java

    Create several users and print their IDs to verify uniqueness.

EXERCISE 02 – List of Users

Turn‑in directory: ex02/
Files to turn in: UsersList.java, UsersArrayList.java, UserNotFoundException.java, User.java, Program.java
UsersList interface

    void addUser(User user)

    User getUserById(int id) – throws UserNotFoundException if not found

    User getUserByIndex(int index) – throws UserNotFoundException if index out of bounds

    int getUsersCount()

UsersArrayList.java (implements UsersList)

    Fields:

        private User[] users – initial capacity 10.

        private int size – number of users actually stored.

    Behaviour:

        When size == users.length, create a new array with length = size + size/2 (increase by half).

        addUser: places user at the first empty position (index size) and increments size.

        getUserById: linear search over users (only up to size). Throws UserNotFoundException if no match.

        getUserByIndex: check index >= 0 && index < size, else throw UserNotFoundException.

        getUsersCount: returns size.

UserNotFoundException (extends RuntimeException)

    Constructor with a String message.

Program.java

    Demonstrate adding users, retrieving by ID/index, and handling exceptions.

EXERCISE 03 – List of Transactions

Turn‑in directory: ex03/
Files to turn in: TransactionsList.java, TransactionsLinkedList.java, TransactionNotFoundException.java, User.java (modified), Program.java
TransactionsList interface

    void addTransaction(Transaction transaction)

    void removeTransactionById(UUID id) – throws TransactionNotFoundException if not found

    Transaction[] toArray()

TransactionsLinkedList.java (implements TransactionsList)

    Implement a singly linked list.

    Each node contains a Transaction and a reference to the next node.

    addTransaction – O(1) insertion at the beginning (or end, but must be O(1)).

    removeTransactionById – traverse the list, remove the node with matching UUID; throw TransactionNotFoundException if not found.

    toArray – return an array of Transaction objects in the list order.

TransactionNotFoundException (extends RuntimeException)

    Constructor with message.

User.java (updated)

    Add a field: private TransactionsList transactions.

    In the constructor, initialize it: this.transactions = new TransactionsLinkedList().

    Provide a getter: public TransactionsList getTransactions().

Program.java

    Demonstrate adding transactions to a user, removing by ID, and converting to array.

EXERCISE 04 – Business Logic

Turn‑in directory: ex04/
Files to turn in: TransactionsService.java, IllegalTransactionException.java, Program.java (and all previous classes)
TransactionsService.java

    Field: private UsersList usersList – initialized with new UsersArrayList().

    Methods:

    public void addUser(User user)
    Adds the user to the list.

    public int getUserBalance(int userId)
    Returns the balance of the user with that ID (from User.getBalance()).

    public void performTransfer(int senderId, int recipientId, int amount)

        Retrieve sender and recipient via usersList.

        Check sender balance >= amount; if not, throw IllegalTransactionException.

        Create a single UUID for the transfer.

        Create a DEBIT transaction for the sender:
        new Transaction(uuid, recipient, sender, TransferCategory.DEBIT, -amount)

        Create a CREDIT transaction for the recipient:
        new Transaction(uuid, sender, recipient, TransferCategory.CREDIT, +amount)

        Add both transactions to respective user’s TransactionsList.

        Update balances: sender balance -= amount; recipient balance += amount.

    public Transaction[] getTransactionsByUser(int userId)
    Retrieve the user, return user.getTransactions().toArray().

    public void removeTransactionById(int userId, UUID transactionId)
    Retrieve the user, call user.getTransactions().removeTransactionById(transactionId).

    public Transaction[] getUnpairedTransactions()

        Collect all transactions from all users (iterate over all users, then over each user’s transaction list).

        Build a map from transaction UUID to a count of occurrences (or to a list of user IDs).

        Return an array of transactions that appear only once (i.e., unpaired).

        Alternatively: for each transaction, check if the same UUID exists in the other user’s list.

IllegalTransactionException (extends RuntimeException)

    Constructor with message.

Program.java

    Demonstrate adding users, performing transfers, viewing balances, retrieving transactions, removing transactions, and checking unpaired transactions.

EXERCISE 05 – Menu

Turn‑in directory: ex05/
Files to turn in: Menu.java, Program.java (modified), and all previous classes
Menu.java

    Field: private TransactionsService service

    Constructor: public Menu(TransactionsService service)

    Method: public void start()

Menu Functionality

The menu is interactive, reading user input via Scanner.
It supports two launch modes, determined by command‑line argument:

    Production mode (default): options 1,2,3,4,7.

    Dev mode (--profile=dev): options 1–7.

Menu items:

    Add a user

        Prompt: "Enter a user name and a balance"

        Read a line containing name and integer balance (separated by space).

        Create a new User and add via service.

        Print: "User with id = X is added" (X is the generated ID).

    View user balances

        Prompt: "Enter a user ID"

        Read integer ID.

        Retrieve and display: "{name} - {balance}".

    Perform a transfer

        Prompt: "Enter a sender ID, a recipient ID, and a transfer amount"

        Read three integers.

        Call service.performTransfer.

        Print: "The transfer is completed".

    View all transactions for a specific user

        Prompt: "Enter a user ID"

        Read integer ID.

        Get transactions array from service.

        For each transaction:

            If the user is the sender, print:
            "To {recipientName}(id = {recipientId}) {amount} with id = {transactionId}"

            If the user is the recipient, print:
            "From {senderName}(id = {senderId}) {amount} with id = {transactionId}"

        Amount should be displayed with sign (positive for credit, negative for debit).

    DEV – remove a transfer by ID (only in dev mode)

        Prompt: "Enter a user ID and a transfer ID"

        Read user ID and UUID string.

        Call service.removeTransactionById.

        Print: "Transfer To {recipientName}(id = {recipientId}) {amount} removed" – the amount should be positive in this message.

    DEV – check transfer validity (only in dev mode)

        Call service.getUnpairedTransactions().

        For each unpaired transaction, print:
        "{userName}(id = {userId}) has an unacknowledged transfer id = {transactionId} from {otherUserName}(id = {otherUserId}) for {amount}"
        (The amount is the absolute value of the transfer.)

    Finish execution

        Exit the program (e.g., System.exit(0) or break loop).

Error Handling

    All user input must be validated.

    If an exception is thrown (e.g., UserNotFoundException, TransactionNotFoundException, IllegalTransactionException, NumberFormatException), catch it and display an appropriate error message, then return to the main menu – do not crash.

    For input parsing, if a number is expected but a non‑numeric string is entered, catch the exception and prompt the user to try again (or show an error and loop).

Program.java (modified)

    Parse command‑line arguments:

        If "--profile=dev" is present, run in dev mode.

        Otherwise, run in production mode.

    Create a TransactionsService, a Menu, and call menu.start().

Example Output (Dev Mode)
text

$ java Program --profile=dev
1. Add a user
2. View user balances
3. Perform a transfer
4. View all transactions for a specific user
5. DEV - remove a transfer by ID
6. DEV - check transfer validity
7. Finish execution
->
1
Enter a user name and a balance
->
John 777
User with id = 1 is added
---------------------------------------------------------
1. Add a user
2. View user balances
3. Perform a transfer
4. View all transactions for a specific user
5. DEV - remove a transfer by ID
6. DEV - check transfer validity
7. Finish execution
->
1
Enter a user name and a balance
->
Mike 100
User with id = 2 is added
...

(Continue as shown in the subject PDF.)
Important Implementation Notes

    User ID uniqueness: guaranteed by UserIdsGenerator Singleton.

    Transaction ID: use java.util.UUID.

    Custom collections: do not use java.util.ArrayList or java.util.LinkedList; implement your own arrays and linked lists.

    Exception classes: all custom exceptions extend RuntimeException.

    Balances: always store as int (amounts are integers).

    Input parsing: read lines and split; use Integer.parseInt; catch NumberFormatException.

    Code style: follow standard Java naming conventions, use proper indentation, include Javadoc where appropriate.

Final Deliverables

    All source code files organized in ex00/ … ex05/ directories.

    Each exercise must have its own Program.java that demonstrates the features of that exercise.

    For Exercise 05, the Program.java should be the complete application.

    Ensure your .gitignore excludes compiled .class files and IDE metadata.

Hints

    For Exercise 03, a singly linked list with head insertion is O(1).

    For getUnpairedTransactions, you can build a Map<UUID, List<User>> of all transactions, then filter those with list size == 1.

    In the menu, format the output exactly as shown, including the hyphens and arrow (->) prompts.

    Use try-with-resources for Scanner if you wish, but ensure it stays open for the entire menu session.

Good luck and may the Force be with you!
