package androidx.fragment.app.strictmode;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"androidx/fragment/app/strictmode/FragmentStrictMode$Flag", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "<init>", "(Ljava/lang/String;I)V", "PENALTY_LOG", "PENALTY_DEATH", "DETECT_FRAGMENT_REUSE", "DETECT_FRAGMENT_TAG_USAGE", "DETECT_WRONG_NESTED_HIERARCHY", "DETECT_RETAIN_INSTANCE_USAGE", "DETECT_SET_USER_VISIBLE_HINT", "DETECT_TARGET_FRAGMENT_USAGE", "DETECT_WRONG_FRAGMENT_CONTAINER", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class FragmentStrictMode.Flag extends Enum {
    private static final FragmentStrictMode.Flag[] $VALUES;
    public static final enum FragmentStrictMode.Flag DETECT_FRAGMENT_REUSE;
    public static final enum FragmentStrictMode.Flag DETECT_FRAGMENT_TAG_USAGE;
    public static final enum FragmentStrictMode.Flag DETECT_RETAIN_INSTANCE_USAGE;
    public static final enum FragmentStrictMode.Flag DETECT_SET_USER_VISIBLE_HINT;
    public static final enum FragmentStrictMode.Flag DETECT_TARGET_FRAGMENT_USAGE;
    public static final enum FragmentStrictMode.Flag DETECT_WRONG_FRAGMENT_CONTAINER;
    public static final enum FragmentStrictMode.Flag DETECT_WRONG_NESTED_HIERARCHY;
    public static final enum FragmentStrictMode.Flag PENALTY_DEATH;
    public static final enum FragmentStrictMode.Flag PENALTY_LOG;

    private static final FragmentStrictMode.Flag[] $values() [...] // Inlined contents

    static {
        FragmentStrictMode.Flag.PENALTY_LOG = new FragmentStrictMode.Flag("PENALTY_LOG", 0);
        FragmentStrictMode.Flag.PENALTY_DEATH = new FragmentStrictMode.Flag("PENALTY_DEATH", 1);
        FragmentStrictMode.Flag.DETECT_FRAGMENT_REUSE = new FragmentStrictMode.Flag("DETECT_FRAGMENT_REUSE", 2);
        FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE = new FragmentStrictMode.Flag("DETECT_FRAGMENT_TAG_USAGE", 3);
        FragmentStrictMode.Flag.DETECT_WRONG_NESTED_HIERARCHY = new FragmentStrictMode.Flag("DETECT_WRONG_NESTED_HIERARCHY", 4);
        FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE = new FragmentStrictMode.Flag("DETECT_RETAIN_INSTANCE_USAGE", 5);
        FragmentStrictMode.Flag.DETECT_SET_USER_VISIBLE_HINT = new FragmentStrictMode.Flag("DETECT_SET_USER_VISIBLE_HINT", 6);
        FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE = new FragmentStrictMode.Flag("DETECT_TARGET_FRAGMENT_USAGE", 7);
        FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER = new FragmentStrictMode.Flag("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        FragmentStrictMode.Flag.$VALUES = new FragmentStrictMode.Flag[]{FragmentStrictMode.Flag.PENALTY_LOG, FragmentStrictMode.Flag.PENALTY_DEATH, FragmentStrictMode.Flag.DETECT_FRAGMENT_REUSE, FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE, FragmentStrictMode.Flag.DETECT_WRONG_NESTED_HIERARCHY, FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE, FragmentStrictMode.Flag.DETECT_SET_USER_VISIBLE_HINT, FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE, FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER};
    }

    private FragmentStrictMode.Flag(String s, int v) {
        super(s, v);
    }

    public static FragmentStrictMode.Flag valueOf(String s) {
        return (FragmentStrictMode.Flag)Enum.valueOf(FragmentStrictMode.Flag.class, s);
    }

    public static FragmentStrictMode.Flag[] values() {
        return (FragmentStrictMode.Flag[])FragmentStrictMode.Flag.$VALUES.clone();
    }
}

