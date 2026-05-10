package com.excalibur.media.formatter.service;

import com.excalibur.media.formatter.model.FilenameType;
import com.excalibur.media.formatter.provider.Formatter;
import com.excalibur.media.formatter.FormatterFactory;
import com.excalibur.media.support.annotation.ThreadSafe;
import com.excalibur.media.support.exception.Exceptions;
import com.excalibur.media.support.exception.OperationFailedException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

@ThreadSafe
public class MediaService {

    private final Formatter formatter;
    private final FilenameType type;
    private final boolean recursiveSearch;

    private MediaService(FilenameType type, Formatter formatter, boolean recursiveSearch) {
        this.type = type;
        this.formatter = formatter;
        this.recursiveSearch = recursiveSearch;
    }

    public String hashFiles(String folder) {
        try {
            MessageDigest md5 = MessageDigest.getInstance("md5");
            AtomicInteger count = new AtomicInteger(0);

            hashFiles(Path.of(folder), type)
                    .entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByKey())
//                    .peek(e -> System.out.printf("HASH of [%s] = [%s]%n", e.getKey(), e.getValue()))
                    .forEachOrdered(e -> {
                        md5.update(e.getValue().getBytes(StandardCharsets.UTF_8));
                        count.incrementAndGet();
                    });

            String hash = HexFormat.of().formatHex(md5.digest());
            System.out.printf("%s of [%s] = [%s]%n", type, folder, hash);
            System.out.printf("Hashed %s files%n%n", count.get());
            return hash;
        } catch (Exception e) {
            throw Exceptions.operationFailed(e, "Failed to hash files in [%s]", folder);
        }
    }

    public Integer countFiles(String folder) {
        try {
            return countFiles(Path.of(folder), type);
        }
        catch (Exception e) {
            throw Exceptions.operationFailed(e, "Failed to count files in folder [%s]", folder);
        }
    }

    public Integer renameFiles(String folder) {
        try {
            //TODO make validator as interface too
            int result = renameFiles(Path.of(folder), type);
            System.out.printf("Formatted %s files%n", result);
            return result;
        }
        catch (Exception e) {
            throw Exceptions.operationFailed(e, "Failed to rename files in folder [%s]", folder);
        }
    }

    public static MediaService forTypeWithRecursive(FilenameType type, boolean recursive) {
        return new MediaService(
                type,
                FormatterFactory.of(type),
                recursive
        );
    }

    public static MediaService forType(FilenameType type) {
        return forTypeWithRecursive(type, false);
    }

    private Map<String, String> hashFiles(Path folder, FilenameType type) {

        try (DirectoryStream<Path> items = Files.newDirectoryStream(folder)) {

            Map<String, String> hash = new TreeMap<>();

            for (Path item : items) {

                if (recursiveSearch && item.toFile().isDirectory()) {
                    hash.putAll(hashFiles(item, type));
                }

                String path = item.toString();

                if (FilenameValidator.validate(item, type)) {
                    hash.put(path, formatter.format(path));
                }

            }

            return hash;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private int countFiles(Path folder, FilenameType type) throws IOException {

        try (DirectoryStream<Path> items = Files.newDirectoryStream(folder)) {

            int count = 0;

            for (Path item : items) {

                if (recursiveSearch && item.toFile().isDirectory()) {
                    count += countFiles(item, type);
                }

                if (FilenameValidator.validate(item, type)) {
                    count++;
                }

            }

            return count;

        }
    }

    private int renameFiles(Path folder, FilenameType type) {

        int count = 0;
        try (DirectoryStream<Path> items = Files.newDirectoryStream(folder)) {

            for (Path item : items) {

                if (recursiveSearch && item.toFile().isDirectory()) {
                    count += renameFiles(item, type);
                }

                String filename = item.getFileName().toString();

                if (FilenameValidator.validate(filename, type)) {
                    try {
                        Files.move(
                                item,
                                item.resolveSibling(formatter.format(filename)),
                                LinkOption.NOFOLLOW_LINKS
                        );
                        count++;
                    } catch (Exception e) {
                        System.err.printf("%s rename failed with message: %s%n", item.toAbsolutePath(), e.getMessage());
                        e.printStackTrace();
                        System.err.println();
                    }
                }

            }

        } catch (Exception e) {
            System.err.printf("Failed to open folder %s: %s%n", folder, e.getMessage());
            e.printStackTrace();
            System.err.println();
        }

        return count;
    }

}
