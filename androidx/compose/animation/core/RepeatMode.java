package androidx.compose.animation.core;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/RepeatMode;", "", "(Ljava/lang/String;I)V", "Restart", "Reverse", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class RepeatMode extends Enum {
    private static final RepeatMode[] $VALUES;
    public static final enum RepeatMode Restart;
    public static final enum RepeatMode Reverse;

    private static final RepeatMode[] $values() [...] // Inlined contents

    static {
        RepeatMode.Restart = new RepeatMode("Restart", 0);
        RepeatMode.Reverse = new RepeatMode("Reverse", 1);
        RepeatMode.$VALUES = new RepeatMode[]{RepeatMode.Restart, RepeatMode.Reverse};
    }

    private RepeatMode(String s, int v) {
        super(s, v);
    }

    public static RepeatMode valueOf(String s) {
        return (RepeatMode)Enum.valueOf(RepeatMode.class, s);
    }

    public static RepeatMode[] values() {
        return (RepeatMode[])RepeatMode.$VALUES.clone();
    }
}

