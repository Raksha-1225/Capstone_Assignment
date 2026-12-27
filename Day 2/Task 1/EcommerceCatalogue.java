 import java.util.*;

public class EcommerceCatalogue {

    // TASK 1: BINARY SEARCH TREE

    static class Node {
        String category;
        Node left, right;

        Node(String category) {
            this.category = category;
        }
    }

    static Node insert(Node root, String category) {

        if (root == null)
            return new Node(category);

        if (category.compareTo(root.category) < 0)
            root.left = insert(root.left, category);

        else if (category.compareTo(root.category) > 0)
            root.right = insert(root.right, category);

        return root;
    }

    static boolean search(Node root, String category) {

        if (root == null)
            return false;

        if (category.equals(root.category))
            return true;

        if (category.compareTo(root.category) < 0)
            return search(root.left, category);

        return search(root.right, category);
    }

    static void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.category + " ");
            inorder(root.right);
        }
    }

    static void preorder(Node root) {

        if (root != null) {
            System.out.print(root.category + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    static void postorder(Node root) {

        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.category + " ");
        }
    }

    // TASK 2: HASH TABLE WITH CHAINING

    static class Entry {
        int sku;
        String product;
        Entry next;

        Entry(int sku, String product) {
            this.sku = sku;
            this.product = product;
        }
    }

    static class MyHashTable {

        Entry[] table;

        MyHashTable(int size) {
            table = new Entry[size];
        }

        int hash(int sku) {
            return sku % table.length;
        }

        void insert(int sku, String product) {

            int index = hash(sku);

            Entry current = table[index];

            while (current != null) {

                if (current.sku == sku) {
                    current.product = product;
                    return;
                }

                current = current.next;
            }

            Entry newEntry = new Entry(sku, product);

            newEntry.next = table[index];

            table[index] = newEntry;
        }

        String search(int sku) {

            int index = hash(sku);

            Entry current = table[index];

            while (current != null) {

                if (current.sku == sku)
                    return current.product;

                current = current.next;
            }

            return null;
        }

        void display() {

            for (int i = 0; i < table.length; i++) {

                System.out.print(i + ": ");

                Entry current = table[i];

                while (current != null) {

                    System.out.print(current.sku + "-"
                            + current.product + " -> ");

                    current = current.next;
                }

                System.out.println("null");
            }
        }
    }

    // TASK 3: GRAPH

    static void addEdge(
            Map<String, List<String>> graph,
            String from, String to) {

        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(to);
    }

    // BFS TOPOLOGICAL SORT

    static void topologicalBFS(
            Map<String, List<String>> graph) {

        Map<String, Integer> degree = new HashMap<>();

        for (String node : graph.keySet())
            degree.put(node, 0);

        for (String node : graph.keySet()) {

            for (String next : graph.get(node)) {

                degree.put(next, degree.get(next) + 1);
            }
        }

        Queue<String> queue = new LinkedList<>();

        for (String node : graph.keySet()) {

            if (degree.get(node) == 0)
                queue.add(node);
        }

        List<String> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            String current = queue.remove();

            result.add(current);

            for (String next : graph.get(current)) {

                degree.put(next, degree.get(next) - 1);

                if (degree.get(next) == 0)
                    queue.add(next);
            }
        }

        if (result.size() != graph.size())
            System.out.println("Circular Dependency Detected");

        else
            System.out.println("BFS Deployment Order: "
                    + result);
    }

    // DFS TOPOLOGICAL SORT AND CYCLE DETECTION

    static boolean dfs(
            String node,
            Map<String, List<String>> graph,
            Set<String> visited,
            Set<String> visiting,
            Stack<String> stack) {

        if (visiting.contains(node))
            return true;

        if (visited.contains(node))
            return false;

        visiting.add(node);

        for (String next : graph.get(node)) {

            if (dfs(next, graph, visited, visiting, stack))
                return true;
        }

        visiting.remove(node);
        visited.add(node);
        stack.push(node);

        return false;
    }

    static void topologicalDFS(
            Map<String, List<String>> graph) {

        Set<String> visited = new HashSet<>();
        Set<String> visiting = new HashSet<>();

        Stack<String> stack = new Stack<>();

        for (String node : graph.keySet()) {

            if (dfs(node, graph, visited, visiting, stack)) {

                System.out.println(
                        "Circular Dependency Detected");

                return;
            }
        }

        System.out.print("DFS Deployment Order: ");

        while (!stack.isEmpty())
            System.out.print(stack.pop() + " ");

        System.out.println();
    }

    // TASK 4: SLIDING WINDOW

    static void busiestWindow(int[] requests, int k) {

        if (requests.length < k || k <= 0) {
            System.out.println("Invalid Window");
            return;
        }

        int sum = 0;

        for (int i = 0; i < k; i++)
            sum += requests[i];

        int max = sum;
        int start = 0;

        for (int i = k; i < requests.length; i++) {

            sum = sum - requests[i - k] + requests[i];

            if (sum > max) {

                max = sum;
                start = i - k + 1;
            }
        }

        int end = start + k;

        System.out.println("Maximum Requests: " + max);

        System.out.printf("Busiest Window: %02d:%02d to %02d:%02d%n",
                start / 60, start % 60,
                end / 60, end % 60);
    }

    // TASK 5: TWO POINTERS

    static void findPairs(int[] a, int target) {

        int left = 0;
        int right = a.length - 1;

        while (left < right) {

            int sum = a[left] + a[right];

            if (sum == target) {

                System.out.println(a[left] + " + "
                        + a[right] + " = " + target);

                int first = a[left];
                int second = a[right];

                // Skip duplicate values

                while (left < right && a[left] == first)
                    left++;

                while (left < right && a[right] == second)
                    right--;

            } else if (sum < target) {

                left++;

            } else {

                right--;
            }
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        System.out.println("===== E-COMMERCE CATALOGUE =====");

        // TASK 1

        System.out.println("\nTASK 1: BINARY SEARCH TREE");

        String[] categories = {
            "Home", "Clothing", "Sports", "Beauty",
            "Electronics", "Mobiles", "Toys",
            "Accessories", "Books", "Computers",
            "Furniture", "Kitchen", "Shoes",
            "Stationery", "Watches"
        };

        Node root = null;

        for (String category : categories)
            root = insert(root, category);

        System.out.println("Search Shoes: "
                + search(root, "Shoes"));

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println();

        // TASK 2

        System.out.println("\nTASK 2: HASH TABLE");

        MyHashTable table = new MyHashTable(5);

        table.insert(101, "Laptop");
        table.insert(102, "Mobile");
        table.insert(103, "Headphones");
        table.insert(106, "Keyboard");
        table.insert(108, "Mouse");

        table.display();

        System.out.println("Search SKU 106: "
                + table.search(106));

        System.out.println("Collision: 101 and 106 "
                + "are stored at index 1");

        // Benchmark with 100,000 SKUs

        MyHashTable largeTable =
                new MyHashTable(100003);

        HashMap<Integer, String> map =
                new HashMap<>();

        for (int i = 1; i <= 100000; i++) {

            String product = "Product " + i;

            largeTable.insert(i, product);
            map.put(i, product);
        }

        int found1 = 0;
        int found2 = 0;

        long start = System.nanoTime();

        for (int i = 1; i <= 100000; i++) {

            if (largeTable.search(i) != null)
                found1++;
        }

        long end = System.nanoTime();

        System.out.println("Custom Hash Table Time: "
                + (end - start) + " ns");

        start = System.nanoTime();

        for (int i = 1; i <= 100000; i++) {

            if (map.get(i) != null)
                found2++;
        }

        end = System.nanoTime();

        System.out.println("HashMap Time: "
                + (end - start) + " ns");

        System.out.println("Records Found: "
                + found1 + ", " + found2);

        // TASK 3

        System.out.println("\nTASK 3: DEPLOYMENT GRAPH");

        Map<String, List<String>> graph =
                new LinkedHashMap<>();

        // Direction: prerequisite -> dependent service

        addEdge(graph, "Inventory", "Pricing");
        addEdge(graph, "Inventory", "Auth");
        addEdge(graph, "Pricing", "Cart");
        addEdge(graph, "Auth", "Payment");
        addEdge(graph, "Cart", "Order");
        addEdge(graph, "Payment", "Order");

        System.out.println("Adjacency List: " + graph);

        topologicalBFS(graph);
        topologicalDFS(graph);

        // Introduce a circular dependency

        addEdge(graph, "Cart", "Inventory");

        System.out.println("\nAfter Adding Circular Dependency:");

        topologicalBFS(graph);
        topologicalDFS(graph);

        // TASK 4

        System.out.println("\nTASK 4: SLIDING WINDOW");

        int[] hourlyRates = {
            100, 200, 300, 500, 400, 100,
            200, 300, 50, 50, 50, 50,
            50, 50, 50, 50, 50, 50,
            50, 50, 50, 50, 50, 50
        };

        // Generate minute-level requests for 24 hours

        int[] requests = new int[1440];

        for (int i = 0; i < requests.length; i++)
            requests[i] = hourlyRates[i / 60];

        busiestWindow(requests, 180);

        // TASK 5

        System.out.println("\nTASK 5: TWO POINTERS");

        int[] values = {
            100, 200, 300, 400,
            600, 700, 800, 900
        };

        int target = 1000;

        System.out.println("Gift Card Value: " + target);

        findPairs(values, target);

        System.out.println("\n===== ALL TASKS COMPLETED =====");
    }
}