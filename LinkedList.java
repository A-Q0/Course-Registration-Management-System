public class LinkedList {
    Node head;
    static final int LimitActiveStudents = 30;

    public LinkedList(){
        head = null;
    }

    public int getActiveStudentsNumber() {
        Node Student = head;
        int count = 0;
        while (Student != null) {
            if (Student.Status.equals("active")) {
                count++;
            }
            Student = Student.next;
        }
        return count;
    }

    public void isEmpty(){
        if(head == null)
            System.out.println("There are no registered students.");
        else{
            System.out.println("There are registered students.");
        }

    }

    public void addStudentFromCvs(String Line) {
        Node newStudent = new Node(Line);
        insertStudent(newStudent);

    }

    public void AddNewStudent(String Name , String Id){ //to add a new student
        Node newStudent = new Node(Name+","+Id+",waiting");
        insertStudent(newStudent);

        System.out.println("\n" + newStudent + " He has been added to the registration waiting list.");
    }

    public void insertStudent(Node newStudent) {
        if (head == null) {
            head = newStudent;
        } else {
            Node currentStudent = head;
            while (currentStudent.next != null) {
                currentStudent = currentStudent.next;
            }
            currentStudent.next = newStudent;
        }
    }

    public void updateStatus(String studentId) {
        Node Student = head;
        while (Student != null) {
            if (Student.Id.equals(studentId)) {

                Student.Status = "dropped";
                System.out.println("Updated status of student " + Student.Name + " to dropped.");
                return;
            }
            Student = Student.next;
        }
        System.out.println("Student not found.");
    }

    public void printAll(){ // to print all registered students
        printActiveList();
        printWaitingList();
        printDroppedList();
    }

    public void printActiveList() { // To view students on the active list
        printStudentsByStatus("active");
    }
    public void printWaitingList() { // To view students on the waiting list
        printStudentsByStatus("waiting");
    }
    public void printDroppedList() { // To view students on the dropped list
        printStudentsByStatus("dropped");
    }

    public void printStudentsByStatus(String status) { // print list of students by status
        Node Student = head;
        boolean empty = true;
        System.out.println(status + " List:");
        while (Student != null) {
            if (Student.Status.equals(status)) {
                empty = false;
                System.out.println(Student); // calls .toString()
            }
            Student = Student.next;
        }

        if (empty) {
            System.out.println("None.");
        }
    }

    public void findStudent(String studentData){
        Node Student = head;
        while (Student != null) {
            if (Student.Id.equals(studentData) || Student.Name.equals(studentData)) {

                System.out.println("Student name: "+Student.Name+" Student id: "+Student.Id+" Student status: "+Student.Status);
                return;
            }
            Student = Student.next;
        }
        System.out.println("Student not found.");
    }
        public int countStudents() {
        int count = 0;
        Node current = head;
        while (current != null) {
            if (current.Status.equals("active")) {
                count++;
            }
            current = current.next;
        }
        return count;
    }
    public void enrollStudents() {
        int activeCount = countStudents();
        
        Node current = head;
        while (current != null && activeCount < 30) {
            if (current.Status.equals("waiting")) {
                //link with the linked list
                current.Status = "active"; 
                activeCount++;
            }
            current = current.next;
        }

        if (activeCount >= 30) {
            System.out.println("Registered list is full.");
        } else 
            System.out.println("Enrollment complete, the number of active student is: " + activeCount); } 
}
