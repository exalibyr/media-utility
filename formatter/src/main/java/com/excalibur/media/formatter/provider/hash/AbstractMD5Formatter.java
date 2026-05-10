package com.excalibur.media.formatter.provider.hash;

import com.excalibur.media.formatter.provider.Formatter;
import com.excalibur.media.formatter.provider.UntypedFormatter;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public abstract class AbstractMD5Formatter implements Formatter {

    protected final MessageDigest md5;
    protected final HexFormat hexFormat;

    public AbstractMD5Formatter() {
        try {
            this.md5 = MessageDigest.getInstance("MD5");
            this.hexFormat = HexFormat.of();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 initialization exception: ", e);
        }
    }

}
