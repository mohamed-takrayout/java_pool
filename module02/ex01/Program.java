public class Program {
    private static final java.util.Map<String, Integer> DICTIONARY = new java.util.HashMap<>();
    private static final java.util.Map<String, Integer> DICTIONARY_FILE1 = new java.util.HashMap<>();
    private static final java.util.Map<String, Integer> DICTIONARY_FILE2 = new java.util.HashMap<>();

    private static final String DICTIONARY_FILE = "dictionary.txt";
    private static int[] vectorFile1;
    private static int[] vectorFile2;

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java Program <input_file.txt> <output_file.txt>");
            return;
        }
        String inputFile1 = args[0];
        String inputFile2 = args[1];
        System.out.println("Input file: " + inputFile1);
        System.out.println("Output file: " + inputFile2);
        try {

            for (String word : getWordsFromFile(inputFile1)) {
                if (word != null && !word.isEmpty()) {
                    DICTIONARY.put(word, DICTIONARY.getOrDefault(word, 0) + 1);
                    DICTIONARY_FILE1.put(word, DICTIONARY_FILE1.getOrDefault(word, 0) + 1);

                }
            }
            for (String word : getWordsFromFile(inputFile2)) {
                if (word != null && !word.isEmpty()) {
                    DICTIONARY.put(word, DICTIONARY.getOrDefault(word, 0) + 1);
                    DICTIONARY_FILE2.put(word, DICTIONARY_FILE2.getOrDefault(word, 0) + 1);
                }
            }
        } catch (java.io.IOException e) {
            System.err.println("Error reading input files: " + e.getMessage());
        } catch (java.nio.file.InvalidPathException e) {
            System.err.println("Invalid input file path: " + e.getMessage());
        }
        try {
            writeDictionaryToFile(DICTIONARY_FILE);
        } catch (java.io.IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        } catch (java.nio.file.InvalidPathException e) {
            System.err.println("Invalid file path: " + e.getMessage());
        }
        vectorFile1 = new int[DICTIONARY.size()];
        vectorFile2 = new int[DICTIONARY.size()];
        int i = 0;
        for (String word : DICTIONARY.keySet()) {
            vectorFile1[i] = DICTIONARY_FILE1.getOrDefault(word, 0);
            vectorFile2[i] = DICTIONARY_FILE2.getOrDefault(word, 0);
            i++;
        }
        System.out.println("Vector for file 1: " + java.util.Arrays.toString(vectorFile1));
        System.out.println("Vector for file 2: " + java.util.Arrays.toString(vectorFile2));
        double similarity = calculateCosineSimilarity(vectorFile1, vectorFile2);
        System.out.printf("Cosine similarity: %.4f%n", similarity);
    }

    private static java.util.ArrayList<String> getWordsFromFile(String filePath)
            throws java.io.IOException, java.nio.file.InvalidPathException {
        try (java.io.BufferedReader reader = java.nio.file.Files.newBufferedReader(java.nio.file.Paths.get(filePath),
                java.nio.charset.StandardCharsets.UTF_8)) {
            String line;
            java.util.ArrayList<String> wordsArray = new java.util.ArrayList<>();
            String words[];
            while ((line = reader.readLine()) != null) {
                words = line.split(" ");
                for (String word : words) {
                    if (word != null && !word.isEmpty()) {
                        wordsArray.add(word);
                    }
                }
            }
            return wordsArray;
        }
    }

    private static void writeDictionaryToFile(String filePath) throws java.io.IOException, java.nio.file.InvalidPathException {
        try (java.io.BufferedWriter writer = java.nio.file.Files.newBufferedWriter(java.nio.file.Paths.get(filePath),
                java.nio.charset.StandardCharsets.UTF_8)) {
            for (java.util.Map.Entry<String, Integer> entry : DICTIONARY.entrySet()) {
                writer.write(entry.getKey() + " ");
            }
            writer.flush();
        }
    }

    private static double calculateCosineSimilarity(int[] vector1, int[] vector2) throws IllegalArgumentException {
        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException("Vectors must have the same length");
        }
        double dotProduct = 0.0;
        double normVector1 = 0.0;
        double normVector2 = 0.0;
        for (int i = 0; i < vector1.length; i++) {
            dotProduct += vector1[i] * vector2[i];
            normVector1 += Math.pow(vector1[i], 2);
            normVector2 += Math.pow(vector2[i], 2);
        }
        if (normVector1 == 0 || normVector2 == 0) {
            return 0.0;
        }
        return dotProduct / (Math.sqrt(normVector1) * Math.sqrt(normVector2));
    }

}
