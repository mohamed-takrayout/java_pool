class Program {
    long gradesStorage = 0;
    private long pow(long nbr, int power) {
        long result = 1;
        for (int i = 1; i <= power; i++) {
            result = result * nbr;
        }
        return result;
    }
    private void printGraph(long storage) {
        int weekNumber = 1;
        while (storage > 0) {
            System.out.print("Week "+ weekNumber+ " ");
            for (int i = 0; i < storage % 10; i++) {
                System.out.print("=");
            }
            System.out.println(">");
            storage /= 10;
            weekNumber++;
        }
    }
    void main() {
        int minGrade = 10;
        int grade;
        int weekNumber;
        String weekString;
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int countingWeeks = 0;
        for (countingWeeks = 0; countingWeeks < 18; countingWeeks++) {
            System.out.print("-> ");
            weekString = scanner.next();
            if (weekString.equals("42")){
                scanner.close();
                break;
            }
            weekNumber = scanner.nextInt();
            if (!weekString.equals("Week") || weekNumber != countingWeeks + 1){
                System.err.println("IllegalArgument : order of weeks not respected weekNumber : "+ weekNumber);
                scanner.close();
                System.exit(-1);
            }
            System.out.print("-> ");
            for (int j = 0; j < 5; j++) {
                grade = scanner.nextInt();
                if (grade > 9 || grade < 1) {
                    System.err.print("IllegalArgument : grades should be from 1 to 9");
                    scanner.close();
                    System.exit(-1);
                }
                if (grade < minGrade || j == 0) {
                    minGrade = grade;
                }
            }
            gradesStorage = gradesStorage + minGrade * pow(10, countingWeeks);
        }
        printGraph(gradesStorage);
        scanner.close();
    }
}