package com.google.common.collect;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class MapMaker.Dummy extends Enum {
    private static final MapMaker.Dummy[] $VALUES;
    public static final enum MapMaker.Dummy VALUE;

    private static MapMaker.Dummy[] $values() [...] // Inlined contents

    static {
        MapMaker.Dummy.VALUE = new MapMaker.Dummy("VALUE", 0);
        MapMaker.Dummy.$VALUES = new MapMaker.Dummy[]{MapMaker.Dummy.VALUE};
    }

    private MapMaker.Dummy(String s, int v) {
        super(s, v);
    }

    public static MapMaker.Dummy valueOf(String s) {
        return (MapMaker.Dummy)Enum.valueOf(MapMaker.Dummy.class, s);
    }

    public static MapMaker.Dummy[] values() {
        return (MapMaker.Dummy[])MapMaker.Dummy.$VALUES.clone();
    }
}

