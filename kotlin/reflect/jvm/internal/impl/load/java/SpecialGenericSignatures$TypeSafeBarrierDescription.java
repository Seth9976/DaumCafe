package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public class SpecialGenericSignatures.TypeSafeBarrierDescription extends Enum {
    static final class MAP_GET_OR_DEFAULT extends SpecialGenericSignatures.TypeSafeBarrierDescription {
        public MAP_GET_OR_DEFAULT(String s, int v) {
            super(s, v, null, null);
        }
    }

    private static final SpecialGenericSignatures.TypeSafeBarrierDescription[] $VALUES;
    public static final enum SpecialGenericSignatures.TypeSafeBarrierDescription FALSE;
    public static final enum SpecialGenericSignatures.TypeSafeBarrierDescription INDEX;
    public static final enum SpecialGenericSignatures.TypeSafeBarrierDescription MAP_GET_OR_DEFAULT;
    public static final enum SpecialGenericSignatures.TypeSafeBarrierDescription NULL;
    private final Object defaultValue;

    private static final SpecialGenericSignatures.TypeSafeBarrierDescription[] $values() [...] // Inlined contents

    static {
        SpecialGenericSignatures.TypeSafeBarrierDescription.NULL = new SpecialGenericSignatures.TypeSafeBarrierDescription("NULL", 0, null);
        SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX = new SpecialGenericSignatures.TypeSafeBarrierDescription("INDEX", 1, -1);
        SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE = new SpecialGenericSignatures.TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);
        SpecialGenericSignatures.TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT = new MAP_GET_OR_DEFAULT("MAP_GET_OR_DEFAULT", 3);
        SpecialGenericSignatures.TypeSafeBarrierDescription.$VALUES = new SpecialGenericSignatures.TypeSafeBarrierDescription[]{SpecialGenericSignatures.TypeSafeBarrierDescription.NULL, SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX, SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE, SpecialGenericSignatures.TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT};
    }

    private SpecialGenericSignatures.TypeSafeBarrierDescription(String s, int v, Object object0) {
        super(s, v);
        this.defaultValue = object0;
    }

    public SpecialGenericSignatures.TypeSafeBarrierDescription(String s, int v, Object object0, s s1) {
        this(s, v, object0);
    }

    public static SpecialGenericSignatures.TypeSafeBarrierDescription valueOf(String s) {
        return (SpecialGenericSignatures.TypeSafeBarrierDescription)Enum.valueOf(SpecialGenericSignatures.TypeSafeBarrierDescription.class, s);
    }

    public static SpecialGenericSignatures.TypeSafeBarrierDescription[] values() {
        return (SpecialGenericSignatures.TypeSafeBarrierDescription[])SpecialGenericSignatures.TypeSafeBarrierDescription.$VALUES.clone();
    }
}

