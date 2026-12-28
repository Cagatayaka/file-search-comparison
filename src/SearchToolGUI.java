package filesearchtool;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class SearchToolGUI extends JFrame {

    private JTextField searchField;
    private JTextArea resultArea;

    // List for unsorted data (used in Linear Search)
    private List<String> data;

    // List for sorted data (used in Binary & Ternary Search)
    private List<String> sortedData;

    /**
     * Helper class to store search results
     * index → position of found element
     * steps → number of steps taken by algorithm
     */
    class SearchResult {
        int index;
        int steps;

        public SearchResult(int index, int steps) {
            this.index = index;
            this.steps = steps;
        }
    }

    public SearchToolGUI() {

        // ================= GUI SETUP =================
        setTitle("File Search Tool");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        JLabel searchLabel = new JLabel("Enter search key:");
        searchField = new JTextField();

        topPanel.add(searchLabel, BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton loadButton = new JButton("Load Files");
        JButton linearButton = new JButton("Linear Search");
        JButton binaryButton = new JButton("Binary Search");
        JButton ternaryButton = new JButton("Ternary Search");
        JButton clearButton = new JButton("Clear Fields");

        buttonPanel.add(loadButton);
        buttonPanel.add(linearButton);
        buttonPanel.add(binaryButton);
        buttonPanel.add(ternaryButton);
        buttonPanel.add(clearButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ================= FILE LOADING =================
        // İlk açılışta proje klasöründeki dosyaları otomatik bulmaya çalışır
        try {
            data = readFile("data.txt");
            sortedData = readFile("sorted_data.txt");
            resultArea.setText("Default files (data.txt & sorted_data.txt) loaded successfully.\n");
        } catch (IOException e) {
            resultArea.setText("Default files not found in project directory.\nPlease use 'Load Files' button to select them manually.\n");
        }

        // ================= BUTTON ACTIONS =================
        linearButton.addActionListener(e -> doLinearSearch());
        binaryButton.addActionListener(e -> doBinarySearch());
        ternaryButton.addActionListener(e -> doTernarySearch());
        
        clearButton.addActionListener(e -> {
            searchField.setText("");
            resultArea.setText("");
        });

        loadButton.addActionListener(e -> loadFilesWithChooser());
    }

    /**
     * JFileChooser kullanarak kullanıcıya manuel dosya seçtirir.
     */
    private void loadFilesWithChooser() {
        JFileChooser fileChooser = new JFileChooser(".");

        // 1. Unsorted File Seçimi
        fileChooser.setDialogTitle("Select Unsorted File (data.txt)");
        int result1 = fileChooser.showOpenDialog(this);
        if (result1 == JFileChooser.APPROVE_OPTION) {
            try {
                File unsortedFile = fileChooser.getSelectedFile();
                data = readFile(unsortedFile.getAbsolutePath());
                resultArea.append("Unsorted data loaded: " + unsortedFile.getName() + "\n");
            } catch (IOException ex) {
                resultArea.append("Error loading unsorted file.\n");
            }
        }

        // 2. Sorted File Seçimi
        fileChooser.setDialogTitle("Select Sorted File (sorted_data.txt)");
        int result2 = fileChooser.showOpenDialog(this);
        if (result2 == JFileChooser.APPROVE_OPTION) {
            try {
                File sortedFile = fileChooser.getSelectedFile();
                sortedData = readFile(sortedFile.getAbsolutePath());
                resultArea.append("Sorted data loaded: " + sortedFile.getName() + "\n");
            } catch (IOException ex) {
                resultArea.append("Error loading sorted file.\n");
            }
        }
    }

    /**
     * Reads file line-by-line into a list
     */
    private List<String> readFile(String filename) throws IOException {
        List<String> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            list.add(line.trim());
        }

        br.close();
        return list;
    }

    // ================= SEARCH ALGORITHMS =================

    /**
     * Linear Search → checks each element one by one
     * Time Complexity: O(n)
     */
    private SearchResult linearSearch(List<String> list, String key) {
        int steps = 0;
        if (list == null) return new SearchResult(-1, steps);

        for (int i = 0; i < list.size(); i++) {
            steps++;
            if (list.get(i).equalsIgnoreCase(key)) {
                return new SearchResult(i, steps); // Bulundu
            }
        }
        return new SearchResult(-1, steps); // Bulunamadı
    }

    /**
     * Binary Search → works ONLY on sorted data
     * Time Complexity: O(log n)
     */
    private SearchResult binarySearch(List<String> list, String key) {
        int left = 0;
        int right = list.size() - 1;
        int steps = 0;

        while (left <= right) {
            int mid = (left + right) / 2;
            steps++;

            int cmp = list.get(mid).compareToIgnoreCase(key);

            if (cmp == 0) {
                return new SearchResult(mid, steps); // Bulundu
            } else if (cmp < 0) {
                left = mid + 1; // Sağ yarıda ara
            } else {
                right = mid - 1; // Sol yarıda ara
            }
        }

        return new SearchResult(-1, steps); // Bulunamadı
    }

    /**
     * Ternary Search → splits into 3 parts
     * Time Complexity: O(log3 N)
     */
    private SearchResult ternarySearch(List<String> list, String key) {
        int left = 0;
        int right = list.size() - 1;
        int steps = 0;

        while (left <= right) {
            int mid1 = left + (right - left) / 3;
            int mid2 = right - (right - left) / 3;

            steps++;
            if (list.get(mid1).equalsIgnoreCase(key)) {
                return new SearchResult(mid1, steps);
            }

            steps++;
            if (list.get(mid2).equalsIgnoreCase(key)) {
                return new SearchResult(mid2, steps);
            }

            if (key.compareToIgnoreCase(list.get(mid1)) < 0) {
                right = mid1 - 1; // Sol 1/3
            } else if (key.compareToIgnoreCase(list.get(mid2)) > 0) {
                left = mid2 + 1; // Sağ 1/3
            } else {
                left = mid1 + 1; // Orta 1/3
                right = mid2 - 1;
            }
        }

        return new SearchResult(-1, steps);
    }

    // ================= BUTTON METHODS =================

    private void doLinearSearch() {
        String key = searchField.getText().trim();

        if (key.isEmpty()) {
            resultArea.setText("Please enter a search key.");
            return;
        }

        if (data == null || data.isEmpty()) {
            resultArea.setText("Data is not loaded. Please Load Files first.");
            return;
        }

        SearchResult result = linearSearch(data, key);
        printResult("Linear Search", key, result, "O(n)");
    }

    private void doBinarySearch() {
        String key = searchField.getText().trim();

        if (key.isEmpty()) {
            resultArea.setText("Please enter a search key.");
            return;
        }

        if (sortedData == null || sortedData.isEmpty()) {
            resultArea.setText("Sorted Data is not loaded. Please Load Files first.");
            return;
        }

        SearchResult result = binarySearch(sortedData, key);
        printResult("Binary Search", key, result, "O(log n)");
    }

    private void doTernarySearch() {
        String key = searchField.getText().trim();

        if (key.isEmpty()) {
            resultArea.setText("Please enter a search key.");
            return;
        }

        if (sortedData == null || sortedData.isEmpty()) {
            resultArea.setText("Sorted Data is not loaded. Please Load Files first.");
            return;
        }

        SearchResult result = ternarySearch(sortedData, key);
        printResult("Ternary Search", key, result, "O(log3 N)");
    }
    
    /**
     * Çıktı metnini hazırlayan yardımcı metod (Kod tekrarını engeller)
     */
    private void printResult(String algorithm, String key, SearchResult result, String complexity) {
        StringBuilder sb = new StringBuilder();
        sb.append("Algorithm: ").append(algorithm).append("\n");
        sb.append("Search key: ").append(key).append("\n");
        
        if (result.index != -1) {
            sb.append("Result: Found\n");
            sb.append("Line number: ").append(result.index + 1).append("\n");
        } else {
            sb.append("Result: Not found\n");
        }
        
        sb.append("Steps: ").append(result.steps).append("\n");
        sb.append("Time Complexity: ").append(complexity);
        
        resultArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchToolGUI().setVisible(true));
    }
}
