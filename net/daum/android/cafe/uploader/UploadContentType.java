package net.daum.android.cafe.uploader;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class UploadContentType extends Enum {
    private static final UploadContentType[] $VALUES;
    public static final enum UploadContentType APPHOME_BACKGROUND;
    public static final enum UploadContentType ATTACH_FILE;
    public static final enum UploadContentType CAFE_IMAGE;
    public static final enum UploadContentType JOIN_PROFILE;
    public static final enum UploadContentType MOVIE;
    public static final enum UploadContentType NO_UPLOAD;

    private static UploadContentType[] $values() [...] // Inlined contents

    static {
        UploadContentType.CAFE_IMAGE = new UploadContentType("CAFE_IMAGE", 0);
        UploadContentType.ATTACH_FILE = new UploadContentType("ATTACH_FILE", 1);
        UploadContentType.MOVIE = new UploadContentType("MOVIE", 2);
        UploadContentType.JOIN_PROFILE = new UploadContentType("JOIN_PROFILE", 3);
        UploadContentType.APPHOME_BACKGROUND = new UploadContentType("APPHOME_BACKGROUND", 4);
        UploadContentType.NO_UPLOAD = new UploadContentType("NO_UPLOAD", 5);
        UploadContentType.$VALUES = new UploadContentType[]{UploadContentType.CAFE_IMAGE, UploadContentType.ATTACH_FILE, UploadContentType.MOVIE, UploadContentType.JOIN_PROFILE, UploadContentType.APPHOME_BACKGROUND, UploadContentType.NO_UPLOAD};
    }

    private UploadContentType(String s, int v) {
        super(s, v);
    }

    public static UploadContentType valueOf(String s) {
        return (UploadContentType)Enum.valueOf(UploadContentType.class, s);
    }

    public static UploadContentType[] values() {
        return (UploadContentType[])UploadContentType.$VALUES.clone();
    }
}

