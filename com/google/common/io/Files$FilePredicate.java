package com.google.common.io;

import com.google.common.base.k0;
import java.io.File;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Files.FilePredicate extends Enum implements k0 {
    private static final Files.FilePredicate[] $VALUES;
    public static final enum Files.FilePredicate IS_DIRECTORY;
    public static final enum Files.FilePredicate IS_FILE;

    private static Files.FilePredicate[] $values() [...] // Inlined contents

    static {
        Files.FilePredicate.IS_DIRECTORY = new Files.FilePredicate("IS_DIRECTORY", 0) {
            {
                super(s, v, null);
            }

            public boolean apply(File file0) {
                return file0.isDirectory();
            }

            @Override  // com.google.common.io.Files$FilePredicate
            public boolean apply(Object object0) {
                return this.apply(((File)object0));
            }

            @Override
            public String toString() {
                return "Files.isDirectory()";
            }
        };
        Files.FilePredicate.IS_FILE = new Files.FilePredicate("IS_FILE", 1) {
            {
                super(s, v, null);
            }

            public boolean apply(File file0) {
                return file0.isFile();
            }

            @Override  // com.google.common.io.Files$FilePredicate
            public boolean apply(Object object0) {
                return this.apply(((File)object0));
            }

            @Override
            public String toString() {
                return "Files.isFile()";
            }
        };
        Files.FilePredicate.$VALUES = new Files.FilePredicate[]{Files.FilePredicate.IS_DIRECTORY, Files.FilePredicate.IS_FILE};
    }

    private Files.FilePredicate(String s, int v) {
        super(s, v);
    }

    public Files.FilePredicate(String s, int v, a a0) {
        this(s, v);
    }

    @Override  // com.google.common.base.k0
    public abstract boolean apply(Object arg1);

    public static Files.FilePredicate valueOf(String s) {
        return (Files.FilePredicate)Enum.valueOf(Files.FilePredicate.class, s);
    }

    public static Files.FilePredicate[] values() {
        return (Files.FilePredicate[])Files.FilePredicate.$VALUES.clone();
    }
}

