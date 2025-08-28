package androidx.compose.runtime;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/InvalidationResult;", "", "(Ljava/lang/String;I)V", "IGNORED", "SCHEDULED", "DEFERRED", "IMMINENT", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class InvalidationResult extends Enum {
    private static final InvalidationResult[] $VALUES;
    public static final enum InvalidationResult DEFERRED;
    public static final enum InvalidationResult IGNORED;
    public static final enum InvalidationResult IMMINENT;
    public static final enum InvalidationResult SCHEDULED;

    private static final InvalidationResult[] $values() [...] // Inlined contents

    static {
        InvalidationResult.IGNORED = new InvalidationResult("IGNORED", 0);
        InvalidationResult.SCHEDULED = new InvalidationResult("SCHEDULED", 1);
        InvalidationResult.DEFERRED = new InvalidationResult("DEFERRED", 2);
        InvalidationResult.IMMINENT = new InvalidationResult("IMMINENT", 3);
        InvalidationResult.$VALUES = new InvalidationResult[]{InvalidationResult.IGNORED, InvalidationResult.SCHEDULED, InvalidationResult.DEFERRED, InvalidationResult.IMMINENT};
    }

    private InvalidationResult(String s, int v) {
        super(s, v);
    }

    public static InvalidationResult valueOf(String s) {
        return (InvalidationResult)Enum.valueOf(InvalidationResult.class, s);
    }

    public static InvalidationResult[] values() {
        return (InvalidationResult[])InvalidationResult.$VALUES.clone();
    }
}

