package com.excalibur.media.formatter.provider;

import com.excalibur.media.formatter.model.FilenameType;

public class XMLTestEmptyFormatter implements Formatter {

    @Override
    public String format(String filename) {
        return "_" + filename;
    }

    @Override
    public FilenameType getType() {
        return FilenameType.XML_TEST;
    }
}
