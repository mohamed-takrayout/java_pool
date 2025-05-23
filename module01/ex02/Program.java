package module01.ex02;

public class Program {
  public static void main(String[] args){
      UsersArrayList users = new UsersArrayList();
      System.out.println( "users number : "+users.getUsersNumber());
      System.out.println( "users capacity : "+users.capacity());

      for(int i = 0; i <= 10; i++){
          users.addUser("alva"+ i, i);
      }
      System.out.println( "users number : "+users.getUsersNumber());
      System.out.println( "users capacity : "+users.capacity());
      for (int i = 0; i <= users.getUsersNumber(); i++){
          System.out.println("-------------------"+ i +"---------------------------");
          System.out.println(users.getUserById(i+ 1));
          System.out.println(users.getUserByIndex(i));
          System.out.println("----------------------------------------------");
      }

      System.out.println( "users number : "+users.getUsersNumber());
      System.out.println( "users capacity : "+users.capacity());

  }
}
