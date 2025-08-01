package in.main;

import in.main.entities.Students;
import in.main.services.StudentService;
import in.main.services.StudentServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class SpringBootCrudSpringJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootCrudSpringJpaApplication.class, args);
		StudentService stdService = context.getBean(StudentServiceImpl.class);
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n======= Student CRUD Menu =======");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. View Student By ID");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");

			int choice = readInt(sc);

			switch (choice) {
				case 1:
					Students s1 = new Students();
					sc.nextLine(); // consume leftover newline
					System.out.print("Enter name: ");
					s1.setName(sc.nextLine());

					System.out.print("Enter roll number: ");
					s1.setRollNo(readInt(sc));

					System.out.print("Enter marks: ");
					s1.setMarks(readFloat(sc));

					if (stdService.addStudentsDetails(s1)) {
						System.out.println("Student added successfully.");
					} else {
						System.out.println("Failed to add student.");
					}
					break;

				case 2:
					List<Students> allStudents = stdService.getAllStudenntsDetails();
					if (allStudents.isEmpty()) {
						System.out.println("No students found.");
					} else {
						allStudents.forEach(System.out::println);
					}
					break;

				case 3:
					System.out.print("Enter student ID: ");
					Long id = readLong(sc);
					Students student = stdService.getStudentById(id);
					if (student != null) {
						System.out.println(student);
					} else {
						System.out.println("Student not found.");
					}
					break;

				case 4:
					System.out.print("Enter ID to update: ");
					Long upId = readLong(sc);
					Students existing = stdService.getStudentById(upId);
					if (existing != null) {
						sc.nextLine(); // consume leftover newline
						System.out.print("Enter new name: ");
						existing.setName(sc.nextLine());

						System.out.print("Enter new roll number: ");
						existing.setRollNo(readInt(sc));

						System.out.print("Enter new marks: ");
						existing.setMarks(readFloat(sc));

						if (stdService.updateStudent(existing)) {
							System.out.println("Student updated successfully.");
						} else {
							System.out.println("Update failed.");
						}
					} else {
						System.out.println("Student not found.");
					}
					break;

				case 5:
					System.out.print("Enter ID to delete: ");
					Long delId = readLong(sc);
					if (stdService.deleteStudent(delId)) {
						System.out.println("Student deleted successfully.");
					} else {
						System.out.println("Delete failed.");
					}
					break;

				case 6:
					System.out.println("Exiting program.");
					sc.close();
					System.exit(0);
					break;

				default:
					System.out.println("Invalid choice. Please enter a number between 1 and 6.");
			}
		}
	}

	// ======== Helper methods for safe input handling ========

	public static int readInt(Scanner sc) {
		while (true) {
			try {
				return Integer.parseInt(sc.next());
			} catch (NumberFormatException e) {
				System.out.print("Invalid input. Please enter a valid integer: ");
			}
		}
	}

	public static float readFloat(Scanner sc) {
		while (true) {
			try {
				return Float.parseFloat(sc.next());
			} catch (NumberFormatException e) {
				System.out.print("Invalid input. Please enter a valid decimal number: ");
			}
		}
	}

	public static long readLong(Scanner sc) {
		while (true) {
			try {
				return Long.parseLong(sc.next());
			} catch (NumberFormatException e) {
				System.out.print("Invalid input. Please enter a valid long number: ");
			}
		}
	}
}
