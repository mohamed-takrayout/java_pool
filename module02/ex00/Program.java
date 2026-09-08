package ex00;

import java.io.File;

public class Program {

    private static final String SIGNATURES_FILE = "signatures.txt";
    private static final String OUTPUT_FILE = "result.txt";
    private static final java.util.HexFormat HEX_FORMAT = java.util.HexFormat.of().withUpperCase();
    private static final java.util.Map<String, String> SIGNATURES = new java.util.HashMap<>();
    private static int maxSignatureLength = 0;

    public static void main(String[] args) {
        java.util.Scanner scanner = null;
        String line;
        File fileSignatures = new java.io.File(SIGNATURES_FILE);
        try {
            scanner = new java.util.Scanner(fileSignatures);
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String fileType = parts[0].trim();
                    byte[] signatureBytes = getSignatureAsBytes(parts[1].trim());
                    maxSignatureLength = Math.max(maxSignatureLength, signatureBytes.length);
                    SIGNATURES.put(HEX_FORMAT.formatHex(signatureBytes), fileType);
                }
            }
        } catch (java.io.FileNotFoundException ignored) {
            System.out.println("File not found: " + SIGNATURES_FILE);
        } catch (java.lang.NullPointerException | java.lang.IllegalStateException ignored) {
            System.out.println("Error reading file: " + SIGNATURES_FILE);
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
        try (java.io.FileOutputStream resultFile = new java.io.FileOutputStream(OUTPUT_FILE)) {
            scanner = new java.util.Scanner(System.in);
            while (true) {
                String fileName = scanner.nextLine();
                if (fileName.equals("42")) {
                    break;
                }
                try (java.io.FileInputStream fileInputStream = new java.io.FileInputStream(fileName)) {
                    byte[] buffer = new byte[maxSignatureLength];
                    int byteData;
                    int i = 0;
                    while (true) {
                        byteData = fileInputStream.read();
                        if (byteData == -1 || i >= buffer.length) {
                            System.out.println("UNDEFINED");
                            break;
                        }
                        buffer[i] = (byte) byteData;
                        String key = HEX_FORMAT.formatHex(buffer, 0, i + 1);
                        if (SIGNATURES.containsKey(key)) {
                            String fileType = SIGNATURES.get(key) + "\n";
                            resultFile.write(fileType.getBytes());
                            System.out.println("PROCESSED");
                            resultFile.flush();
                            break;
                        }
                        i++;
                    }
                } catch (java.io.FileNotFoundException ignored) {
                    System.out.println("File not found: " + fileName);
                } catch (java.io.IOException ignored) {
                    System.out.println("Error reading file " + fileName);
                }
            }
        } catch (java.io.FileNotFoundException ignored) {
            System.out.println("File not found: " + OUTPUT_FILE);
        } catch (java.io.IOException ignored) {
            System.out.println("Error writing to file " + OUTPUT_FILE);
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    private static byte[] getSignatureAsBytes(String signature) {
        String[] hexValues = signature.split(" ");
        byte[] bytes = new byte[hexValues.length];
        for (int i = 0; i < hexValues.length; i++) {
            bytes[i] = (byte) Integer.parseInt(hexValues[i], 16);
        }
        return bytes;
    }
}
