package com.excalibur.media.formatter.provider.hash;

import com.excalibur.media.formatter.model.FilenameType;
import com.excalibur.media.support.exception.Exceptions;

public class ConcurrentMD5Formatter extends AbstractMD5Formatter {
    @Override
    public String format(String filename) {
        throw Exceptions.notSupported("ConcurrentMD5Formatter");
    }

    @Override
    public FilenameType getType() {
        return FilenameType.CONCURRENT_HASH;
    }
}
