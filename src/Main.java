import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    Scanner sc = new Scanner(System.in);
    private List<Student> list = new ArrayList<>();
    private String id;
    private String name;
    private float mark;



    public void create() {
        System.out.print("Number of students you want to enter: ");
        int amount = sc.nextInt();
        sc.nextLine();
        for (int i = 1; i <= amount; i++) {
            Student student = new Student();

            System.out.print("ID: ");
            id = sc.nextLine();
            student.setId(id);
            System.out.print("Name student " + i + ": ");
            name = sc.nextLine();
            student.setName(name);
            System.out.print("Mark: ");
            mark = Float.parseFloat(sc.nextLine());
            student.setMarks(mark);
            list.add(student);
        }
        System.out.println("Add student success!!!");
    }

    public void print(Student st) {
        System.out.println("Student id: " + st.getId());
        System.out.println("Student name: " + st.getName());
        System.out.println("Student mark: " + st.getMarks());
        System.out.println("Student academic ability: " + st.getAcademicAbility());
        System.out.println("");
    }

    public void printOut() {
        System.out.println("List student: ");
        for (Student st: list) {
            print(st);
        }
    }

    public void listMenu() {
        System.out.println("\t\t\t\t\t|------------------------------Menu-------------------------------|");
        System.out.println("\t\t\t\t\t| 1. Enter a list of students                                     |");
        System.out.println("\t\t\t\t\t| 2. Print out list of students                                   |");
        System.out.println("\t\t\t\t\t| 3. Find student by ID entered from the keyboard. (Linear Search)|");
        System.out.println("\t\t\t\t\t| 4. Find student by ID entered from the keyboard. (Binary Search)|");
        System.out.println("\t\t\t\t\t| 5. Delete student by ID                                         |");
        System.out.println("\t\t\t\t\t| 6. Sort student by mark. (Bubble Sort)                          |");
        System.out.println("\t\t\t\t\t| 7. Sort student by mark. (Insertion Sort)                       |");
        System.out.println("\t\t\t\t\t| 8. Sort student by mark. (Quick Sort)                           |");
        System.out.println("\t\t\t\t\t| 0. Exit                                                         |");
        System.out.println("\t\t\t\t\t|-----------------------------------------------------------------|");
    }

    public boolean repeatFunction() {
        do {
            int option = 0;
            System.out.print("Press 1 to continue with function or 0 to Menu: ");
            option = sc.nextInt();

            if (option == 0) {
                menu();        // về menu chính
                return false;  // dừng việc lặp function hiện tại
            }
            else if (option == 1) {
                return true;   // tiếp tục function hiện tại
            }
            else {
                System.out.println("    !! Wrong option !! Please enter only 0 or 1");
                // tiếp tục hỏi lại
            }
        } while (true);
    }

    public void menu() {
        int option = 0;
        int function;
        do {
            listMenu();
            try {
                do {
                    System.out.println("Enter the program you want to choose ");
                    function = sc.nextInt();
                    System.out.println("");
                    switch (function) {
                        case 1:
                            do {
                                create();
                            }while (repeatFunction());
                            break;
                        case 2:
                            do {
                                printOut();
                            }while (repeatFunction());
                            break;
                        case 3:
                            do {
                                findStudentLinear();
                            } while (repeatFunction());
                            break;
                        case 4:
                            do {
                                findStudentBinary();
                            } while (repeatFunction());
                            break;
                        case 5:
                            do {
                                deleteStudentById();
                            } while (repeatFunction());
                            break;
                        case 6:
                            do {
                                sortMarkBubble();
                            } while (repeatFunction());
                            break;
                        case 7:
                            do {
                                sortMarkInsertion();
                            } while (repeatFunction());
                            break;
                        case 8:
                            do {
                                sortMarkQuick();
                            } while (repeatFunction());
                            break;
                        case 0:
                            System.out.println("Exited");
                            System.exit(0);
                        default:
                            System.out.println("    !!Wrong option!! ");
                    }
                }while (true);
            }catch (Exception ex) {
                System.out.println(" ");
                System.out.println(ex.getMessage());
            }
        }while (option == 1 || option > 2);
    }

    public static void main(String[] args) {
        Main menu = new Main();
        menu.menu();
    }
    public void sortMarkInsertion() {
        while (true) {
            System.out.print("Ascending (1) Descending (2): ");
            int chose = sc.nextInt();
            if (chose == 1 || chose == 2) {
                Sort.insertionSort(list, chose);
                break;
            }
        }
        System.out.print("List student after sort: ");
        printOut();
    }

    public void sortMarkQuick() {
        while (true) {
            System.out.print("Ascending (1) Descending (2): ");
            int chose = sc.nextInt();
            if (chose == 1 || chose == 2) {
                Sort.quickSort(list, chose);
                break;
            }
        }
        System.out.print("List student after sort: ");
        printOut();
    }
    public void sortMarkBubble() {
        while (true) {
            System.out.print("Ascending (1) Descending (2): ");
            int chose = sc.nextInt();
            if (chose == 1 || chose == 2) {
                Sort.bubbleSort(list, chose);
                break;
        }
    }

    System.out.print("List student after sort: ");
        printOut();
    }
    // ====================== CASE 3: LINEAR SEARCH ======================
    public void findStudentLinear() {
        if (list.isEmpty()) {
            System.out.println("List is empty! Please add students first.");
            return;
        }
        System.out.print("Enter student ID to find: ");
        sc.nextLine(); // clean buffer
        String searchId = sc.nextLine().trim();

        boolean found = false;
        for (Student st : list) {
            if (st.getId().equalsIgnoreCase(searchId)) {
                System.out.println(">>> Student found:");
                print(st);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Not found student with ID: " + searchId);
        }
    }

    // ====================== CASE 4: BINARY SEARCH ======================
    public void findStudentBinary() {
        if (list.isEmpty()) {
            System.out.println("List is empty! Please add students first.");
            return;
        }

        // Binary Search yêu cầu danh sách đã được sắp xếp theo ID
        System.out.println("Note: Binary Search requires the list to be sorted by ID first.");
        System.out.print("Enter student ID to find: ");
        sc.nextLine();
        String searchId = sc.nextLine().trim();

        // Tạo bản sao và sort theo ID để thực hiện Binary Search
        List<Student> sortedList = new ArrayList<>(list);
        sortedList.sort((s1, s2) -> s1.getId().compareToIgnoreCase(s2.getId()));

        int low = 0;
        int high = sortedList.size() - 1;
        boolean found = false;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            Student midStudent = sortedList.get(mid);

            int compare = midStudent.getId().compareToIgnoreCase(searchId);

            if (compare == 0) {
                System.out.println(">>> Student found (Binary Search):");
                print(midStudent);
                found = true;
                break;
            } else if (compare < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Not found student with ID: " + searchId);
        }
    }

    // ====================== CASE 5: DELETE BY ID ======================
    public void deleteStudentById() {
        if (list.isEmpty()) {
            System.out.println("List is empty! Nothing to delete.");
            return;
        }

        System.out.print("Enter student ID to delete: ");
        sc.nextLine();
        String deleteId = sc.nextLine().trim();

        boolean deleted = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equalsIgnoreCase(deleteId)) {
                System.out.println("Deleted student:");
                print(list.get(i));
                list.remove(i);
                deleted = true;
                break;
            }
        }

        if (deleted) {
            System.out.println("Delete student success!!!");
        } else {
            System.out.println("Not found student with ID: " + deleteId);
        }
    }
}