package ex02;

import java.io.File;
import java.nio.file.Files;

public class CommandLineService {
    private java.nio.file.Path currentPath;
    private java.util.Scanner scanner;
    private String cmdString = "";

    public CommandLineService(java.nio.file.Path currentPath) {
        this.currentPath = currentPath;
    }

    private void renameFile(java.nio.file.Path filePath, java.nio.file.Path targetPath) {
        try {
            java.nio.file.Files.move(filePath, targetPath);
        } catch (java.io.IOException | java.nio.file.InvalidPathException e) {
            System.out.println("Error renaming file: " + e.getMessage());
        }
    }

    private void moveFile(java.nio.file.Path sourcePath, java.nio.file.Path targetPath) {
        try {
            java.nio.file.Files.move(sourcePath, targetPath.resolve(sourcePath.getFileName()),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (java.io.IOException e) {
            System.out.println("Error moving file: " + e.getMessage());
        }
    }

    private void changeDirectory(java.nio.file.Path newPath) {
        if (java.nio.file.Files.isDirectory(newPath)) {
            currentPath = currentPath.resolve(newPath).normalize();
            System.out.println(currentPath);
        } else {
            System.out.println("The specified path is not a directory.");
        }
    }

    public static long getFolderSize(java.io.File folder) {
        long length = 0;
        java.io.File[] files = folder.listFiles();
        if (files != null) {
            for (java.io.File file : files) {
                if (file.isFile()) {
                    try {
                        length += java.nio.file.Files.size(file.toPath());
                    } catch (java.io.IOException e) {
                    }
                } else {
                    length += getFolderSize(file);
                }
            }
        }
        return length;
    }

    private String getSizeWithUnit(long size) {
        return String.format("%.2f", (float) size / 1000) + " KB";
    }

    private void listDirContent() {
        try (java.util.stream.Stream<java.nio.file.Path> paths = java.nio.file.Files.walk(currentPath, 1)) {
            paths.forEach(path -> {
                try {
                    if (path.equals(currentPath)) {
                        return;
                    }
                    String name = path.getFileName().toString();
                    long size = 0;
                    if (java.nio.file.Files.isDirectory(path) && !java.nio.file.Files.isSymbolicLink(path)) {
                        size = getFolderSize(path.toFile());
                    } else {
                        size = java.nio.file.Files.size(path);
                    }
                    System.out.println(name + " " + getSizeWithUnit(size));
                } catch (java.io.IOException e) {
                }
            });
        } catch (java.io.IOException e) {
        }
    }

    public void runCommand() {
        scanner = new java.util.Scanner(System.in);
        String commandParts[];
        while (true) {
            try {
                cmdString = scanner.nextLine();
                cmdString = cmdString.trim();
                if (cmdString.equals("exit")) {
                    scanner.close();
                    break;
                }
            } catch (java.util.NoSuchElementException | IllegalStateException e) {
                System.out.println("Exception : " + e.getMessage());
                continue;
            }
            if (cmdString == null || cmdString.trim().isBlank()) {
                continue;
            }
            commandParts = cmdString.split(" ");
            switch (commandParts.length) {
                case 1 -> {
                    if (commandParts[0].equals("ls")) {
                        listDirContent();
                    } else {
                        System.out.println("Unknown Command line : " + cmdString);
                        continue;
                    }
                }
                case 2 -> {
                    if (commandParts[0].equals("cd")) {
                        java.nio.file.Path p = java.nio.file.Paths.get(commandParts[1]);
                        if (p.isAbsolute()) {
                            changeDirectory(p);
                        } else {
                            java.nio.file.Path tmPath = currentPath.resolve(p);
                            changeDirectory(tmPath);
                        }
                    } else {
                        System.out.println("Unknown Command line : " + cmdString);
                        continue;
                    }
                }
                case 3 -> {
                    if (commandParts[0].equals("mv")) {
                        java.nio.file.Path sourcePath = java.nio.file.Paths.get(commandParts[1]);
                        java.nio.file.Path targetPath = java.nio.file.Paths.get(commandParts[2]);
                        if (!sourcePath.isAbsolute()) {
                            sourcePath = currentPath.resolve(sourcePath).normalize();
                        }
                        if (!targetPath.isAbsolute()) {
                            targetPath = currentPath.resolve(targetPath).normalize();
                        }
                        if (java.nio.file.Files.isDirectory(targetPath)) {
                            moveFile(sourcePath, targetPath);
                        } else {
                            renameFile(sourcePath, targetPath);
                        }
                    } else {
                        System.out.println("Unknown Command line : " + cmdString);
                        continue;
                    }
                }
                default -> {
                    System.out.println("Unknown Command line : " + cmdString);
                    continue;
                }
            }
        }
    }
}