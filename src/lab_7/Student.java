package lab_7;

import java.util.Objects;

public class Student {

    private String firstName;
    private String lastName;
    private int recordBookNumber;
    private double averageGrade;

    public Student(String firstName, String lastName,
                   int recordBookNumber, double averageGrade) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.recordBookNumber = recordBookNumber;
        this.averageGrade = averageGrade;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getRecordBookNumber() {
        return recordBookNumber;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    // Порівняння студентів за номером залікової книжки.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student student = (Student) obj;

        return recordBookNumber == student.recordBookNumber;
    }

    // Формування хеш-коду за номером залікової книжки.
    @Override
    public int hashCode() {
        return Objects.hash(recordBookNumber);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName
                + ", № залікової книжки: " + recordBookNumber
                + ", середній бал: " + averageGrade;
    }
}