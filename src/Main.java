class Course {
        public String name;
        public String instructor;
        public int credits;

        Course(String name, String instructor, int credits) {
            this.name = name;
            this.instructor = instructor;
            this.credits = credits;
        }
        public String getName() {
            return name;
        }
        public String getInstructor() {
            return instructor;
        }
        public int getCredits() {
            return credits;
        }
        public String toString() {
            return "Course {name = " + name + ", Instructor = " + instructor + ", Credits = " + credits + "}";
        }
    }


    class AssignmentTask {
    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;
    private boolean urgent;

    AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
        this.urgent = false;
    }
    public String getTitle() {
        return title;
    }
        public Course getCourse() {
            return course;
        }
        public int getEstimatedHours() {
            return estimatedHours;
        }
        public int getDaysUntilDue() {
            return daysUntilDue;
        }
        public boolean isCompleted() {
        return completed;
        }
        public void markCompleted() {
        this.completed = true;
        System.out.println("Task '" + title + "' - Completed!");
        }
        public boolean isUrgent() {
            return !completed && daysUntilDue <= 2;
        }
        public String toString() {
        return String.format("Assignment Task {title = '" + title + "', Course = '" +
                course.getName() + "', Estimated Hours = " + estimatedHours +
                ", Deadline = " + daysUntilDue + ", Completed = " + completed + "}");
        }
    }


    class StudySession {
        private Course course;
        private int minutes;

        StudySession(Course course, int minutes) {
            this.course = course;
            this.minutes = minutes;
        }
        public Course getCourse() {
            return course;
        }
        public int getMinutes() {
            return minutes;
        }
        public double hours() {
            return minutes / 60.0;
        }
        public String toString() {
            return " Study Session {course = '" + course.getName() + "', minutes = " + minutes + "}";
        }
    }



        public class Main {
            public static void main(String[] args) {
                System.out.println();
                System.out.println("========= CAMPUS LIFE =========");
                System.out.println();
                System.out.println("    - Courses -");
                Course myCourse = new Course("Programming Language", "Azhar Kazakbaeva", 6);
                Course myCourses = new Course("Calculus", "Hussein Chebsi", 4);
                Course[] allCourses = {myCourse, myCourses};
                for (Course course : allCourses) {
                    System.out.println(" -> " + course);
                }

                Course programming = new Course("Programming Language", "Azhar Kazakbaeva", 6);
                Course calculus = new Course("Calculus", "Hussein Chebsi", 6);
                Course discreteMath = new Course("Discrete Math", "Lilia Kadimovna", 6);
                Course publicSpeaking = new Course("Public Speaking", "Ainuru Zholchieva", 1);
                AssignmentTask pl = new AssignmentTask("LabWork №1: CampusLife planer", programming, 6, 4);
                AssignmentTask math = new AssignmentTask("H/W: Integrals", calculus, 1, 1);
                AssignmentTask dis = new AssignmentTask("Shortest Path in graphs", discreteMath, 1, 2);
                AssignmentTask pss = new AssignmentTask("Art of ps book", publicSpeaking, 1, 1);
                System.out.println();


                System.out.println("    - Assignments - ");
                System.out.println(pl);
                System.out.println(math);
                System.out.println(dis);
                System.out.println(pss);
                System.out.println();


                System.out.println("     - Sessions - ");
                StudySession session1 = new StudySession(programming, 120);
                StudySession session2 = new StudySession(calculus, 120);
                StudySession session3 = new StudySession(publicSpeaking, 180);
                StudySession session4 = new StudySession(discreteMath, 90);
                System.out.println(session1);
                System.out.println(session2);
                System.out.println(session3);
                System.out.println(session4);
                System.out.println();


                System.out.println("!!!!! URGENT !!!!!");
                AssignmentTask[] tasks = {pl, math, dis, pss};
                for (AssignmentTask task : tasks) {
                    if (task.isUrgent()) {
                        System.out.println("- " + task.getTitle() + " - " + task.getCourse().getName()+ ": " + task.getDaysUntilDue() + " days left");
                    }
                }
                System.out.println();
                System.out.println();
                System.out.println("========== NEAT INFO OF COURSES ==========");
                System.out.println();
                System.out.println("      - Courses -");
                System.out.println("Course name: " + myCourse.getName());
                System.out.println("Instructor: " + myCourse.getInstructor());
                System.out.println("Credits: " + myCourse.getCredits());
                System.out.println();
                System.out.println("Course name: " + myCourses.getName());
                System.out.println("Instructor: " + myCourses.getInstructor());
                System.out.println("Credits: " + myCourses.getCredits());
                System.out.println();
                System.out.println();

                System.out.println("       - Assignments - ");
                System.out.println("Title: " + pl.getTitle());
                System.out.println("Course: " + pl.getCourse().getName());
                System.out.println("Instructor: " + pl.getCourse().getInstructor());
                System.out.println("continuation hours: " + pl.getEstimatedHours());
                System.out.println("Days till deadline: " + pl.getDaysUntilDue());
                System.out.println("Completed?: " + (pl.isCompleted() ? "Yes" : "No"));
                System.out.println("Urgent?: " + (pl.isUrgent() ? "Yes!" : "No"));
                System.out.println();

                System.out.println("Title: " + math.getTitle());
                System.out.println("Course: " + math.getCourse().getName());
                System.out.println("Instructor: " + math.getCourse().getInstructor());
                System.out.println("continuation hours: " + math.getEstimatedHours());
                System.out.println("Days till deadline: " + math.getDaysUntilDue());
                System.out.println("Completed?: " + (math.isCompleted()  ? "Yes" : "No"));
                System.out.println("Urgent?: " + (math.isUrgent() ? "Yes!" : "No"));
                System.out.println();

                System.out.println("Title: " + dis.getTitle());
                System.out.println("Course: " + dis.getCourse().getName());
                System.out.println("Instructor: " + dis.getCourse().getInstructor());
                System.out.println("continuation hours: " + dis.getEstimatedHours());
                System.out.println("Days till deadline: " + dis.getDaysUntilDue());
                System.out.println("Completed?: " + (dis.isCompleted() ? "Yes" : "No"));
                System.out.println("Urgent?: " + (dis.isUrgent() ? "Yes!" : "No"));
                System.out.println();

                System.out.println("Title: " + pss.getTitle());
                System.out.println("Course: " + pss.getCourse().getName());
                System.out.println("Instructor: " + pss.getCourse().getInstructor());
                System.out.println("continuation hours: " + pss.getEstimatedHours());
                System.out.println("Days till deadline: " + pss.getDaysUntilDue());
                System.out.println("Completed?: " + (pss.isCompleted() ? "Yes" : "No"));
                System.out.println("Urgent?: " + (pss.isUrgent() ? "Yes!" : "No"));
                System.out.println();
                System.out.println();

                System.out.println("      - Sessions -");
                System.out.println("Session 1:");
                System.out.println("Course: " + session1.getCourse().getName());
                System.out.println("Minutes: " + session1.getMinutes());
                System.out.println("Hours: " + session1.hours());
                System.out.println();
                System.out.println("Session 2:");
                System.out.println("Course: " + session2.getCourse().getName());
                System.out.println("Minutes: " + session2.getMinutes());
                System.out.println("Hours: " + session2.hours());
                System.out.println();
                System.out.println("Session 3:");
                System.out.println("Course: " + session3.getCourse().getName());
                System.out.println("Minutes: " + session3.getMinutes());
                System.out.println("Hours: " + session3.hours());
                System.out.println();
                System.out.println("Session 4:");
                System.out.println("Course: " + session4.getCourse().getName());
                System.out.println("Minutes: " + session4.getMinutes());
                System.out.println("Hours: " + session4.hours());
                System.out.println();
                System.out.println();

                pl.markCompleted();
                math.markCompleted();

                System.out.println();
                System.out.println("=== AFTER MARKS ===");
                System.out.println("Title: " + pl.getTitle());
                System.out.println("Course: " + pl.getCourse().getName());
                System.out.println("Completed?: " + (pl.isCompleted()  ? "Yes" : "No"));
                System.out.println("Urgent?: " + (pl.isUrgent() ? "Yes!" : "Done"));
                System.out.println();
                System.out.println("Title: " + math.getTitle());
                System.out.println("Course: " + math.getCourse().getName());
                System.out.println("Completed?: " + (math.isCompleted()  ? "Yes" : "No"));
                System.out.println("Urgent?: " + (math.isUrgent() ? "Yes!" : "Done"));
                System.out.println();
            }
        }
