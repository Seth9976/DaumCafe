package com.google.common.io;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class FileWriteMode extends Enum {
    private static final FileWriteMode[] $VALUES;
    public static final enum FileWriteMode APPEND;

    private static FileWriteMode[] $values() [...] // Inlined contents

    static {
        FileWriteMode.APPEND = new FileWriteMode("APPEND", 0);
        FileWriteMode.$VALUES = new FileWriteMode[]{FileWriteMode.APPEND};
    }

    private FileWriteMode(String s, int v) {
        super(s, v);
    }

    public static FileWriteMode valueOf(String s) {
        return (FileWriteMode)Enum.valueOf(FileWriteMode.class, s);
    }

    public static FileWriteMode[] values() {
        return (FileWriteMode[])FileWriteMode.$VALUES.clone();
    }
}

