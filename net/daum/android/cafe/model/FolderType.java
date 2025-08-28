package net.daum.android.cafe.model;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class FolderType extends Enum {
    private static final FolderType[] $VALUES;
    public static final enum FolderType ALL;
    public static final enum FolderType ALL_CHILD;
    public static final enum FolderType FAVORITE;
    public static final enum FolderType NONE;
    public static final enum FolderType RECENT;

    private static FolderType[] $values() [...] // Inlined contents

    static {
        FolderType.RECENT = new FolderType("RECENT", 0);
        FolderType.FAVORITE = new FolderType("FAVORITE", 1);
        FolderType.ALL = new FolderType("ALL", 2);
        FolderType.ALL_CHILD = new FolderType("ALL_CHILD", 3);
        FolderType.NONE = new FolderType("NONE", 4);
        FolderType.$VALUES = new FolderType[]{FolderType.RECENT, FolderType.FAVORITE, FolderType.ALL, FolderType.ALL_CHILD, FolderType.NONE};
    }

    private FolderType(String s, int v) {
        super(s, v);
    }

    public boolean isBoard() {
        return this == FolderType.ALL || this == FolderType.ALL_CHILD;
    }

    public boolean isFavoriteFolder() {
        return this == FolderType.FAVORITE;
    }

    public boolean isRecent() {
        return this == FolderType.RECENT;
    }

    public static FolderType valueOf(String s) {
        return (FolderType)Enum.valueOf(FolderType.class, s);
    }

    public static FolderType[] values() {
        return (FolderType[])FolderType.$VALUES.clone();
    }
}

