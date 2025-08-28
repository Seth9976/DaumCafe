package androidx.compose.animation.core;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/AnimationEndReason;", "", "(Ljava/lang/String;I)V", "BoundReached", "Finished", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class AnimationEndReason extends Enum {
    private static final AnimationEndReason[] $VALUES;
    public static final enum AnimationEndReason BoundReached;
    public static final enum AnimationEndReason Finished;

    private static final AnimationEndReason[] $values() [...] // Inlined contents

    static {
        AnimationEndReason.BoundReached = new AnimationEndReason("BoundReached", 0);
        AnimationEndReason.Finished = new AnimationEndReason("Finished", 1);
        AnimationEndReason.$VALUES = new AnimationEndReason[]{AnimationEndReason.BoundReached, AnimationEndReason.Finished};
    }

    private AnimationEndReason(String s, int v) {
        super(s, v);
    }

    public static AnimationEndReason valueOf(String s) {
        return (AnimationEndReason)Enum.valueOf(AnimationEndReason.class, s);
    }

    public static AnimationEndReason[] values() {
        return (AnimationEndReason[])AnimationEndReason.$VALUES.clone();
    }
}

