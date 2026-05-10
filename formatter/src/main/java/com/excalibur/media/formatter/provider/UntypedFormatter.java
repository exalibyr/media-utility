package com.excalibur.media.formatter.provider;

import com.excalibur.media.formatter.model.FilenameType;

public interface UntypedFormatter extends Formatter {

    @Override
    default FilenameType getType() {
        return null;
    }

}
