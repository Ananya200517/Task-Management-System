package datastructures;

import java.util.*;

public class Graph {
    private Map<String, List<String>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public void addTask(String taskId) {
        adjList.putIfAbsent(taskId, new ArrayList<>());
    }

    public void addDependency(String from, String to) {
        adjList.putIfAbsent(from, new ArrayList<>());
        adjList.get(from).add(to);
    }

    public boolean hasCycle() {
        Set<String> visited = new HashSet<>();
        Set<String> stack = new HashSet<>();

        for (String node : adjList.keySet()) {
            if (dfs(node, visited, stack)) return true;
        }
        return false;
    }

    private boolean dfs(String node, Set<String> visited, Set<String> stack) {
        if (stack.contains(node)) return true;
        if (visited.contains(node)) return false;

        visited.add(node);
        stack.add(node);

        for (String neighbor : adjList.getOrDefault(node, new ArrayList<>())) {
            if (dfs(neighbor, visited, stack)) return true;
        }

        stack.remove(node);
        return false;
    }

    public void printDependencies() {
        for (Map.Entry<String, List<String>> entry : adjList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

