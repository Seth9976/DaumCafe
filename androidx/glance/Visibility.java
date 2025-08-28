package androidx.glance;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/glance/Visibility;", "", "(Ljava/lang/String;I)V", "Visible", "Invisible", "Gone", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Visibility extends Enum {
    private static final Visibility[] $VALUES;
    public static final enum Visibility Gone;
    public static final enum Visibility Invisible;
    public static final enum Visibility Visible;

    private static final Visibility[] $values() [...] // Inlined contents

    static {
        Visibility.Visible = new Visibility("Visible", 0);
        Visibility.Invisible = new Visibility("Invisible", 1);
        Visibility.Gone = new Visibility("Gone", 2);
        Visibility.$VALUES = new Visibility[]{Visibility.Visible, Visibility.Invisible, Visibility.Gone};
    }

    private Visibility(String s, int v) {
        super(s, v);
    }

    public static Visibility valueOf(String s) {
        return (Visibility)Enum.valueOf(Visibility.class, s);
    }

    public static Visibility[] values() {
        return (Visibility[])Visibility.$VALUES.clone();
    }
}

