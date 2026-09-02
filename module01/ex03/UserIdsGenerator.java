package ex03;

public final class UserIdsGenerator {
    private static UserIdsGenerator instance;
    private int lastGeneratedId = 0;

    private UserIdsGenerator() {
    }

    public static synchronized UserIdsGenerator getInstance() {
        if (instance == null) {
            instance = new UserIdsGenerator();
        }
        return instance;
    }

    public int generateId() {
        return ++lastGeneratedId;
    }
}
