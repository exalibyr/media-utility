package com.excalibur.media.formatter.model;

import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public enum FilenameType {
    HASH, BUFFERED_HASH, IMPROVED_HASH, CONCURRENT_HASH,
    XML_TEST(
            Pattern.compile("pom"), ".xml"
    ),
    CANON(
            Pattern.compile("^\\d{4}-\\d{2}-\\d{4}-\\d{2}-\\d{6}$"),
            ".jpg", ".jpeg", ".mp4", ".cr3", ".xmp"
    ),
    OSMO_ACTION(
            Pattern.compile("^DJI_\\d{14}_\\d{4}_D$"),
            ".mp4", ".lrf"),
    SAMSUNG_S22(
            Pattern.compile("^\\d{8}_\\d{6}$"),
            ".jpg", ".mp4", ".dng"
    );

    FilenameType() {
        this(false, List.of(), Set.of());
    }

    FilenameType(Pattern pattern, String... extensions) {
        this(true, List.of(pattern), Set.of(extensions));
    }

    FilenameType(boolean validate, List<Pattern> patterns, Set<String> extensions) {
        this.validate = validate;
        this.patterns = patterns;
        this.extensions = extensions;
    }

    private final List<Pattern> patterns;

    private final Set<String> extensions;

    private final boolean validate;

    public List<Pattern> patterns() {
        return patterns;
    }

    public Set<String> extensions() {
        return extensions;
    }

    public boolean validate() {
        return validate;
    }

    @Override
    public String toString() {
        return this.name();
    }
}
