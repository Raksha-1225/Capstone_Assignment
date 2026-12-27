import java.util.*;

public class HospitalAppointmentDesk {

    // Patient class

    static class Patient {
        int id;
        String name;

        Patient(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    // Appointment class

    static class Appointment {
        String name;
        int urgency;
        String arrival;

        Appointment(String name, int urgency, String arrival) {
            this.name = name;
            this.urgency = urgency;
            this.arrival = arrival;
        }
    }

    // Booking class

    static class Booking {
        int patientId;
        String slot;

        Booking(int patientId, String slot) {
            this.patientId = patientId;
            this.slot = slot;
        }
    }

    // Doctor appointment time slot

    static class Slot {
        String name;
        int start;
        int end;

        Slot(String name, int start, int end) {
            this.name = name;
            this.start = start;
            this.end = end;
        }
    }

    // TASK 1: LINEAR SEARCH

    static int linearSearch(Patient[] a, int target) {
        for (int i = 0; i < a.length; i++) {

            if (a[i].id == target)
                return i;
        }

        return -1;
    }

    // BINARY SEARCH

    static int binarySearch(Patient[] a, int target) {

        int low = 0;
        int high = a.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (a[mid].id == target)
                return mid;
            else if (a[mid].id < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    // TASK 2: SORTING

    static int selectionSwaps = 0;
    static int quickSwaps = 0;

    // Compare urgency first and arrival time second

    static boolean comesBefore(Appointment a, Appointment b) {

        if (a.urgency != b.urgency)
            return a.urgency > b.urgency;

        return a.arrival.compareTo(b.arrival) < 0;
    }

    // SELECTION SORT

    static void selectionSort(Appointment[] a) {

        for (int i = 0; i < a.length - 1; i++) {

            int best = i;

            for (int j = i + 1; j < a.length; j++) {

                if (comesBefore(a[j], a[best]))
                    best = j;
            }

            if (best != i) {

                Appointment temp = a[i];
                a[i] = a[best];
                a[best] = temp;

                selectionSwaps++;
            }
        }
    }

    // QUICK SORT

    static void swap(Appointment[] a, int i, int j) {

        if (i != j) {

            Appointment temp = a[i];
            a[i] = a[j];
            a[j] = temp;

            quickSwaps++;
        }
    }

    static int partition(Appointment[] a, int low, int high) {

        Appointment pivot = a[high];

        int i = low;

        for (int j = low; j < high; j++) {

            if (comesBefore(a[j], pivot)) {

                swap(a, i, j);
                i++;
            }
        }

        swap(a, i, high);

        return i;
    }

    static void quickSort(Appointment[] a, int low, int high) {

        if (low < high) {

            int p = partition(a, low, high);

            quickSort(a, low, p - 1);
            quickSort(a, p + 1, high);
        }
    }

    static void display(Appointment[] a) {

        for (Appointment p : a) {

            System.out.println(p.name + " "
                    + p.urgency + " " + p.arrival);
        }
    }

    // TASK 3: DOUBLE BOOKING DETECTION

    static void findDuplicates(Booking[] bookings) {

        HashSet<String> set = new HashSet<>();

        for (Booking b : bookings) {

            String key = b.patientId + "-" + b.slot;

            if (set.contains(key)) {

                System.out.println("Double Booking: "
                        + b.patientId + " " + b.slot);

            } else {

                set.add(key);
            }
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

    // TASK 5: GREEDY APPOINTMENT SCHEDULING

    static int greedy(Slot[] slots) {

        int count = 0;
        int lastEnd = 9;

        System.out.print("Selected Appointments: ");

        for (Slot s : slots) {

            if (s.start >= lastEnd) {

                System.out.print(s.name + " ");

                count++;
                lastEnd = s.end;
            }
        }

        System.out.println();

        return count;
    }

    // DYNAMIC PROGRAMMING

    static int dp(Slot[] slots) {

        int n = slots.length;

        int[] arr = new int[n + 1];

        arr[0] = 0;

        for (int i = 1; i <= n; i++) {

            int j = i - 2;

            // Find previous compatible appointment

            while (j >= 0 &&
                    slots[j].end > slots[i - 1].start) {

                j--;
            }

            int include = 1 + arr[j + 1];

            int exclude = arr[i - 1];

            arr[i] = Math.max(include, exclude);
        }

        System.out.println("DP Table: "
                + Arrays.toString(arr));

        return arr[n];
    }

    // MAIN METHOD

    public static void main(String[] args) {

        System.out.println(
                "===== HOSPITAL APPOINTMENT DESK =====");

        // TASK 1

        System.out.println("\nTASK 1: PATIENT SEARCH");

        Patient[] patients = new Patient[20000];

        for (int i = 0; i < patients.length; i++) {

            patients[i] = new Patient(
                    i + 1, "Patient " + (i + 1));
        }

        int target = 104;

        int x = linearSearch(patients, target);
        int y = binarySearch(patients, target);

        System.out.println("Target Patient ID: " + target);

        if (x != -1)
            System.out.println("Linear Search: "
                    + patients[x].name);

        if (y != -1)
            System.out.println("Binary Search: "
                    + patients[y].name);

        int[] targets = new int[1000];

        for (int i = 0; i < targets.length; i++)
            targets[i] = 1 + i * 20;

        // Benchmark 1,000 look-ups

        int linearFound = 0;
        int binaryFound = 0;

        long start = System.nanoTime();

        for (int id : targets) {

            if (linearSearch(patients, id) != -1)
                linearFound++;
        }

        long end = System.nanoTime();

        System.out.println("Linear Search Time: "
                + (end - start) + " ns");

        start = System.nanoTime();

        for (int id : targets) {

            if (binarySearch(patients, id) != -1)
                binaryFound++;
        }

        end = System.nanoTime();

        System.out.println("Binary Search Time: "
                + (end - start) + " ns");

        System.out.println("Linear Patients Found: "
                + linearFound);

        System.out.println("Binary Patients Found: "
                + binaryFound);

        // TASK 2

        System.out.println("\nTASK 2: APPOINTMENT SORTING");

        Appointment[] appointments = {

            new Appointment("Arun", 2, "09:00"),
            new Appointment("Meera", 3, "09:15"),
            new Appointment("Kavin", 1, "08:30"),
            new Appointment("Diya", 3, "08:45"),
            new Appointment("Priya", 2, "08:50")
        };

        Appointment[] a = appointments.clone();
        Appointment[] b = appointments.clone();

        start = System.nanoTime();

        selectionSort(a);

        end = System.nanoTime();

        System.out.println("\nSelection Sort:");
        display(a);

        System.out.println("Swaps: " + selectionSwaps);

        System.out.println("Time: "
                + (end - start) + " ns");

        start = System.nanoTime();

        quickSort(b, 0, b.length - 1);

        end = System.nanoTime();

        System.out.println("\nQuick Sort:");
        display(b);

        System.out.println("Swaps: " + quickSwaps);

        System.out.println("Time: "
                + (end - start) + " ns");

        // TASK 3

        System.out.println("\nTASK 3: DOUBLE BOOKING");

        Booking[] bookings = {

            new Booking(101, "2026-12-21 09:00"),
            new Booking(102, "2026-12-21 09:00"),
            new Booking(101, "2026-12-21 09:00"),
            new Booking(101, "2026-12-21 10:00")
        };

        findDuplicates(bookings);

        // TASK 4

        System.out.println("\nTASK 4: STACK AND QUEUE");

        MyQueue q = new MyQueue();

        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println("Next Patient Token: "
                + q.remove());

        MyStack s = new MyStack();

        s.push("Arun");
        s.push("Meera");
        s.push("Diya");

        System.out.println("Recently Viewed Patient: "
                + s.pop());

        // Built-in Queue

        Queue<Integer> queue = new LinkedList<>();

        queue.add(1);
        queue.add(2);
        queue.add(3);

        System.out.println("Built-in Queue: "
                + queue.remove());

        // Built-in Stack

        Stack<String> stack = new Stack<>();

        stack.push("Arun");
        stack.push("Meera");
        stack.push("Diya");

        System.out.println("Built-in Stack: "
                + stack.pop());

        // TASK 5

        System.out.println(
                "\nTASK 5: MAXIMUM APPOINTMENTS");

        Slot[] slots = {

            new Slot("A", 9, 11),
            new Slot("B", 9, 10),
            new Slot("C", 10, 11),
            new Slot("D", 11, 12),
            new Slot("E", 12, 13)
        };

        // Sort appointments based on ending time

        Arrays.sort(slots, (p, r) ->
                Integer.compare(p.end, r.end));

        System.out.println("Greedy Maximum Appointments: "
                + greedy(slots));

        System.out.println("DP Maximum Appointments: "
                + dp(slots));

        System.out.println("\n===== ALL TASKS COMPLETED =====");
    }
}