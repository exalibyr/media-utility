package com.excalibur.media.formatter.provider.hash;

import com.excalibur.media.formatter.model.FilenameType;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.DigestInputStream;

public class BufferedMD5Formatter extends AbstractMD5Formatter {

    @Override
    public String format(String filename) {
        try (
                FileInputStream stream = new FileInputStream(filename);
                DigestInputStream digestStream = new DigestInputStream(stream, md5)
        ) {
                // let digest stream update md5 itself while reading buffer
                byte[] buffer = new byte[128 * 1024];
                while (digestStream.read(buffer) != -1) {}
                return hexFormat.formatHex(md5.digest());
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found!", e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public FilenameType getType() {
        return FilenameType.BUFFERED_HASH;
    }
}
