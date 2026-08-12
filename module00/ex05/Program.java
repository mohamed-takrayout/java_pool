import java.util.Scanner;

class Program {
    private final String[] students = new String[10];
    private int studentCount = 0;
    private final String[] classDays = new String[10];
    private int classCount = 0;
    private final int[] classTimes = new int[10];
    private final int[] occurrenceTimes = new int[50];
    private final String[] occurrenceDays = new String[50];
    private final int[] occurrenceDates = new int[50];
    private int occurrenceCount = 0;
    private final int[][] attendance = new int[10][50];
    private final Scanner scanner = new Scanner(System.in);
    
    public void main() {
        String input;

        while (true) {
            System.out.print("-> ");
            input = scanner.next();
            if (input.equals(".")) {
                break;
            }
            students[studentCount] = input;
            if (students[studentCount].length() > 10) {
                System.err.println("IllegalArgument!!\n  Error: Student name exceeds maximum length of 10 characters.");
                System.exit(-1);
            }
            studentCount++;
            if (studentCount > 10) {
                System.err.println("IllegalArgument!!\n  Error: Maximum number of students exceeded.");
                System.exit(-1);
            }
        }
        while (true) {
            System.out.print("-> ");
            input = scanner.next();
            if (input.equals(".")) {
                break;
            }
            classTimes[classCount] = parseNumber(input);
            classDays[classCount] = scanner.next();
            classCount++;
        }
        int date = 1;
        while (date <= 30) {
            String currentDay = getWeekDay(date);
            int time = 1;
            while (time <= 6) {
                int classIndex = 0;
                while (classIndex < classCount) {
                    if (classTimes[classIndex] == time && classDays[classIndex].equals(currentDay)) {
                        occurrenceTimes[occurrenceCount] = time;
                        occurrenceDays[occurrenceCount] = currentDay;
                        occurrenceDates[occurrenceCount] = date;
                        occurrenceCount++;
                    }
                    classIndex++;
                }
                time++;
            }
            date++;
        }

        readAttendance();
        displayTimetableHeader();
        displayStudentAttendance();
    }

    /*
    * READ ATTENDANCE
    */
    private void readAttendance() {
        while (true) {
            System.out.print("-> ");
            String studentName = scanner.next();
            if (studentName.equals(".")) {
                break;
            }
            int time = parseNumber(scanner.next());
            int attendanceDate = parseNumber(scanner.next());
            String status = scanner.next();
            int studentIndex = findStudent(studentName);
            if (studentIndex == -1) {
                System.err.println("IllegalArgument!!\n  Error: Student name not found.");
                System.exit(-1);
            }
            int occurrenceIndex = findOccurrence(time, attendanceDate);
            if (occurrenceIndex == -1) {
                System.err.println("IllegalArgument!!\n  Error: Class occurrence not found.");
                System.exit(-1);
            }
            if (status.equals("HERE")) {
                attendance[studentIndex][occurrenceIndex] = 1;
            } else {
                attendance[studentIndex][occurrenceIndex] = -1;
            }
        }
    }

    /*
    * DISPLAY TIMETABLE HEADER
    */
    private void displayTimetableHeader() {

        int i = 0;
        System.out.printf("%10s|"," ");
        while (i < occurrenceCount) {
            System.out.printf("%1d:00 %2s %2d|", occurrenceTimes[i], occurrenceDays[i], occurrenceDates[i]);
            i++;
        }
        System.out.println();
        
    }

    /*
     * DISPLAY STUDENTS AND ATTENDANCE
     */
    private void displayStudentAttendance() {
        int studentIndex = 0;
        while (studentIndex < studentCount) {
            System.out.printf("%-10s|", students[studentIndex]);
            int occurrenceIndex = 0;
            while (occurrenceIndex < occurrenceCount) {
                int value = attendance[studentIndex][occurrenceIndex];
                if (value == 1) {
                    System.out.printf("%10s|", "1");
                } else if (value == -1) {
                    System.out.printf("%10s|", "-1");
                } else {
                    System.out.printf("%10s|", "");
                }
                occurrenceIndex++;
            }
            System.out.println();
            studentIndex++;
        }
    }

    private int parseNumber(String text) {
        char[] chars = text.toCharArray();
        int number = 0;
        int i = 0;
        while (i < text.length()) {
            number = number * 10 + (chars[i] - '0');
            i++;
        }
        return number;
    }
    
    private String getWeekDay(int date) {
        String[] days = {"TU","WE","TH","FR","SA","SU","MO"};
        int index = (date - 1) % 7;
        return days[index];
    }

    private int findStudent(String name) {
        int i = 0;
        while (i < studentCount) {
            if (students[i].equals(name)) {
                return i;
            }
            i++;
        }
        return -1;
    }
    
    private int findOccurrence(int time, int date) {
        int i = 0;
        while (i < occurrenceCount) {
            if (occurrenceTimes[i] == time && occurrenceDates[i] == date) {
                return i;
            }
            i++;
        }
        return -1;
    }

}