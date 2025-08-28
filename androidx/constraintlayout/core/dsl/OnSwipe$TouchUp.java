package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OnSwipe.TouchUp extends Enum {
    private static final OnSwipe.TouchUp[] $VALUES;
    public static final enum OnSwipe.TouchUp AUTOCOMPLETE;
    public static final enum OnSwipe.TouchUp DECELERATE;
    public static final enum OnSwipe.TouchUp DECELERATE_COMPLETE;
    public static final enum OnSwipe.TouchUp NEVER_COMPLETE_END;
    public static final enum OnSwipe.TouchUp NEVER_COMPLETE_START;
    public static final enum OnSwipe.TouchUp STOP;
    public static final enum OnSwipe.TouchUp TO_END;
    public static final enum OnSwipe.TouchUp TO_START;

    private static OnSwipe.TouchUp[] $values() [...] // Inlined contents

    static {
        OnSwipe.TouchUp.AUTOCOMPLETE = new OnSwipe.TouchUp("AUTOCOMPLETE", 0);
        OnSwipe.TouchUp.TO_START = new OnSwipe.TouchUp("TO_START", 1);
        OnSwipe.TouchUp.NEVER_COMPLETE_END = new OnSwipe.TouchUp("NEVER_COMPLETE_END", 2);
        OnSwipe.TouchUp.TO_END = new OnSwipe.TouchUp("TO_END", 3);
        OnSwipe.TouchUp.STOP = new OnSwipe.TouchUp("STOP", 4);
        OnSwipe.TouchUp.DECELERATE = new OnSwipe.TouchUp("DECELERATE", 5);
        OnSwipe.TouchUp.DECELERATE_COMPLETE = new OnSwipe.TouchUp("DECELERATE_COMPLETE", 6);
        OnSwipe.TouchUp.NEVER_COMPLETE_START = new OnSwipe.TouchUp("NEVER_COMPLETE_START", 7);
        OnSwipe.TouchUp.$VALUES = new OnSwipe.TouchUp[]{OnSwipe.TouchUp.AUTOCOMPLETE, OnSwipe.TouchUp.TO_START, OnSwipe.TouchUp.NEVER_COMPLETE_END, OnSwipe.TouchUp.TO_END, OnSwipe.TouchUp.STOP, OnSwipe.TouchUp.DECELERATE, OnSwipe.TouchUp.DECELERATE_COMPLETE, OnSwipe.TouchUp.NEVER_COMPLETE_START};
    }

    private OnSwipe.TouchUp(String s, int v) {
        super(s, v);
    }

    public static OnSwipe.TouchUp valueOf(String s) {
        return (OnSwipe.TouchUp)Enum.valueOf(OnSwipe.TouchUp.class, s);
    }

    public static OnSwipe.TouchUp[] values() {
        return (OnSwipe.TouchUp[])OnSwipe.TouchUp.$VALUES.clone();
    }
}

