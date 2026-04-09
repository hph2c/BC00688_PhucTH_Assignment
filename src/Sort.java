import java.util.List;

public class Sort {
    public static void bubbleSort(List<Student> list, int criteria) {
        boolean swapped;
        int n = list.size();
        for (int i = 0; i < n - i - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i; j++) {
                if (criteria == 1) {
                    if (list.get(j).getMarks() > list.get(j + 1).getMarks()) {

                        Student temp = list.get(j);
                        list.set(j, list.get(j + 1));
                        list.set(j + 1, temp);
                        swapped = true;
                    }
                } else if (criteria == 2) {
                    if (list.get(j).getMarks() < list.get(j + 1).getMarks()) {
                        Student temp = list.get(j);
                        list.set(j, list.get(j + 1));
                        list.set(j + 1, temp);
                        swapped = true;
                    }
                }
            }
            if (!swapped) {
                break;
            }
        }

    }
    public static void insertionSort(List<Student> list, int criteria) {
        int n = list.size();
        for (int i = 1; i < n; i++) {
            Student key = list.get(i);
            int j = i - 1;

            if (criteria == 1) { // Ascending
                while (j >= 0 && list.get(j).getMarks() > key.getMarks()) {
                    list.set(j + 1, list.get(j));
                    j--;
                }
            } else if (criteria == 2) { // Descending
                while (j >= 0 && list.get(j).getMarks() < key.getMarks()) {
                    list.set(j + 1, list.get(j));
                    j--;
                }
            }
            list.set(j + 1, key);
        }
    }

    public static void quickSort(List<Student> list, int criteria) {
        quickSortHelper(list, 0, list.size() - 1, criteria);
    }

    private static void quickSortHelper(List<Student> list, int low, int high, int criteria) {
        if (low < high) {
            int pi = partition(list, low, high, criteria);
            quickSortHelper(list, low, pi - 1, criteria);
            quickSortHelper(list, pi + 1, high, criteria);
        }
    }

    private static int partition(List<Student> list, int low, int high, int criteria) {
        float pivot = list.get(high).getMarks();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (criteria == 1) { // Ascending
                if (list.get(j).getMarks() < pivot) {
                    i++;
                    swap(list, i, j);
                }
            } else if (criteria == 2) { // Descending
                if (list.get(j).getMarks() > pivot) {
                    i++;
                    swap(list, i, j);
                }
            }
        }
        swap(list, i + 1, high);
        return i + 1;
    }

    private static void swap(List<Student> list, int i, int j) {
        Student temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}

