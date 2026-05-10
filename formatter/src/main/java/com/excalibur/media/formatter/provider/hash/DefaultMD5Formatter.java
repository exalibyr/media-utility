package com.excalibur.media.formatter.provider.hash;


import com.excalibur.media.formatter.model.FilenameType;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class DefaultMD5Formatter extends AbstractMD5Formatter {

    @Override
    public String format(String filename) {
        try (FileInputStream stream = new FileInputStream(filename)) {
            return hexFormat.formatHex(
                    md5.digest(stream.readAllBytes())
            );
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found!", e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public FilenameType getType() {
        return FilenameType.HASH;
    }
}
