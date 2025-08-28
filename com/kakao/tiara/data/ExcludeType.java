package com.kakao.tiara.data;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ExcludeType extends Enum {
    private static final ExcludeType[] $VALUES;
    public static final enum ExcludeType ALL;
    public static final enum ExcludeType IDENTIFIED;
    public static final enum ExcludeType NON_IDENTIFIED;
    private String name;

    static {
        ExcludeType.ALL = new ExcludeType("ALL", 0, "all");
        ExcludeType.IDENTIFIED = new ExcludeType("IDENTIFIED", 1, "identified");
        ExcludeType.NON_IDENTIFIED = new ExcludeType("NON_IDENTIFIED", 2, "non_identified");
        ExcludeType.$VALUES = new ExcludeType[]{ExcludeType.ALL, ExcludeType.IDENTIFIED, ExcludeType.NON_IDENTIFIED};
    }

    private ExcludeType(String s, int v, String s1) {
        super(s, v);
        this.name = s1;
    }

    public String getName() {
        return this.name;
    }

    public static ExcludeType valueOf(String s) {
        return (ExcludeType)Enum.valueOf(ExcludeType.class, s);
    }

    public static ExcludeType[] values() {
        return (ExcludeType[])ExcludeType.$VALUES.clone();
    }
}

