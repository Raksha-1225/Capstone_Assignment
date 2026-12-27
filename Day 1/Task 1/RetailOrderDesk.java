import java.util.*;

public class RetailOrderDesk {

    // Order class
    static class Order {
        int id;
        String customer;
        int amount;
        String time;

        Order(int id, String customer, int amount, String time) {
            this.id = id;
            this.customer = customer;
            this.amount = amount;
            this.time = time;
        }
    }

    static void display(Order[] orders) {
        for (Order o : orders) {
            System.out.println(o.id + " " + o.customer
                    + " " + o.amount + " " + o.time);
        }
    }

    // TASK 1: LINEAR SEARCH

    static int linearSearch(Order[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i].id == target)
                return i;
        }
        return -1;
    }

    // BINARY SEARCH

    static int binarySearch(Order[] a, int target) {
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

    // TASK 2: INSERTION SORT

    static void insertionSort(Order[] a) {
        for (int i = 1; i < a.length; i++) {
            Order key = a[i];
            int j = i - 1;

            while (j >= 0 && a[j].amount < key.amount) {
                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] = key;
        }
    }

    // MERGE SORT

    static void mergeSort(Order[] a, int low, int high) {
        if (low >= high)
            return;

        int mid = (low + high) / 2;

        mergeSort(a, low, mid);
        mergeSort(a, mid + 1, high);

        Order[] temp = new Order[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {
            if (a[i].amount >= a[j].amount)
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

    // TASK 3: DUPLICATE DETECTION

    static void findDuplicates(Order[] orders) {
        HashSet<String> set = new HashSet<>();

        for (Order o : orders) {
            String minute = o.time.substring(0, 5);

            String key = o.customer + "-"
                    + o.amount + "-" + minute;

            if (set.contains(key))
                System.out.println("Duplicate Order: " + o.id);
            else
                set.add(key);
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
                return "Stack is empty";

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

    // TASK 5: GREEDY APPROACH

    static int greedy(int[] coins, int amount) {
        int count = 0;

        for (int i = coins.length - 1; i >= 0; i--) {
            count += amount / coins[i];
            amount = amount % coins[i];
        }

        return amount == 0 ? count : -1;
    }

    // DYNAMIC PROGRAMMING

    static int dp(int[] coins, int amount) {
        int[] arr = new int[amount + 1];

        Arrays.fill(arr, amount + 1);
        arr[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    arr[i] = Math.min(arr[i],
                            1 + arr[i - coin]);
                }
            }
        }

        return arr[amount] > amount ? -1 : arr[amount];
    }

    // MAIN METHOD

    public static void main(String[] args) {

        Order[] orders = {
            new Order(101, "C01", 500, "10:30:10"),
            new Order(102, "C02", 1200, "10:31:00"),
            new Order(103, "C03", 800, "10:32:00"),
            new Order(104, "C04", 1500, "10:33:00"),
            new Order(105, "C05", 300, "10:34:00"),
            new Order(106, "C01", 500, "10:30:40")
        };

        System.out.println("===== RETAIL ORDER DESK =====");

        // TASK 1

        System.out.println("\nTASK 1: SEARCHING");

        int target = 104;

        int x = linearSearch(orders, target);
        int y = binarySearch(orders, target);

        System.out.println("Search Order ID: " + target);
        System.out.println("Linear Search Index: " + x);
        System.out.println("Binary Search Index: " + y);

        // Generate 50,000 sample records

        Order[] large = new Order[50000];

        for (int i = 0; i < large.length; i++) {
            large[i] = new Order(i + 1, "C01", 500, "10:30");
        }

        long start = System.nanoTime();
        x = linearSearch(large, 50000);
        long end = System.nanoTime();

        System.out.println("Linear Search Time: "
                + (end - start) + " ns");

        start = System.nanoTime();
        y = binarySearch(large, 50000);
        end = System.nanoTime();

        System.out.println("Binary Search Time: "
                + (end - start) + " ns");

        // TASK 2

        System.out.println("\nTASK 2: SORTING");

        Order[] a = orders.clone();
        Order[] b = orders.clone();
        Order[] c = orders.clone();

        insertionSort(a);
        System.out.println("\nInsertion Sort:");
        display(a);

        mergeSort(b, 0, b.length - 1);
        System.out.println("\nMerge Sort:");
        display(b);

        Arrays.sort(c, (p, q) ->
                Integer.compare(q.amount, p.amount));

        System.out.println("\nBuilt-in Sort:");
        display(c);

        // Generate 10,000 sample records

        Order[] sortData = new Order[10000];
        Random random = new Random(1);

        for (int i = 0; i < sortData.length; i++) {
            sortData[i] = new Order(i + 1, "C01",
                    random.nextInt(10000), "10:30");
        }

        a = sortData.clone();
        b = sortData.clone();
        c = sortData.clone();

        start = System.nanoTime();
        insertionSort(a);
        end = System.nanoTime();

        System.out.println("Insertion Sort Time: "
                + (end - start) + " ns");

        start = System.nanoTime();
        mergeSort(b, 0, b.length - 1);
        end = System.nanoTime();

        System.out.println("Merge Sort Time: "
                + (end - start) + " ns");

        start = System.nanoTime();

        Arrays.sort(c, (p, q) ->
                Integer.compare(q.amount, p.amount));

        end = System.nanoTime();

        System.out.println("Built-in Sort Time: "
                + (end - start) + " ns");

        // TASK 3

        System.out.println("\nTASK 3: DUPLICATE DETECTION");

        findDuplicates(orders);

        // TASK 4

        System.out.println("\nTASK 4: STACK AND QUEUE");

        MyStack s = new MyStack();

        s.push("Coimbatore");
        s.push("Chennai");
        s.push("Madurai");

        String currentAddress = "Salem";

        System.out.println("Current Address: " + currentAddress);

        currentAddress = s.pop();

        System.out.println("Manual Stack Restored Address: "
                + currentAddress);

        Stack<String> stack = new Stack<>();

        stack.push("Coimbatore");
        stack.push("Chennai");
        stack.push("Madurai");

        System.out.println("Built-in Stack Restored Address: "
                + stack.pop());

        MyQueue q = new MyQueue();

        q.add(101);
        q.add(102);
        q.add(103);

        System.out.println("Manual Queue Dispatch: " + q.remove());

        Queue<Integer> queue = new LinkedList<>();

        queue.add(101);
        queue.add(102);
        queue.add(103);

        System.out.println("Built-in Queue Dispatch: "
                + queue.remove());

        // TASK 5

        System.out.println("\nTASK 5: GREEDY AND DP");

        int[] notes = {1, 2, 5, 10, 20, 50, 100, 200, 500};

        System.out.println("Refund Amount: 786");
        System.out.println("Greedy Notes/Coins: "
                + greedy(notes, 786));

        int[] coins = {1, 3, 4};

        System.out.println("\nGreedy Failure Example");
        System.out.println("Denominations: 1, 3, 4");
        System.out.println("Refund Amount: 6");

        System.out.println("Greedy Result: "
                + greedy(coins, 6));

        System.out.println("DP Result: "
                + dp(coins, 6));

        System.out.println("\n===== ALL TASKS COMPLETED =====");
    }
}