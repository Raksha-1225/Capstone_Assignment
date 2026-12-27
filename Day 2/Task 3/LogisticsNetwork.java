import java.util.*;

public class LogisticsNetwork {

    // TASK 1: BINARY SEARCH TREE

    static class Node {

        int code;
        Node left, right;

        Node(int code) {
            this.code = code;
        }
    }

    static Node insert(Node root, int code) {

        if (root == null)
            return new Node(code);

        if (code < root.code)
            root.left = insert(root.left, code);

        else if (code > root.code)
            root.right = insert(root.right, code);

        return root;
    }

    static boolean search(Node root, int code) {

        if (root == null)
            return false;

        if (root.code == code)
            return true;

        if (code < root.code)
            return search(root.left, code);

        return search(root.right, code);
    }

    static int height(Node root) {

        if (root == null)
            return -1;

        int leftHeight = height(root.left);

        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    static void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            System.out.print(root.code + " ");

            inorder(root.right);
        }
    }

    // TASK 2: PARCEL LOOKUP AND DUPLICATE SCANS

    static class Scan {

        String tracking;
        String hub;

        Scan(String tracking, String hub) {

            this.tracking = tracking;
            this.hub = hub;
        }
    }

    static void findDuplicates(Scan[] scans) {

        HashSet<String> set = new HashSet<>();

        for (Scan s : scans) {

            String key = s.tracking + "-" + s.hub;

            if (set.contains(key)) {

                System.out.println("Duplicate Scan: "
                        + s.tracking + " at " + s.hub);

            } else {

                set.add(key);

                System.out.println("Valid Scan: "
                        + s.tracking + " at " + s.hub);
            }
        }
    }

    // TASK 3: LOGISTICS GRAPH

    static void addEdge(
            Map<String, List<String>> graph,
            String from, String to) {

        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        // Bidirectional routes

        graph.get(from).add(to);

        graph.get(to).add(from);
    }

    // BFS SHORTEST PATH

    static void shortestPath(
            Map<String, List<String>> graph,
            String start, String end) {

        if (!graph.containsKey(start)
                || !graph.containsKey(end)) {

            System.out.println("Hub Not Found");
            return;
        }

        Queue<String> queue = new LinkedList<>();

        HashSet<String> visited = new HashSet<>();

        HashMap<String, String> parent = new HashMap<>();

        queue.add(start);

        visited.add(start);

        while (!queue.isEmpty()) {

            String current = queue.remove();

            if (current.equals(end))
                break;

            for (String next : graph.get(current)) {

                if (!visited.contains(next)) {

                    visited.add(next);

                    parent.put(next, current);

                    queue.add(next);
                }
            }
        }

        if (!visited.contains(end)) {

            System.out.println("No Route Found");
            return;
        }

        LinkedList<String> path = new LinkedList<>();

        String current = end;

        while (current != null) {

            path.addFirst(current);

            current = parent.get(current);
        }

        System.out.println("Shortest Route: " + path);

        System.out.println("Number of Hops: "
                + (path.size() - 1));
    }

    // DFS REACHABLE HUBS

    static void dfs(
            Map<String, List<String>> graph,
            String current,
            Set<String> visited) {

        if (!graph.containsKey(current)
                || visited.contains(current))
            return;

        visited.add(current);

        System.out.print(current + " ");

        for (String next : graph.get(current)) {

            if (!visited.contains(next))
                dfs(graph, next, visited);
        }
    }

    // TASK 4: SLIDING WINDOW

    static void highestAverage(int[] parcels, int k) {

        if (parcels.length < k || k <= 0) {

            System.out.println("Invalid Window");
            return;
        }

        int sum = 0;

        for (int i = 0; i < k; i++)
            sum += parcels[i];

        int max = sum;
        int start = 0;

        for (int i = k; i < parcels.length; i++) {

            sum = sum - parcels[i - k] + parcels[i];

            if (sum > max) {

                max = sum;

                start = i - k + 1;
            }
        }

        double average = (double) max / k;

        System.out.println("Maximum Sum: " + max);

        System.out.println("Highest Average: " + average);

        // Sample data starts at 9 AM

        System.out.println("Best Window: "
                + (9 + start) + ":00 to "
                + (9 + start + k) + ":00");
    }

    // TASK 5: TWO-POINTER PALINDROME

    static boolean isPalindrome(String route) {

        route = route.trim().toUpperCase(Locale.ROOT);

        // Split route into individual hub codes

        String[] hubs = route.split("[\\s,;>\\-]+");

        int left = 0;

        int right = hubs.length - 1;

        while (left < right) {

            if (!hubs[left].equals(hubs[right]))
                return false;

            left++;
            right--;
        }

        return true;
    }

    // MAIN METHOD

    public static void main(String[] args) {

        System.out.println("===== LOGISTICS NETWORK =====");

        // TASK 1

        System.out.println("\nTASK 1: BINARY SEARCH TREE");

        int[] codes = {
            105, 103, 108, 101, 104, 107, 110
        };

        Node root = null;

        for (int code : codes)
            root = insert(root, code);

        System.out.println("Search Hub 107: "
                + search(root, 107));

        System.out.print("Inorder: ");

        inorder(root);

        System.out.println();

        System.out.println("Tree Height: " + height(root));

        // Insert sorted data to compare height

        int[] sorted = {
            101, 103, 104, 105, 107, 108, 110
        };

        Node sortedRoot = null;

        for (int code : sorted)
            sortedRoot = insert(sortedRoot, code);

        System.out.println("Sorted Input Tree Height: "
                + height(sortedRoot));

        // TASK 2

        System.out.println("\nTASK 2: PARCEL HASHMAP");

        HashMap<String, String> parcels = new HashMap<>();

        parcels.put("P101", "Chennai");
        parcels.put("P102", "Coimbatore");
        parcels.put("P103", "Madurai");
        parcels.put("P104", "Salem");

        System.out.println("Parcel P103 Destination: "
                + parcels.get("P103"));

        System.out.println("\nDuplicate Scan Detection:");

        Scan[] scans = {

            new Scan("P101", "Coimbatore"),

            new Scan("P102", "Chennai"),

            new Scan("P101", "Salem"),

            new Scan("P101", "Coimbatore"),

            new Scan("P103", "Madurai")
        };

        findDuplicates(scans);

        // TASK 3

        System.out.println("\nTASK 3: LOGISTICS GRAPH");

        Map<String, List<String>> graph =
                new LinkedHashMap<>();

        addEdge(graph, "A", "B");
        addEdge(graph, "A", "C");
        addEdge(graph, "A", "D");
        addEdge(graph, "B", "E");
        addEdge(graph, "B", "F");
        addEdge(graph, "C", "F");
        addEdge(graph, "C", "G");
        addEdge(graph, "D", "H");
        addEdge(graph, "F", "I");
        addEdge(graph, "G", "I");
        addEdge(graph, "H", "J");
        addEdge(graph, "I", "J");

        System.out.println("Adjacency List:");

        for (String hub : graph.keySet()) {

            System.out.println(hub + " -> "
                    + graph.get(hub));
        }

        shortestPath(graph, "A", "I");

        System.out.print("DFS Reachable Hubs: ");

        HashSet<String> visited = new HashSet<>();

        dfs(graph, "A", visited);

        System.out.println();

        System.out.println("Total Reachable Hubs: "
                + visited.size());

        // TASK 4

        System.out.println("\nTASK 4: SLIDING WINDOW");

        int[] hourlyParcels = {
            40, 80, 100, 120, 160, 60, 40, 100
        };

        highestAverage(hourlyParcels, 4);

        // TASK 5

        System.out.println("\nTASK 5: PALINDROME");

        String route1 = "CBE - ERO - SLM - ero - cbe";

        String route2 = "CBE - ERO - SLM - MDU";

        System.out.println("Route: " + route1);

        System.out.println("Palindrome: "
                + isPalindrome(route1));

        System.out.println("Route: " + route2);

        System.out.println("Palindrome: "
                + isPalindrome(route2));

        System.out.println("\n===== ALL TASKS COMPLETED =====");
    }
}