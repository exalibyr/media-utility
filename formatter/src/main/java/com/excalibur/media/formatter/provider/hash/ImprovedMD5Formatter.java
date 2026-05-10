package com.excalibur.media.formatter.provider.hash;

import com.excalibur.media.formatter.model.FilenameType;
import com.excalibur.media.support.exception.Exceptions;

public class ImprovedMD5Formatter extends AbstractMD5Formatter {
    @Override
    public String format(String filename) {
        throw Exceptions.notSupported("ImprovedMD5Formatter");
    }

    @Override
    public FilenameType getType() {
        return FilenameType.IMPROVED_HASH;
    }
}
