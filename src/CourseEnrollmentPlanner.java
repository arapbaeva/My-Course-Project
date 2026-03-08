import java.util.*;

public class CourseEnrollmentPlanner {

    static HashMap<String, HashSet<String>> prereqs = new HashMap<>();
    static HashMap<String, HashSet<String>> completed = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Course Enrollment Planner");
        System.out.println("Type HELP to see commands");

        while (true) {

            System.out.print("> ");
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            String command = parts[0].toUpperCase();

            if (command.equals("HELP")) {
                System.out.println("Commands:");
                System.out.println("ADD_COURSE <course>");
                System.out.println("ADD_PREREQ <course> <prereq>");
                System.out.println("PREREQS <course>");
                System.out.println("COMPLETE <student> <course>");
                System.out.println("DONE <student>");
                System.out.println("CAN_TAKE <student> <course>");
                System.out.println("EXIT");
            }

            else if (command.equals("ADD_COURSE")) {

                if (parts.length < 2) {
                    System.out.println("Missing course name");
                    continue;
                }

                String c = parts[1];

                if (!prereqs.containsKey(c)) {
                    prereqs.put(c, new HashSet<>());
                }

                System.out.println("Added course: " + c);
            }

            else if (command.equals("ADD_PREREQ")) {

                if (parts.length < 3) {
                    System.out.println("Missing arguments");
                    continue;
                }

                String c = parts[1];
                String p = parts[2];

                if (c.equals(p)) {
                    System.out.println("A course cannot be its own prerequisite");
                    continue;
                }

                prereqs.putIfAbsent(c, new HashSet<>());
                prereqs.putIfAbsent(p, new HashSet<>());

                prereqs.get(c).add(p);

                System.out.println("Added prereq: " + p + " -> " + c);
            }

            else if (command.equals("PREREQS")) {

                if (parts.length < 2) {
                    System.out.println("Missing course name");
                    continue;
                }

                String c = parts[1];

                if (!prereqs.containsKey(c)) {
                    System.out.println("Course not found");
                } else {
                    System.out.println("Prereqs for " + c + ": " + prereqs.get(c));
                }
            }

            else if (command.equals("COMPLETE")) {

                if (parts.length < 3) {
                    System.out.println("Missing arguments");
                    continue;
                }

                String student = parts[1];
                String course = parts[2];

                completed.putIfAbsent(student, new HashSet<>());
                completed.get(student).add(course);

                System.out.println(student + " completed " + course);
            }

            else if (command.equals("DONE")) {

                if (parts.length < 2) {
                    System.out.println("Missing student name");
                    continue;
                }

                String student = parts[1];

                if (!completed.containsKey(student)) {
                    System.out.println("No record");
                } else {
                    System.out.println(student + " completed: " + completed.get(student));
                }
            }

            else if (command.equals("CAN_TAKE")) {

                if (parts.length < 3) {
                    System.out.println("Missing arguments");
                    continue;
                }

                String student = parts[1];
                String course = parts[2];

                HashSet<String> coursePrereqs = prereqs.get(course);

                if (coursePrereqs == null || coursePrereqs.isEmpty()) {
                    System.out.println("YES");
                    continue;
                }

                HashSet<String> done = completed.getOrDefault(student, new HashSet<>());

                boolean ok = true;

                for (String p : coursePrereqs) {
                    if (!done.contains(p)) {
                        ok = false;
                        break;
                    }
                }

                if (ok) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }

            else if (command.equals("EXIT")) {
                System.out.println("Goodbye!");
                break;
            }

            else {
                System.out.println("Unknown command");
            }
        }

        sc.close();
    }
}

