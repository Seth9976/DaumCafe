package androidx.profileinstaller;

import B.e;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class FileSectionType extends Enum {
    private static final FileSectionType[] $VALUES;
    public static final enum FileSectionType AGGREGATION_COUNT;
    public static final enum FileSectionType CLASSES;
    public static final enum FileSectionType DEX_FILES;
    public static final enum FileSectionType EXTRA_DESCRIPTORS;
    public static final enum FileSectionType METHODS;
    private final long mValue;

    private static FileSectionType[] $values() [...] // Inlined contents

    static {
        FileSectionType.DEX_FILES = new FileSectionType("DEX_FILES", 0, 0L);
        FileSectionType.EXTRA_DESCRIPTORS = new FileSectionType("EXTRA_DESCRIPTORS", 1, 1L);
        FileSectionType.CLASSES = new FileSectionType("CLASSES", 2, 2L);
        FileSectionType.METHODS = new FileSectionType("METHODS", 3, 3L);
        FileSectionType.AGGREGATION_COUNT = new FileSectionType("AGGREGATION_COUNT", 4, 4L);
        FileSectionType.$VALUES = new FileSectionType[]{FileSectionType.DEX_FILES, FileSectionType.EXTRA_DESCRIPTORS, FileSectionType.CLASSES, FileSectionType.METHODS, FileSectionType.AGGREGATION_COUNT};
    }

    private FileSectionType(String s, int v, long v1) {
        super(s, v);
        this.mValue = v1;
    }

    public static FileSectionType fromValue(long v) {
        FileSectionType[] arr_fileSectionType = FileSectionType.values();
        for(int v1 = 0; v1 < arr_fileSectionType.length; ++v1) {
            if(arr_fileSectionType[v1].getValue() == v) {
                return arr_fileSectionType[v1];
            }
        }
        throw new IllegalArgumentException(e.m(v, "Unsupported FileSection Type "));
    }

    public long getValue() {
        return this.mValue;
    }

    public static FileSectionType valueOf(String s) {
        return (FileSectionType)Enum.valueOf(FileSectionType.class, s);
    }

    public static FileSectionType[] values() {
        return (FileSectionType[])FileSectionType.$VALUES.clone();
    }
}

