package com.bumptech.glide.load;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DataSource extends Enum {
    private static final DataSource[] $VALUES;
    public static final enum DataSource DATA_DISK_CACHE;
    public static final enum DataSource LOCAL;
    public static final enum DataSource MEMORY_CACHE;
    public static final enum DataSource REMOTE;
    public static final enum DataSource RESOURCE_DISK_CACHE;

    static {
        DataSource.LOCAL = new DataSource("LOCAL", 0);
        DataSource.REMOTE = new DataSource("REMOTE", 1);
        DataSource.DATA_DISK_CACHE = new DataSource("DATA_DISK_CACHE", 2);
        DataSource.RESOURCE_DISK_CACHE = new DataSource("RESOURCE_DISK_CACHE", 3);
        DataSource.MEMORY_CACHE = new DataSource("MEMORY_CACHE", 4);
        DataSource.$VALUES = new DataSource[]{DataSource.LOCAL, DataSource.REMOTE, DataSource.DATA_DISK_CACHE, DataSource.RESOURCE_DISK_CACHE, DataSource.MEMORY_CACHE};
    }

    private DataSource(String s, int v) {
        super(s, v);
    }

    public static DataSource valueOf(String s) {
        return (DataSource)Enum.valueOf(DataSource.class, s);
    }

    public static DataSource[] values() {
        return (DataSource[])DataSource.$VALUES.clone();
    }
}

