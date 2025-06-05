package module01.ex03;

public final class UserIdsGenerator {
    private static UserIdsGenerator instance = null;
    private Integer id = 1;
    private UserIdsGenerator(){}
    public static UserIdsGenerator getInstance(){
            if (instance == null)
            {
                synchronized(UserIdsGenerator.class){
                    instance = new UserIdsGenerator();
                }
            }
            return instance;
    }
    public Integer generateId(){
        return id++;
    }
}
