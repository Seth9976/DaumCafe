package net.daum.android.cafe.activity.search.suggest;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class HolderType extends Enum {
    private static final HolderType[] $VALUES;
    public static final enum HolderType Footer;
    public static final enum HolderType Header;
    public static final enum HolderType Item;

    private static HolderType[] $values() [...] // Inlined contents

    static {
        HolderType.Header = new HolderType("Header", 0);
        HolderType.Item = new HolderType("Item", 1);
        HolderType.Footer = new HolderType("Footer", 2);
        HolderType.$VALUES = new HolderType[]{HolderType.Header, HolderType.Item, HolderType.Footer};
    }

    private HolderType(String s, int v) {
        super(s, v);
    }

    public static HolderType byViewType(int v) {
        HolderType[] arr_holderType = HolderType.values();
        for(int v1 = 0; v1 < arr_holderType.length; ++v1) {
            HolderType holderType0 = arr_holderType[v1];
            if(holderType0.equal(v)) {
                return holderType0;
            }
        }
        throw new IllegalStateException("unexpected orinal: " + v);
    }

    public boolean equal(int v) {
        return this.getViewType() == v;
    }

    public int getViewType() {
        return this.ordinal();
    }

    public static HolderType valueOf(String s) {
        return (HolderType)Enum.valueOf(HolderType.class, s);
    }

    public static HolderType[] values() {
        return (HolderType[])HolderType.$VALUES.clone();
    }
}

