import java.util.*;

public class InsuranceClaims {

    // TASK 1: BINARY SEARCH TREE

    static class Node {

        int id;
        Node left, right;

        Node(int id) {
            this.id = id;
        }
    }

    static Node insert(Node root, int id) {

        if (root == null)
            return new Node(id);

        if (id < root.id)
            root.left = insert(root.left, id);

        else if (id > root.id)
            root.right = insert(root.right, id);

        return root;
    }

    static boolean search(Node root, int id) {

        if (root == null)
            return false;

        if (root.id == id)
            return true;

        if (id < root.id)
            return search(root.left, id);

        return search(root.right, id);
    }

    static void inorder(Node root) {

        if (root != null) {

            inorder(root.left);
            System.out.print(root.id + " ");
            inorder(root.right);
        }
    }

    static void preorder(Node root) {

        if (root != null) {

            System.out.print(root.id + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    static void postorder(Node root) {

        if (root != null) {

            postorder(root.left);
            postorder(root.right);
            System.out.print(root.id + " ");
        }
    }

    // TASK 2: DUPLICATE CLAIM DETECTION

    static class Claim {

        int id;
        String policy;
        String date;

        Claim(int id, String policy, String date) {

            this.id = id;
            this.policy = policy;
            this.date = date;
        }
    }

    static String normalize(String value) {

        return value.replaceAll("\\s+", "")
                .toUpperCase(Locale.ROOT);
    }

    static void findDuplicates(Claim[] claims) {

        HashSet<String> set = new HashSet<>();

        if (claims.length == 0) {
            System.out.println("No Claims");
            return;
        }

        for (Claim c : claims) {

            String policy = normalize(c.policy);

            String date = normalize(c.date);

            String key = policy + "-" + date;

            if (set.contains(key)) {

                System.out.println(
                        "Duplicate Claim ID: " + c.id);

            } else {

                set.add(key);

                System.out.println(
                        "Valid Claim ID: " + c.id);
            }
        }
    }

    // TASK 3: DIRECTED GRAPH

    static void addEdge(
            Map<String, List<String>> graph,
            String from, String to) {

        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(to);
    }

    // BFS SHORTEST PATH

    static void shortestPath(
            Map<String, List<String>> graph,
            String start, String end) {

        if (!graph.containsKey(start)
                || !graph.containsKey(end)) {

            System.out.println("Stage Not Found");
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

            System.out.println("No Path Found");
            return;
        }

        // Reconstruct shortest path

        LinkedList<String> path = new LinkedList<>();

        String current = end;

        while (current != null) {

            path.addFirst(current);

            current = parent.get(current);
        }

        System.out.println("Shortest Path: " + path);

        System.out.println("Number of Transitions: "
                + (path.size() - 1));
    }

    // DFS CYCLE DETECTION

    static boolean dfs(
            String node,
            Map<String, List<String>> graph,
            Set<String> visited,
            Set<String> visiting) {

        if (visiting.contains(node))
            return true;

        if (visited.contains(node))
            return false;

        visiting.add(node);

        for (String next : graph.get(node)) {

            if (dfs(next, graph, visited, visiting))
                return true;
        }

        visiting.remove(node);

        visited.add(node);

        return false;
    }

    static boolean hasCycle(
            Map<String, List<String>> graph) {

        Set<String> visited = new HashSet<>();

        Set<String> visiting = new HashSet<>();

        for (String node : graph.keySet()) {

            if (dfs(node, graph, visited, visiting))
                return true;
        }

        return false;
    }

    // TASK 4: SLIDING WINDOW

    static void longestRun(int[] claims) {

        int left = 0;
        int max = 0;
        int bestStart = 0;

        for (int right = 0; right < claims.length; right++) {

            if (claims[right] <= 100) {

                left = right + 1;

            } else {

                int length = right - left + 1;

                if (length > max) {

                    max = length;

                    bestStart = left;
                }
            }
        }

        System.out.println(
                "Longest Consecutive Run: " + max);

        if (max > 0) {

            System.out.println("From Day "
                    + (bestStart + 1)
                    + " to Day " + (bestStart + max));
        }
    }

    // TASK 5: MERGE TWO SORTED ARRAYS

    static int[] merge(int[] a, int[] b) {

        int[] result = new int[a.length + b.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {

            if (a[i] <= b[j])
                result[k++] = a[i++];

            else
                result[k++] = b[j++];
        }

        while (i < a.length)
            result[k++] = a[i++];

        while (j < b.length)
            result[k++] = b[j++];

        return result;
    }

    // MAIN METHOD

    public static void main(String[] args) {

        System.out.println("===== INSURANCE CLAIMS =====");

        // TASK 1

        System.out.println("\nTASK 1: BINARY SEARCH TREE");

        int[] ids = {105, 103, 108, 101, 104, 107, 110};

        Node root = null;

        for (int id : ids)
            root = insert(root, id);

        System.out.println("Search Claim 104: "
                + search(root, 104));

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println();

        // BST edge cases

        System.out.println("Search Empty Tree: "
                + search(null, 104));

        System.out.println("Search Missing Claim 999: "
                + search(root, 999));

        root = insert(root, 104);

        System.out.print("After Duplicate Insertion: ");
        inorder(root);

        System.out.println();

        // TASK 2

        System.out.println("\nTASK 2: DUPLICATE CLAIMS");

        Claim[] claims = {

            new Claim(101, "POL123", "20-12-2026"),

            new Claim(102, "pol123", "20-12-2026"),

            new Claim(103, "POL 123", "20-12-2026"),

            new Claim(104, "POL456", "20-12-2026"),

            new Claim(105, "POL123", "21-12-2026")
        };

        findDuplicates(claims);

        System.out.println("\nEmpty Claim Test:");

        findDuplicates(new Claim[]{});

        // TASK 3

        System.out.println("\nTASK 3: APPROVAL GRAPH");

        Map<String, List<String>> graph =
                new LinkedHashMap<>();

        addEdge(graph, "Registration", "Assessment");

        addEdge(graph, "Assessment", "Surveyor");

        addEdge(graph, "Assessment", "Settlement");

        addEdge(graph, "Surveyor", "Settlement");

        System.out.println("Adjacency List: " + graph);

        shortestPath(graph, "Registration", "Settlement");

        System.out.println("Cycle Detected: "
                + hasCycle(graph));

        // Introduce a cycle

        addEdge(graph, "Surveyor", "Assessment");

        System.out.println("After Adding Loop: "
                + hasCycle(graph));

        // Empty graph test

        Map<String, List<String>> emptyGraph =
                new HashMap<>();

        shortestPath(emptyGraph, "Registration", "Settlement");

        System.out.println("Empty Graph Cycle: "
                + hasCycle(emptyGraph));

        // TASK 4

        System.out.println("\nTASK 4: SLIDING WINDOW");

        int[] dailyClaims = {
            80, 120, 150, 130, 90,
            110, 140, 160, 170, 95
        };

        longestRun(dailyClaims);

        System.out.println("\nEmpty Input Test:");

        longestRun(new int[]{});

        System.out.println("\nNo Claims Above 100:");

        longestRun(new int[]{80, 100, 90});

        // TASK 5

        System.out.println("\nTASK 5: MERGE SORTED LISTS");

        int[] office1 = {101, 104, 107, 110};

        int[] office2 = {102, 103, 108, 112};

        int[] result = merge(office1, office2);

        System.out.println("Merged Claims: "
                + Arrays.toString(result));

        // Empty input test

        System.out.println("Empty Input Test: "
                + Arrays.toString(
                        merge(new int[]{}, office2)));

        // Duplicate input test

        System.out.println("Duplicate Input Test: "
                + Arrays.toString(
                        merge(new int[]{101, 104},
                              new int[]{101, 103})));

        System.out.println("\n===== ALL TASKS COMPLETED =====");
    }
}