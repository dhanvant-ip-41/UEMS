import java.util.ArrayList;
import java.util.Scanner;

public class ExamService {
    private ArrayList<Teacher> teachers = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<QuestionSet> questionSets = new ArrayList<>();
    private ArrayList<Score> scores = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    private int teacherIdCounter = 1;
    private int courseIdCounter = 1;
    private int studentIdCounter = 1;
    private int questionIdCounter = 1;

    public ExamService() {
        preloadData();
    }

    private void preloadData() {
        teachers.add(new Teacher(teacherIdCounter++, "Ravi Kumar", "CSE", "Assistant Professor"));
        courses.add(new Course(courseIdCounter++, "Java Programming", "CSE", 1));
        students.add(new Student(studentIdCounter++, "Arun", "arun@email.com", "9876543210", 1));
        students.add(new Student(studentIdCounter++, "Priya", "priya@email.com", "9876543211", 1));

        String[] questions = {
            "What is JVM?",
            "Which keyword is used for inheritance?",
            "Which collection stores unique values?"
        };
        String[][] options = {
            {"Java Virtual Machine", "Java Visual Machine", "Java Variable Machine", "Java Value Machine"},
            {"extends", "implements", "inherit", "super"},
            {"ArrayList", "HashSet", "LinkedList", "Vector"}
        };
        int[] correctAnswers = {1, 1, 2};

        questionSets.add(new QuestionSet(questionIdCounter++, "CSE", 1, questions, options, correctAnswers));
    }

    public void addTeacher() {
        System.out.print("Enter Teacher Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        Teacher teacher = new Teacher(teacherIdCounter++, name, dept, category);
        teachers.add(teacher);
        System.out.println("Teacher added successfully! Teacher ID: " + teacher.getId());
    }

    public void addCourse() {
        System.out.print("Enter Teacher ID: ");
        int tid = scanner.nextInt();
        scanner.nextLine();

        boolean teacherExists = false;
        for (Teacher t : teachers) {
            if (t.getId() == tid) {
                teacherExists = true;
                break;
            }
        }

        if (!teacherExists) {
            System.out.println("Teacher ID does not exist!");
            return;
        }

        System.out.print("Enter Course Name: ");
        String cname = scanner.nextLine();
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();

        Course course = new Course(courseIdCounter++, cname, dept, tid);
        courses.add(course);
        System.out.println("Course added successfully! Course ID: " + course.getCid());
    }

    public void registerStudent() {
        System.out.println("Available Courses:");
        for (Course c : courses) {
            System.out.println(c.getCid() + ". " + c.getCname() + " (" + c.getDept() + ")");
        }

        System.out.print("Enter Course ID: ");
        int cid = scanner.nextInt();
        scanner.nextLine();

        boolean courseExists = false;
        for (Course c : courses) {
            if (c.getCid() == cid) {
                courseExists = true;
                break;
            }
        }

        if (!courseExists) {
            System.out.println("Course ID does not exist!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phno = scanner.nextLine();

        Student student = new Student(studentIdCounter++, name, email, phno, cid);
        students.add(student);
        System.out.println("Student registered successfully! Student ID: " + student.getSid());
    }

    public void createQuestionPaper() {
        System.out.println("Available Courses:");
        for (Course c : courses) {
            System.out.println(c.getCid() + ". " + c.getCname() + " (" + c.getDept() + ")");
        }

        System.out.print("Enter Course ID: ");
        int cid = scanner.nextInt();
        scanner.nextLine();

        boolean courseExists = false;
        String dept = "";
        for (Course c : courses) {
            if (c.getCid() == cid) {
                courseExists = true;
                dept = c.getDept();
                break;
            }
        }

        if (!courseExists) {
            System.out.println("Course ID does not exist!");
            return;
        }

        String[] questions = new String[3];
        String[][] options = new String[3][4];
        int[] correctAnswers = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("\nQuestion " + (i + 1) + ":");
            System.out.print("Enter question: ");
            questions[i] = scanner.nextLine();

            for (int j = 0; j < 4; j++) {
                System.out.print("Enter option " + (j + 1) + ": ");
                options[i][j] = scanner.nextLine();
            }

            System.out.print("Enter correct option number (1-4): ");
            correctAnswers[i] = scanner.nextInt();
            scanner.nextLine();
        }

        QuestionSet questionSet = new QuestionSet(questionIdCounter++, dept, cid, questions, options, correctAnswers);
        questionSets.add(questionSet);
        System.out.println("Question paper created successfully! Question Set ID: " + questionSet.getQid());
    }

    public void attendExam() {
        System.out.print("Enter Student ID: ");
        int sid = scanner.nextInt();
        scanner.nextLine();

        boolean studentExists = false;
        int studentCid = 0;
        String studentName = "";
        for (Student s : students) {
            if (s.getSid() == sid) {
                studentExists = true;
                studentCid = s.getCid();
                studentName = s.getName();
                break;
            }
        }

        if (!studentExists) {
            System.out.println("Student ID does not exist!");
            return;
        }

        for (Score sc : scores) {
            if (sc.getSid() == sid) {
                System.out.println("You have already attempted the exam!");
                return;
            }
        }

        QuestionSet questionSet = null;
        for (QuestionSet qs : questionSets) {
            if (qs.getCid() == studentCid) {
                questionSet = qs;
                break;
            }
        }

        if (questionSet == null) {
            System.out.println("No question paper available for your course!");
            return;
        }

        System.out.println("\n===== EXAM STARTED =====");
        System.out.println("Student: " + studentName);
        System.out.println("Question Set ID: " + questionSet.getQid());
        System.out.println("========================\n");

        int correctCount = 0;
        String[] questions = questionSet.getQuestions();
        String[][] options = questionSet.getOptions();
        int[] correctAnswers = questionSet.getCorrectAnswers();

        for (int i = 0; i < 3; i++) {
            System.out.println("Q" + (i + 1) + ": " + questions[i]);
            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + options[i][j]);
            }
            System.out.print("Your answer (1-4): ");
            int answer = scanner.nextInt();
            scanner.nextLine();

            if (answer == correctAnswers[i]) {
                correctCount++;
            }
        }

        int finalScore = (correctCount * 100) / 3;
        Score score = new Score(sid, questionSet.getQid(), finalScore);
        scores.add(score);

        System.out.println("\n===== EXAM COMPLETED =====");
        System.out.println("Your Score: " + finalScore + "/100");
        System.out.println("==========================");
    }

    public void viewScores() {
        if (scores.isEmpty()) {
            System.out.println("No scores available!");
            return;
        }

        System.out.println("\n===== SCORE REPORT =====");
        for (Score sc : scores) {
            String studentName = "";
            String courseName = "";
            
            for (Student s : students) {
                if (s.getSid() == sc.getSid()) {
                    studentName = s.getName();
                    for (Course c : courses) {
                        if (c.getCid() == s.getCid()) {
                            courseName = c.getCname();
                            break;
                        }
                    }
                    break;
                }
            }

            System.out.println("Student: " + studentName);
            System.out.println("Course: " + courseName);
            System.out.println("Score: " + sc.getScore() + "/100");
            System.out.println("------------------------");
        }
    }
}
