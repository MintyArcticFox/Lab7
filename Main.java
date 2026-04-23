class Main {
    public static void main(String[] args) {
        // 1. Define the vertices (buildings) based on the campus map
        String[] vertices = {
            "Business & Technology",    // Starting point (index 0)
            "Technology Learning Center",
            "Theatre",
            "Liberal Arts",
            "Student Services",
            "Health Technologies Center",
            "Health Careers & Sciences",
            "Recreation Center",
            "Advanced Automotive Technology Center"
            // Add more buildings if your UnweightedGraph or map requires them
            // e.g. "Fire Center", "Lot A", etc., but these are the main connected ones
        };

        // 2. Define Edges (connections between buildings based on the campus map)
        // Using the visual map: paths/walkways between buildings
        // Format: from, to (undirected graph assumed)
        String[][] edges = {
            // Central connections around Business & Technology and Technology Learning Center
            {"Business & Technology", "Technology Learning Center"},
            {"Business & Technology", "Theatre"},
            {"Business & Technology", "Student Services"},

            {"Technology Learning Center", "Theatre"},
            {"Technology Learning Center", "Student Services"},
            {"Technology Learning Center", "Recreation Center"},

            {"Theatre", "Liberal Arts"},
            {"Theatre", "Business & Technology"},

            {"Student Services", "Health Technologies Center"},
            {"Student Services", "Health Careers & Sciences"},

            {"Health Technologies Center", "Health Careers & Sciences"},
            {"Health Technologies Center", "Recreation Center"},

            {"Recreation Center", "Advanced Automotive Technology Center"},

            // You can add more edges if the graph class or map shows additional paths
            // e.g. {"Liberal Arts", "Student Services"}, etc.
        };

        // 3. Create the graph (name "graph") using the vertices and edges
        // Assuming UnweightedGraph has a constructor that takes vertices and edges
        // or separate addVertex/addEdge methods. Adjust if your UnweightedGraph API differs.
        UnweightedGraph graph = new UnweightedGraph(vertices, edges);  // Common constructor pattern
        // Alternative if constructor is different:
        // UnweightedGraph graph = new UnweightedGraph();
        // for (String v : vertices) graph.addVertex(v);
        // for (String[] e : edges) graph.addEdge(e[0], e[1]);

        // 4. Perform a depth-first search (name "dfs") starting from the "Business & Technology" building
        graph.dfs("Business & Technology");   // Assumes dfs(String startVertex) exists

        // 5. Retrieve and print the search order of the DFS traversal
        // Assuming the class has a method like getDFSOrder() or similar.
        // If not implemented yet, you may need to add it to UnweightedGraph.
        System.out.println("DFS Search Order:");
        // Example (adjust method name to match your UnweightedGraph):
        // List<String> order = graph.getSearchOrder();  // or whatever the method is called
        // for (String v : order) System.out.print(v + " -> ");
        // System.out.println();

        // 6. Print the parent-child relationships for each vertex during the DFS traversal
        System.out.println("\nParent-Child Relationships (DFS Tree):");
        // Assuming a method like printParentChild() or access to parent array
        // graph.printParentChild();  // or similar

        // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
        // Example: printPath from start to some target, or all paths. Adjust parameters as needed.
        // graph.printPath("Business & Technology", "Advanced Automotive Technology Center");

        // 8. Call printTree() to print the entire DFS tree (assuming this method exists)
        System.out.println("\nFull DFS Tree:");
        graph.printTree();   // As per comment
    }
}