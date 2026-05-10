package com.excalibur.media.formatter.service;

import com.excalibur.media.formatter.model.FilenameType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FilenameValidatorTest {

    @Test
    void validate() {
        assertTrue(FilenameValidator.validate(
                "/Users/excalibur/Documents/from external drives",
                FilenameType.HASH
        ));
        assertFalse(FilenameValidator.validate(
                "/Users/excalibur/Documents/pom.xml",
                FilenameType.XML_TEST
        ));
    }

}
