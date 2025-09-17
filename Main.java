public class Main {
    public static void main(String[] args) {
        try {
            Class clase1 = new Class("DS202", "Estructuras de Datos", 4);
            System.out.println("Clase creada: " + clase1.getName() + " (" + clase1.getId() + ") - " + clase1.getCredits() + " créditos");

            System.out.println("\n--- Inscribiendo estudiantes ---");
            boolean inscrito1 = clase1.enrollStudent("Carlos", "Garcia", "2001", 3, "Ingeniería de Sistemas");
            boolean inscrito2 = clase1.enrollStudent("Ana", "Montaño", "2002", 4, "Desarrollo de Software");
            boolean inscrito3 = clase1.enrollStudent("Sara", "Escobar", "2003", 2, "Ingeniería de Sistemas");
            boolean inscritoDuplicado = clase1.enrollStudent("Bryan", "Ruiz", "2002", 5, "Desarrollo de Software"); // Intento de duplicado

            System.out.println("Carlos Garcia inscrito: " + inscrito1);
            System.out.println("Ana Montaño inscrito: " + inscrito2);
            System.out.println("Sara Escobar inscrito: " + inscrito3);
            System.out.println("Intento de inscribir Bryan Ruiz con ID duplicado (2002): " + inscritoDuplicado);

            System.out.println("\n--- Lista de estudiantes inscritos ---");
            clase1.listAllStudents();

            System.out.println("\n--- Actualizando estudiante 2001 (Carlos Garcia) ---");
            boolean actualizado = clase1.updateStudent("2001", "Carlos", "Garcia Mejorado", 4, "Ingeniería de Sistemas");
            System.out.println("Actualización exitosa: " + actualizado);

            System.out.println("\n--- Lista después de la actualización ---");
            clase1.listAllStudents();

            System.out.println("\n--- Eliminando estudiante 2002 (Ana Montaño) ---");
            boolean eliminado = clase1.removeStudent("2002");
            System.out.println("Eliminación exitosa: " + eliminado);

            System.out.println("\n--- Lista después de la eliminación ---");
            clase1.listAllStudents();

            System.out.println("\n--- Intentando eliminar estudiante inexistente (9999) ---");
            boolean eliminadoInexistente = clase1.removeStudent("9999");
            System.out.println("Eliminación exitosa: " + eliminadoInexistente);

            System.out.println("\n--- Eliminando todos los estudiantes (simulando eliminación de clase) ---");
            clase1.deleteAllStudents();
            clase1.listAllStudents();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}