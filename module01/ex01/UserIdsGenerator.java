package module01.ex01;

public final class UserIdsGenerator {
    private static UserIdsGenerator instance;
    private int lastGeneratedId = 0;

    private UserIdsGenerator() {}

    public static UserIdsGenerator getInstance() {
        synchronized (UserIdsGenerator.class) {
            if (instance == null) {
                instance = new UserIdsGenerator();
            }
        }
        return instance;
    }

    public int generateId() {
        return ++lastGeneratedId;
    }
}
