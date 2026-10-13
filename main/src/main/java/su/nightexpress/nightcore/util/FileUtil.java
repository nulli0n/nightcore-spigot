package su.nightexpress.nightcore.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.function.Predicate;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public final class FileUtil {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileUtil.class);

    private FileUtil() {
    }

    public static void copy(InputStream inputStream, File file) {
        try {
            FileOutputStream outputStream = new FileOutputStream(file);
            byte[] array = new byte[1024];
            int read;
            while ((read = inputStream.read(array)) > 0) {
                outputStream.write(array, 0, read);
            }
            outputStream.close();
            inputStream.close();
        }
        catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    @Deprecated(since = "2.17.0", forRemoval = true)
    public static boolean createFileIfNotExists(Path path) {
        if (Files.exists(path)) return false;

        try {
            Files.createDirectories(path.getParent());
            Files.createFile(path);
            return true;
        }
        catch (IOException exception) {
            exception.printStackTrace();
            return false;
        }
    }

    /**
     * Creates a new file at the specified path if it does not already exist.
     * Also creates any necessary parent directories.
     * 
     * @param path the path of the file to create
     * @return true if the file was created, false if it already exists
     * @throws IOException if an I/O error occurs
     */
    public static boolean createFile(Path path) throws IOException {
        if (Files.exists(path)) return false;

        Files.createDirectories(path.getParent());
        Files.createFile(path);
        return true;
    }

    @Deprecated(since = "2.17.0", forRemoval = true)
    public static boolean create(File file) {
        if (file.exists()) return false;

        File parent = file.getParentFile();
        if (parent == null) return false;

        parent.mkdirs();
        try {
            return file.createNewFile();
        }
        catch (IOException exception) {
            exception.printStackTrace();
            return false;
        }
    }


    public static String getNameWithoutExtension(Path path) {
        String fileName = path.getFileName().toString();
        int index = fileName.lastIndexOf('.');
        if (index == -1) return fileName;

        return fileName.substring(0, index);
    }


    public static List<File> getConfigFiles(String path) {
        return getConfigFiles(path, false);
    }


    public static List<File> getConfigFiles(String path, boolean deep) {
        return getFiles(path, FileConfig.EXTENSION, deep);
    }


    public static List<File> getFiles(String path) {
        return getFiles(path, false);
    }


    public static List<File> getFiles(String path, boolean deep) {
        return getFiles(path, null, deep);
    }


    public static List<File> getFiles(String path, @Nullable String extension, boolean deep) {
        List<File> files = new ArrayList<>();

        File folder = new File(path);
        File[] listOfFiles = folder.listFiles();
        if (listOfFiles == null) return files;

        for (File file : listOfFiles) {
            if (file.isFile()) {
                if (extension == null || file.getName().endsWith(extension)) {
                    files.add(file);
                }
            }
            else if (file.isDirectory() && deep) {
                files.addAll(getFiles(file.getPath(), true));
            }
        }
        return files;
    }


    public static List<Path> findYamlFiles(String directoryPath) {
        return findYamlFiles(Path.of(directoryPath));
    }


    public static List<Path> findFiles(String directoryPath) {
        return findFiles(Path.of(directoryPath));
    }


    public static List<Path> findFiles(String directoryPath, Predicate<Path> predicate) {
        return findFiles(Path.of(directoryPath), predicate);
    }


    public static List<Path> findYamlFiles(Path directoryPath) {
        return findFiles(directoryPath, path -> Files.isRegularFile(path) && path.toString().endsWith(
            FileConfig.EXTENSION));
    }


    public static List<Path> findFiles(Path directoryPath) {
        return findFiles(directoryPath, Files::isRegularFile);
    }


    public static List<Path> findFiles(Path path, Predicate<Path> predicate) {
        if (!Files.exists(path)) return Collections.emptyList();

        try (Stream<Path> stream = Files.list(path)) {
            return stream.filter(predicate).toList();
        }
        catch (IOException exception) {
            exception.printStackTrace();
            return Collections.emptyList();
        }
    }


    public static List<File> getFolders(String path) {
        File folder = new File(path);
        File[] listOfFiles = folder.listFiles();
        if (listOfFiles == null) return Collections.emptyList();

        return Stream.of(listOfFiles).filter(File::isDirectory).toList();
    }

    public static boolean deleteRecursive(String path) {
        return deleteRecursive(new File(path));
    }

    public static boolean deleteRecursive(File dir) {
        if (!dir.exists()) return false;

        File[] inside = dir.listFiles();
        if (inside != null) {
            for (File file : inside) {
                deleteRecursive(file);
            }
        }
        return dir.delete();
    }

    @Deprecated
    public static void extractResources(File pluginFile, String fromPath, File destination) {
        if (!destination.exists()) {
            if (!destination.mkdirs()) {
                return;
            }
        }

        try {
            JarFile jar = new JarFile(pluginFile);
            Enumeration<JarEntry> entries = jar.entries();

            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                String path = entry.getName();
                if (entry.isDirectory() || !path.startsWith(fromPath)) continue;

                File file = new File(destination, path.replaceFirst(fromPath, ""));
                if (file.exists()) continue;

                FileUtil.create(file);
                InputStream inputStream = jar.getInputStream(entry);
                FileOutputStream outputStream = new FileOutputStream(file);

                while (inputStream.available() > 0) {
                    outputStream.write(inputStream.read());
                }
                outputStream.close();
                inputStream.close();
            }

            jar.close();
        }
        catch (IOException exception) {
            LOGGER.error("Failed to extract resources from JAR: " + pluginFile, exception);
        }
    }

    public static void extractResources(Path pluginFile, String fromPath, Path destination) {
        try {
            Files.createDirectories(destination);

            // Open the JAR file as a file system
            try (FileSystem jarFs = FileSystems.newFileSystem(pluginFile, (ClassLoader) null)) {
                Path sourceRoot = jarFs.getPath(fromPath);

                if (Files.notExists(sourceRoot)) {
                    return;
                }

                // Walk through the file tree inside the JAR
                try (Stream<Path> pathStream = Files.walk(sourceRoot)) {
                    pathStream.forEach(jarPath -> {
                        try {
                            // Compute the relative path of the file inside the JAR (e.g., "config/lang.yml" -> "lang.yml")
                            Path relativePath = sourceRoot.relativize(jarPath);

                            // Resolve the target file path in the destination directory
                            Path targetFile = destination.resolve(relativePath.toString());

                            if (Files.isDirectory(jarPath)) {
                                Files.createDirectories(targetFile);
                            }
                            else if (Files.notExists(targetFile)) {
                                Files.createDirectories(targetFile.getParent());
                                Files.copy(jarPath, targetFile); // Copy the file from the JAR to the destination
                            }
                        }
                        catch (IOException e) {
                            LOGGER.error("Failed to copy resource from JAR: " + jarPath, e);
                        }
                    });
                }
            }
        }
        catch (IOException e) {
            LOGGER.error("Failed to extract resources from JAR: " + pluginFile, e);
        }
    }
}
