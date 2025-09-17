public class Class {
    private String id;
    private String name;
    private int credits;
    private Student head;

    public Class(String id, String name, int credits) throws IllegalArgumentException {
        if (credits <= 0) {
            throw new IllegalArgumentException("Los créditos deben ser un número positivo.");
        }
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.head = null;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) throws IllegalArgumentException {
        if (credits <= 0) {
            throw new IllegalArgumentException("Los créditos deben ser un número positivo.");
        }
        this.credits = credits;
    }

    public boolean enrollStudent(String firstName, String lastName, String idNumber, int semester, String program) {
        if (findStudentById(idNumber) != null) {
            return false;
        }

        Student newStudent = new Student(firstName, lastName, idNumber, semester, program);

        if (head == null) {
            head = newStudent;
            return true;
        }

        if (idNumber.compareTo(head.idNumber) < 0) {
            newStudent.next = head;
            head = newStudent;
            return true;
        }

        Student current = head;
        while (current.next != null && idNumber.compareTo(current.next.idNumber) > 0) {
            current = current.next;
        }

        newStudent.next = current.next;
        current.next = newStudent;
        return true;
    }

    public Student findStudentById(String idNumber) {
        Student current = head;
        while (current != null) {
            if (current.idNumber.equals(idNumber)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateStudent(String idNumber, String firstName, String lastName, int semester, String program) {
        Student student = findStudentById(idNumber);
        if (student == null) {
            return false;
        }
        student.firstName = firstName;
        student.lastName = lastName;
        student.semester = semester;
        student.program = program;
        return true;
    }

    public void listAllStudents() {
        if (head == null) {
            System.out.println("No hay estudiantes inscritos.");
            return;
        }

        Student current = head;
        while (current != null) {
            System.out.println("ID: " + current.idNumber + " | Nombre: " + current.firstName + " " + current.lastName +
                    " | Semestre: " + current.semester + " | Programa: " + current.program);
            current = current.next;
        }
    }

    public boolean removeStudent(String idNumber) {
        if (head == null) {
            return false;
        }

        if (head.idNumber.equals(idNumber)) {
            head = head.next;
            return true;
        }

        Student current = head;
        while (current.next != null && !current.next.idNumber.equals(idNumber)) {
            current = current.next;
        }

        if (current.next == null) {
            return false;
        }

        current.next = current.next.next;
        return true;
    }

    public void deleteAllStudents() {
        head = null;
    }
}