package com.airbnb.lottie.network;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class FileExtension extends Enum {
    private static final FileExtension[] $VALUES;
    public static final enum FileExtension GZIP;
    public static final enum FileExtension JSON;
    public static final enum FileExtension ZIP;
    public final String extension;

    private static FileExtension[] $values() [...] // Inlined contents

    static {
        FileExtension.JSON = new FileExtension("JSON", 0, ".json");
        FileExtension.ZIP = new FileExtension("ZIP", 1, ".zip");
        FileExtension.GZIP = new FileExtension("GZIP", 2, ".gz");
        FileExtension.$VALUES = new FileExtension[]{FileExtension.JSON, FileExtension.ZIP, FileExtension.GZIP};
    }

    private FileExtension(String s, int v, String s1) {
        super(s, v);
        this.extension = s1;
    }

    public String tempExtension() {
        return ".temp" + this.extension;
    }

    @Override
    public String toString() {
        return this.extension;
    }

    public static FileExtension valueOf(String s) {
        return (FileExtension)Enum.valueOf(FileExtension.class, s);
    }

    public static FileExtension[] values() {
        return (FileExtension[])FileExtension.$VALUES.clone();
    }
}

