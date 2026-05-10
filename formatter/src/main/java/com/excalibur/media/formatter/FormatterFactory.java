package com.excalibur.media.formatter;

import com.excalibur.media.formatter.model.FilenameType;
import com.excalibur.media.formatter.provider.*;
import com.excalibur.media.formatter.provider.hash.BufferedMD5Formatter;
import com.excalibur.media.formatter.provider.hash.ConcurrentMD5Formatter;
import com.excalibur.media.formatter.provider.hash.DefaultMD5Formatter;
import com.excalibur.media.formatter.provider.hash.ImprovedMD5Formatter;
import com.excalibur.media.support.annotation.ThreadSafe;

@ThreadSafe
public class FormatterFactory {

    private FormatterFactory() {}

    public static Formatter of(FilenameType type) {
        //TODO избавится от зависимости
        return switch (type) {
            case HASH -> new DefaultMD5Formatter();
            case BUFFERED_HASH -> new BufferedMD5Formatter();
            case IMPROVED_HASH -> new ImprovedMD5Formatter();
            case CONCURRENT_HASH -> new ConcurrentMD5Formatter();
            case XML_TEST -> new XMLTestEmptyFormatter();
            case CANON -> new DefaultCanonFormatter();
            case OSMO_ACTION -> new DefaultOsmoActionFormatter();
            case SAMSUNG_S22 -> new DefaultSamsungS22Formatter();
            case null, default -> throw new UnsupportedOperationException(String.format("Filename type %s not supported!", type));
        };
    }

}
