package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/json/ClassDiscriminatorMode;", "", "(Ljava/lang/String;I)V", "NONE", "ALL_JSON_OBJECTS", "POLYMORPHIC", "kotlinx-serialization-json"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ClassDiscriminatorMode extends Enum {
    private static final a $ENTRIES;
    private static final ClassDiscriminatorMode[] $VALUES;
    public static final enum ClassDiscriminatorMode ALL_JSON_OBJECTS;
    public static final enum ClassDiscriminatorMode NONE;
    public static final enum ClassDiscriminatorMode POLYMORPHIC;

    private static final ClassDiscriminatorMode[] $values() [...] // Inlined contents

    static {
        ClassDiscriminatorMode.NONE = new ClassDiscriminatorMode("NONE", 0);
        ClassDiscriminatorMode.ALL_JSON_OBJECTS = new ClassDiscriminatorMode("ALL_JSON_OBJECTS", 1);
        ClassDiscriminatorMode.POLYMORPHIC = new ClassDiscriminatorMode("POLYMORPHIC", 2);
        ClassDiscriminatorMode[] arr_classDiscriminatorMode = {ClassDiscriminatorMode.NONE, ClassDiscriminatorMode.ALL_JSON_OBJECTS, ClassDiscriminatorMode.POLYMORPHIC};
        ClassDiscriminatorMode.$VALUES = arr_classDiscriminatorMode;
        A.checkNotNullParameter(arr_classDiscriminatorMode, "entries");
        ClassDiscriminatorMode.$ENTRIES = new EnumEntriesList(arr_classDiscriminatorMode);
    }

    private ClassDiscriminatorMode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ClassDiscriminatorMode.$ENTRIES;
    }

    public static ClassDiscriminatorMode valueOf(String s) {
        return (ClassDiscriminatorMode)Enum.valueOf(ClassDiscriminatorMode.class, s);
    }

    public static ClassDiscriminatorMode[] values() {
        return (ClassDiscriminatorMode[])ClassDiscriminatorMode.$VALUES.clone();
    }
}

