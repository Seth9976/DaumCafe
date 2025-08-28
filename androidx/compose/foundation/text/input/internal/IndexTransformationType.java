package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/IndexTransformationType;", "", "(Ljava/lang/String;I)V", "Untransformed", "Insertion", "Replacement", "Deletion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class IndexTransformationType extends Enum {
    private static final IndexTransformationType[] $VALUES;
    public static final enum IndexTransformationType Deletion;
    public static final enum IndexTransformationType Insertion;
    public static final enum IndexTransformationType Replacement;
    public static final enum IndexTransformationType Untransformed;

    private static final IndexTransformationType[] $values() [...] // Inlined contents

    static {
        IndexTransformationType.Untransformed = new IndexTransformationType("Untransformed", 0);
        IndexTransformationType.Insertion = new IndexTransformationType("Insertion", 1);
        IndexTransformationType.Replacement = new IndexTransformationType("Replacement", 2);
        IndexTransformationType.Deletion = new IndexTransformationType("Deletion", 3);
        IndexTransformationType.$VALUES = new IndexTransformationType[]{IndexTransformationType.Untransformed, IndexTransformationType.Insertion, IndexTransformationType.Replacement, IndexTransformationType.Deletion};
    }

    private IndexTransformationType(String s, int v) {
        super(s, v);
    }

    public static IndexTransformationType valueOf(String s) {
        return (IndexTransformationType)Enum.valueOf(IndexTransformationType.class, s);
    }

    public static IndexTransformationType[] values() {
        return (IndexTransformationType[])IndexTransformationType.$VALUES.clone();
    }
}

