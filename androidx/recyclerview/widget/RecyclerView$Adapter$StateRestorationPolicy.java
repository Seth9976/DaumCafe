package androidx.recyclerview.widget;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class RecyclerView.Adapter.StateRestorationPolicy extends Enum {
    private static final RecyclerView.Adapter.StateRestorationPolicy[] $VALUES;
    public static final enum RecyclerView.Adapter.StateRestorationPolicy ALLOW;
    public static final enum RecyclerView.Adapter.StateRestorationPolicy PREVENT;
    public static final enum RecyclerView.Adapter.StateRestorationPolicy PREVENT_WHEN_EMPTY;

    static {
        RecyclerView.Adapter.StateRestorationPolicy.ALLOW = new RecyclerView.Adapter.StateRestorationPolicy("ALLOW", 0);
        RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY = new RecyclerView.Adapter.StateRestorationPolicy("PREVENT_WHEN_EMPTY", 1);
        RecyclerView.Adapter.StateRestorationPolicy.PREVENT = new RecyclerView.Adapter.StateRestorationPolicy("PREVENT", 2);
        RecyclerView.Adapter.StateRestorationPolicy.$VALUES = new RecyclerView.Adapter.StateRestorationPolicy[]{RecyclerView.Adapter.StateRestorationPolicy.ALLOW, RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY, RecyclerView.Adapter.StateRestorationPolicy.PREVENT};
    }

    private RecyclerView.Adapter.StateRestorationPolicy(String s, int v) {
        super(s, v);
    }

    public static RecyclerView.Adapter.StateRestorationPolicy valueOf(String s) {
        return (RecyclerView.Adapter.StateRestorationPolicy)Enum.valueOf(RecyclerView.Adapter.StateRestorationPolicy.class, s);
    }

    public static RecyclerView.Adapter.StateRestorationPolicy[] values() {
        return (RecyclerView.Adapter.StateRestorationPolicy[])RecyclerView.Adapter.StateRestorationPolicy.$VALUES.clone();
    }
}

