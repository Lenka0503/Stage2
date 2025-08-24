package ru.aston.modul1;

public class Main {
    public static void main(String[] args) {

        MyHashMap<Integer, Student> studentDatabase = new MyHashMap<>();

        System.out.println("=== ДОБАВЛЕНИЕ СТУДЕНТОВ ===");
        Student student1 = new Student(1001, "Иван", "Иванов");
        Student student2 = new Student(1002, "Мария", "Петрова");
        Student student3 = new Student(1003, "Алексей", "Сидоров");
        studentDatabase.put(student1.getStudentId(), student1);
        studentDatabase.put(student2.getStudentId(), student2);
        studentDatabase.put(student3.getStudentId(), student3);
        System.out.println("Добавлено студентов: " + studentDatabase.size());
        System.out.println(studentDatabase);
        System.out.println("================================");

        System.out.println("===ПОИСК СТУДЕНТОВ===");
        Student foundStudent = studentDatabase.get(1002);
        System.out.println("Найден студент с ID 1002: " + foundStudent);
        Student notFound = studentDatabase.get(9999);
        System.out.println("Поиск несуществующего ID 9999: " + notFound);
        System.out.println("================================");

        System.out.println("===УДАЛЕНИЕ СТУДЕНТОВ===");
        Student removed = studentDatabase.remove(1001);
        System.out.println("Удален студент: " + removed);
        System.out.println("Размер после удаления: " + studentDatabase.size());
        Student notRemoved = studentDatabase.remove(9999);
        System.out.println("Попытка удалить несуществующего: " + notRemoved);
        System.out.println("================================");

        System.out.println("===ПРОВЕРКА МЕТОДА RESIZE===");
        for (int i = 0; i < 20; i++) {
            int studentId = 2001 + i;
            String firstName = "Имя";
            String lastName = "Фамилия";
            Student student = new Student(studentId, firstName, lastName);
            studentDatabase.put(student.getStudentId(), student);
        }
        System.out.println(studentDatabase);
    }
}