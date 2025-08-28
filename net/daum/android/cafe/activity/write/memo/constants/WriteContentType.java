package net.daum.android.cafe.activity.write.memo.constants;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class WriteContentType extends Enum {
    private static final WriteContentType[] $VALUES;
    public static final enum WriteContentType ETC;
    public static final enum WriteContentType FILE;
    public static final enum WriteContentType IMAGE;
    public static final enum WriteContentType LINK;
    public static final enum WriteContentType MAP;
    public static final enum WriteContentType MOVIE;
    public static final enum WriteContentType STICKER;
    public static final enum WriteContentType TEXT;
    private final String attachType;

    private static WriteContentType[] $values() [...] // Inlined contents

    static {
        WriteContentType.TEXT = new WriteContentType("TEXT", 0, "C");
        WriteContentType.IMAGE = new WriteContentType("IMAGE", 1, "I");
        WriteContentType.MOVIE = new WriteContentType("MOVIE", 2, "V");
        WriteContentType.FILE = new WriteContentType("FILE", 3, "F");
        WriteContentType.MAP = new WriteContentType("MAP", 4, "M");
        WriteContentType.LINK = new WriteContentType("LINK", 5, "L");
        WriteContentType.STICKER = new WriteContentType("STICKER", 6, "S");
        WriteContentType.ETC = new WriteContentType("ETC", 7, "");
        WriteContentType.$VALUES = new WriteContentType[]{WriteContentType.TEXT, WriteContentType.IMAGE, WriteContentType.MOVIE, WriteContentType.FILE, WriteContentType.MAP, WriteContentType.LINK, WriteContentType.STICKER, WriteContentType.ETC};
    }

    private WriteContentType(String s, int v, String s1) {
        super(s, v);
        this.attachType = s1;
    }

    public static WriteContentType convertTempWriteAttachTypeToWriteContentType(String s) {
        WriteContentType[] arr_writeContentType = WriteContentType.values();
        for(int v = 0; v < arr_writeContentType.length; ++v) {
            WriteContentType writeContentType0 = arr_writeContentType[v];
            if(writeContentType0.getAttachType().equals(s)) {
                return writeContentType0;
            }
        }
        return WriteContentType.ETC;
    }

    public String getAttachType() {
        return this.attachType;
    }

    public static WriteContentType getWriteContentType(String s) {
        WriteContentType[] arr_writeContentType = WriteContentType.values();
        for(int v = 0; v < arr_writeContentType.length; ++v) {
            WriteContentType writeContentType0 = arr_writeContentType[v];
            if(writeContentType0.name().equals(s)) {
                return writeContentType0;
            }
        }
        return WriteContentType.ETC;
    }

    public static WriteContentType valueOf(String s) {
        return (WriteContentType)Enum.valueOf(WriteContentType.class, s);
    }

    public static WriteContentType[] values() {
        return (WriteContentType[])WriteContentType.$VALUES.clone();
    }
}

