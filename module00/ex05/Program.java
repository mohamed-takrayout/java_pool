import java.util.Scanner;

class Program {
    private String[] students = new String[10];
    private int studentCount = 0;
    private String[] classDays = new String[10];
    private int classCount = 0;
    private int[] classTimes = new int[10];
    private int[] occurrenceTimes = new int[50];
    private String[] occurrenceDays = new String[50];
    private int[] occurrenceDates = new int[50];
    private int occurrenceCount = 0;
    private int[][] attendance = new int[10][50];
    private Scanner scanner = new Scanner(System.in);
    
    void main() {
        String input;

        while (true) {
            input = scanner.next();
            if (input.equals(".")) {
                break;
            }
            students[studentCount] = input;
            studentCount++;
        }
        while (true) {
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
        /*
         * 4. READ ATTENDANCE
         */
        while (true) {
            String studentName = scanner.next();
            if (studentName.equals(".")) {
                break;
            }
            int time = parseNumber(scanner.next());
            int attendanceDate = parseNumber(scanner.next());
            String status = scanner.next();
            int studentIndex = findStudent(students, studentCount, studentName);
            int occurrenceIndex = findOccurrence(occurrenceTimes, occurrenceDates, occurrenceCount, time, attendanceDate);
            if (status.equals("HERE")) {
                attendance[studentIndex][occurrenceIndex] = 1;
            } else {
                attendance[studentIndex][occurrenceIndex] = -1;
            }
        }
        /*
         * 5. DISPLAY TIMETABLE HEADER
         */

        int i = 0;

        while (i < occurrenceCount) {
            System.out.printf("%4c",' ' , " "+occurrenceTimes[i] + ":00 " + occurrenceDays[i] + " " + occurrenceDates[i] + "|");
            i++;
        }
        System.out.println();
        /*
         * 6. DISPLAY STUDENTS AND ATTENDANCE
         */
        int studentIndex = 0;
        while (studentIndex < studentCount) {
            System.out.print(students[studentIndex] + " |");
            int occurrenceIndex = 0;
            while (occurrenceIndex < occurrenceCount) {
                int value = attendance[studentIndex][occurrenceIndex];
                if (value == 1) {
                    System.out.print(" 1|");
                } else if (value == -1) {
                    System.out.print(" -1|");
                } else {
                    System.out.print(" |");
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
    private int findStudent(String[] students, int studentCount, String name) {
        int i = 0;
        while (i < studentCount) {
            if (students[i].equals(name)) {
                return i;
            }
            i++;
        }
        return -1;
    }
    public static int findOccurrence(int[] occurrenceTimes,int[] occurrenceDates, int occurrenceCount, int time, int date) {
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