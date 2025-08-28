package androidx.annotation;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"androidx/annotation/InspectableProperty$ValueType", "", "Landroidx/annotation/InspectableProperty$ValueType;", "<init>", "(Ljava/lang/String;I)V", "NONE", "INFERRED", "INT_ENUM", "INT_FLAG", "COLOR", "GRAVITY", "RESOURCE_ID", "annotation"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class InspectableProperty.ValueType extends Enum {
    private static final a $ENTRIES;
    private static final InspectableProperty.ValueType[] $VALUES;
    public static final enum InspectableProperty.ValueType COLOR;
    public static final enum InspectableProperty.ValueType GRAVITY;
    public static final enum InspectableProperty.ValueType INFERRED;
    public static final enum InspectableProperty.ValueType INT_ENUM;
    public static final enum InspectableProperty.ValueType INT_FLAG;
    public static final enum InspectableProperty.ValueType NONE;
    public static final enum InspectableProperty.ValueType RESOURCE_ID;

    private static final InspectableProperty.ValueType[] $values() [...] // Inlined contents

    static {
        InspectableProperty.ValueType.NONE = new InspectableProperty.ValueType("NONE", 0);
        InspectableProperty.ValueType.INFERRED = new InspectableProperty.ValueType("INFERRED", 1);
        InspectableProperty.ValueType.INT_ENUM = new InspectableProperty.ValueType("INT_ENUM", 2);
        InspectableProperty.ValueType.INT_FLAG = new InspectableProperty.ValueType("INT_FLAG", 3);
        InspectableProperty.ValueType.COLOR = new InspectableProperty.ValueType("COLOR", 4);
        InspectableProperty.ValueType.GRAVITY = new InspectableProperty.ValueType("GRAVITY", 5);
        InspectableProperty.ValueType.RESOURCE_ID = new InspectableProperty.ValueType("RESOURCE_ID", 6);
        InspectableProperty.ValueType[] arr_inspectableProperty$ValueType = {InspectableProperty.ValueType.NONE, InspectableProperty.ValueType.INFERRED, InspectableProperty.ValueType.INT_ENUM, InspectableProperty.ValueType.INT_FLAG, InspectableProperty.ValueType.COLOR, InspectableProperty.ValueType.GRAVITY, InspectableProperty.ValueType.RESOURCE_ID};
        InspectableProperty.ValueType.$VALUES = arr_inspectableProperty$ValueType;
        A.checkNotNullParameter(arr_inspectableProperty$ValueType, "entries");
        InspectableProperty.ValueType.$ENTRIES = new EnumEntriesList(arr_inspectableProperty$ValueType);
    }

    private InspectableProperty.ValueType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return InspectableProperty.ValueType.$ENTRIES;
    }

    public static InspectableProperty.ValueType valueOf(String s) {
        return (InspectableProperty.ValueType)Enum.valueOf(InspectableProperty.ValueType.class, s);
    }

    public static InspectableProperty.ValueType[] values() {
        return (InspectableProperty.ValueType[])InspectableProperty.ValueType.$VALUES.clone();
    }
}

