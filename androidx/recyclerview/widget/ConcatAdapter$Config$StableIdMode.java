package androidx.recyclerview.widget;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ConcatAdapter.Config.StableIdMode extends Enum {
    private static final ConcatAdapter.Config.StableIdMode[] $VALUES;
    public static final enum ConcatAdapter.Config.StableIdMode ISOLATED_STABLE_IDS;
    public static final enum ConcatAdapter.Config.StableIdMode NO_STABLE_IDS;
    public static final enum ConcatAdapter.Config.StableIdMode SHARED_STABLE_IDS;

    static {
        ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS = new ConcatAdapter.Config.StableIdMode("NO_STABLE_IDS", 0);
        ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS = new ConcatAdapter.Config.StableIdMode("ISOLATED_STABLE_IDS", 1);
        ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS = new ConcatAdapter.Config.StableIdMode("SHARED_STABLE_IDS", 2);
        ConcatAdapter.Config.StableIdMode.$VALUES = new ConcatAdapter.Config.StableIdMode[]{ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS, ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS, ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS};
    }

    private ConcatAdapter.Config.StableIdMode(String s, int v) {
        super(s, v);
    }

    public static ConcatAdapter.Config.StableIdMode valueOf(String s) {
        return (ConcatAdapter.Config.StableIdMode)Enum.valueOf(ConcatAdapter.Config.StableIdMode.class, s);
    }

    public static ConcatAdapter.Config.StableIdMode[] values() {
        return (ConcatAdapter.Config.StableIdMode[])ConcatAdapter.Config.StableIdMode.$VALUES.clone();
    }
}

