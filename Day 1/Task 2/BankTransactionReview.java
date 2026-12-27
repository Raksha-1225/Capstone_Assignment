import java.util.*;
import java.time.*;

public class BankTransactionReview {

    // Transaction class

    static class Transaction {
        int id;
        String account;
        int amount;
        String merchant;
        String time;

        Transaction(int id, String account, int amount,
                    String merchant, String time) {
            this.id = id;
            this.account = account;
            this.amount = amount;
            this.merchant = merchant;
            this.time = time;
        }
    }

    static void display(Transaction[] a) {
        for (Transaction t : a) {
            System.out.println(t.id + " " + t.account + " "
                    + t.amount + " " + t.merchant + " " + t.time);
        }
    }

    // TASK 1: LINEAR SEARCH COMPARISONS

    static int linearSearch(int[] a, int target) {
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            count++;

            if (a[i] == target)
                break;
        }

        return count;
    }

    // BINARY SEARCH COMPARISONS

    static int binarySearch(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        int count = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            count++;

            if (a[mid] == target)
                break;
            else if (a[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return count;
    }

    // TASK 2: INSERTION SORT

    static void insertionSort(Transaction[] a) {
        for (int i = 1; i < a.length; i++) {
            Transaction key = a[i];
            int j = i - 1;

            while (j >= 0 &&
                    a[j].time.compareTo(key.time) > 0) {

                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] = key;
        }
    }

    // MERGE SORT

    static void mergeSort(Transaction[] a, int low, int high) {
        if (low >= high)
            return;

        int mid = (low + high) / 2;

        mergeSort(a, low, mid);
        mergeSort(a, mid + 1, high);

        Transaction[] temp =
                new Transaction[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {
            if (a[i].time.compareTo(a[j].time) <= 0)
                temp[k++] = a[i++];
            else
                temp[k++] = a[j++];
        }

        while (i <= mid)
            temp[k++] = a[i++];

        while (j <= high)
            temp[k++] = a[j++];

        for (i = 0; i < temp.length; i++)
            a[low + i] = temp[i];
    }

    // TASK 3: DUPLICATE TRANSACTIONS

    static void findDuplicates(Transaction[] a) {

        HashMap<String, LocalDateTime> map =
                new HashMap<>();

        for (Transaction t : a) {

            String key = t.account + "-"
                    + t.amount + "-" + t.merchant;

            LocalDateTime current =
                    LocalDateTime.parse(t.time);

            if (map.containsKey(key)) {

                LocalDateTime previous = map.get(key);

                long seconds = Duration.between(
                        previous, current).getSeconds();

                if (seconds <= 60) {
                    System.out.println(
                            "Duplicate Transaction: " + t.id);
                }
            }

            map.put(key, current);
        }
    }

    // TASK 4: MANUAL STACK

    static class MyStack {
        String[] data = new String[10];
        int top = -1;

        void push(String value) {
            if (top < data.length - 1)
                data[++top] = value;
            else
                System.out.println("Stack Full");
        }

        String pop() {
            if (top == -1)
                return "Stack Empty";

            return data[top--];
        }
    }

    // MANUAL QUEUE

    static class MyQueue {
        int[] data = new int[10];

        int start = 0;
        int end = 0;
        int size = 0;

        void add(int value) {
            if (size < data.length) {
                data[end] = value;
                end = (end + 1) % data.length;
                size++;
            } else {
                System.out.println("Queue Full");
            }
        }

        int remove() {
            if (size == 0)
                return -1;

            int value = data[start];

            start = (start + 1) % data.length;
            size--;

            return value;
        }
    }

    // TASK 5: BRUTE FORCE MINIMUM AND MAXIMUM

    static int bruteCount = 0;
    static int divideCount = 0;

    static int[] bruteForce(int[] a) {

        int min = a[0];
        int max = a[0];

        for (int i = 1; i < a.length; i++) {

            bruteCount++;

            if (a[i] < min)
                min = a[i];

            bruteCount++;

            if (a[i] > max)
                max = a[i];
        }

        return new int[]{min, max};
    }

    // DIVIDE AND CONQUER

    static int[] divideConquer(int[] a, int low, int high) {

        if (low == high)
            return new int[]{a[low], a[low]};

        if (high == low + 1) {

            divideCount++;

            if (a[low] < a[high])
                return new int[]{a[low], a[high]};
            else
                return new int[]{a[high], a[low]};
        }

        int mid = (low + high) / 2;

        int[] left = divideConquer(a, low, mid);

        int[] right = divideConquer(a, mid + 1, high);

        divideCount += 2;

        int min = Math.min(left[0], right[0]);
        int max = Math.max(left[1], right[1]);

        return new int[]{min, max};
    }

    // MAIN METHOD

    public static void main(String[] args) {

        System.out.println("===== BANK TRANSACTION REVIEW =====");

        // TASK 1

        System.out.println("\nTASK 1: SEARCH COMPARISONS");

        int[] ids = new int[100000];

        for (int i = 0; i < ids.length; i++)
            ids[i] = i + 1;

        System.out.println("Linear Best: "
                + linearSearch(ids, 1));

        System.out.println("Linear Average: "
                + (ids.length + 1) / 2.0);

        System.out.println("Linear Worst: "
                + linearSearch(ids, 100000));

        int best = ids.length;
        int worst = 0;
        long total = 0;

        for (int id : ids) {

            int count = binarySearch(ids, id);

            best = Math.min(best, count);
            worst = Math.max(worst, count);

            total += count;
        }

        System.out.println("Binary Best: " + best);

        System.out.println("Binary Average: "
                + (double) total / ids.length);

        System.out.println("Binary Worst: " + worst);

        // TASK 2

        System.out.println("\nTASK 2: SORTING");

        Transaction[] transactions = {
            new Transaction(101, "A01", 500, "Amazon",
                    "2026-12-21T10:30:00"),

            new Transaction(102, "A02", 1000, "Flipkart",
                    "2026-12-21T09:00:00"),

            new Transaction(103, "A01", 2000, "Amazon",
                    "2026-12-21T10:30:00"),

            new Transaction(104, "A03", 1500, "Myntra",
                    "2026-12-21T08:00:00")
        };

        Transaction[] a = transactions.clone();
        Transaction[] b = transactions.clone();

        insertionSort(a);

        System.out.println("\nInsertion Sort:");
        display(a);

        mergeSort(b, 0, b.length - 1);

        System.out.println("\nMerge Sort:");
        display(b);

        // TASK 3

        System.out.println("\nTASK 3: DUPLICATE DETECTION");

        Transaction[] payments = {
            new Transaction(201, "A01", 500, "Amazon",
                    "2026-12-21T10:05:50"),

            new Transaction(202, "A01", 500, "Amazon",
                    "2026-12-21T10:06:15"),

            new Transaction(203, "A01", 500, "Flipkart",
                    "2026-12-21T10:06:20"),

            new Transaction(204, "A02", 500, "Amazon",
                    "2026-12-21T10:06:25")
        };

        findDuplicates(payments);

        // TASK 4

        System.out.println("\nTASK 4: STACK AND QUEUE");

        MyStack s = new MyStack();

        s.push("Correct Service Charge");
        s.push("Correct Transaction Fee");
        s.push("Correct Cashback");

        System.out.println("Reverse Latest Adjustment: "
                + s.pop());

        MyQueue q = new MyQueue();

        q.add(101);
        q.add(102);
        q.add(103);

        System.out.println("Next Transaction for Review: "
                + q.remove());

        // Built-in Stack

        Stack<String> stack = new Stack<>();

        stack.push("Correct Service Charge");
        stack.push("Correct Transaction Fee");
        stack.push("Correct Cashback");

        System.out.println("Built-in Stack: "
                + stack.pop());

        // Built-in Queue

        Queue<Integer> queue = new LinkedList<>();

        queue.add(101);
        queue.add(102);
        queue.add(103);

        System.out.println("Built-in Queue: "
                + queue.remove());

        // TASK 5

        System.out.println("\nTASK 5: MINIMUM AND MAXIMUM");

        int[] amounts = {450, 1200, 300, 2500, 800, 150};

        int[] result1 = bruteForce(amounts);

        System.out.println("\nBrute Force:");
        System.out.println("Minimum: " + result1[0]);
        System.out.println("Maximum: " + result1[1]);
        System.out.println("Comparisons: " + bruteCount);

        int[] result2 = divideConquer(
                amounts, 0, amounts.length - 1);

        System.out.println("\nDivide and Conquer:");
        System.out.println("Minimum: " + result2[0]);
        System.out.println("Maximum: " + result2[1]);
        System.out.println("Comparisons: " + divideCount);

        System.out.println("\n===== ALL TASKS COMPLETED =====");
    }
}