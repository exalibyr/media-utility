package com.excalibur.media.formatter.provider.hash;

import com.excalibur.media.formatter.model.FilenameType;
import com.excalibur.media.support.exception.Exceptions;

import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

public class ImprovedMD5Formatter extends AbstractMD5Formatter {
    @Override
    public String format(String filename) {
        try (RandomAccessFile file = new RandomAccessFile(filename, "r");
             FileChannel channel = file.getChannel()) {

            long fileSize = channel.size();
            long position = 0;
            // Лимит одного отображения (чуть меньше 2 ГБ для безопасности)
            long MAP_SIZE = Integer.MAX_VALUE;

            while (position < fileSize) {
                long remaining = fileSize - position;
                long bytesToMap = Math.min(remaining, MAP_SIZE);

                // Отображаем часть файла в память
                MappedByteBuffer buffer = channel.map(FileChannel.MapMode.READ_ONLY, position, bytesToMap);

                // Обновляем Digest данными из буфера
                md5.update(buffer);

                position += bytesToMap;
            }

            return hexFormat.formatHex(md5.digest());
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при маппинге файла", e);
        }
    }

    @Override
    public FilenameType getType() {
        return FilenameType.IMPROVED_HASH;
    }
}
