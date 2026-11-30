package lab_7;


import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class task_Main {

    public static void main(String[] args) {

        // Створення інституту
        Institute institute = new Institute("КПІ");

        // Створення факультетів
        Faculty faculty1 = new Faculty("Факультет інформаційних технологій");
        Faculty faculty2 = new Faculty("Факультет електроніки");
        Faculty faculty3 = new Faculty("Факультет телекомунікацій");

        // Додавання студентів
        faculty1.addStudent(new Student("Андрій", "Петренко", 101, 96.5));
        faculty1.addStudent(new Student("Олександр", "Іваненко", 102, 89.0));
        faculty1.addStudent(new Student("Максим", "Коваленко", 103, 98.0));
        faculty1.addStudent(new Student("Дмитро", "Шевченко", 104, 94.5));

        faculty2.addStudent(new Student("Іван", "Мельник", 201, 97.0));
        faculty2.addStudent(new Student("Богдан", "Ткаченко", 202, 92.0));
        faculty2.addStudent(new Student("Артем", "Бондаренко", 203, 99.0));

        faculty3.addStudent(new Student("Сергій", "Кравченко", 301, 95.5));
        faculty3.addStudent(new Student("Владислав", "Мороз", 302, 88.0));

        // Додавання факультетів до інституту
        institute.addFaculty(faculty1);
        institute.addFaculty(faculty2);
        institute.addFaculty(faculty3);


        // 1. Підрахунок загальної кількості студентів
        int totalStudents = 0;

        for (Faculty faculty : institute.getFaculties()) {
            totalStudents += faculty.getStudents().size();
        }

        System.out.println("Загальна кількість студентів: " + totalStudents);


        // 2. Пошук факультету з найбільшою кількістю студентів
        Faculty largestFaculty = null;
        int maxStudents = 0;

        Iterator iterator = institute.getFaculties().iterator();

        while (iterator.hasNext()) {
            Faculty faculty = (Faculty) iterator.next();

            if (faculty.getStudents().size() > maxStudents) {
                maxStudents = faculty.getStudents().size();
                largestFaculty = faculty;
            }
        }

        if (largestFaculty != null) {
            System.out.println("Найбільший факультет: " + largestFaculty.getName());
            System.out.println("Кількість студентів: " + maxStudents);
        }


        // 3. Пошук студентів із середнім балом від 95 до 100
        Set<Student> excellentStudents = new HashSet<>();

        for (Faculty faculty : institute.getFaculties()) {

            Iterator<Student> studentIterator = faculty.getStudents().iterator();

            while (studentIterator.hasNext()) {
                Student student = studentIterator.next();

                if (student.getAverageGrade() >= 95 &&
                        student.getAverageGrade() <= 100) {
                    excellentStudents.add(student);
                }
            }
        }

        System.out.println("\nСтуденти із середнім балом 95-100:");

        for (Student student : excellentStudents) {
            System.out.println(student);
        }


        // 4. Додаткова функція: кількість студентів на кожному факультеті
        Map<String, Integer> statistics = institute.getFacultyStatistics();

        System.out.println("\nСтатистика факультетів:");

        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " студентів");
        }
    }
}