package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class UnsignedType extends Enum {
    private static final UnsignedType[] $VALUES;
    public static final enum UnsignedType UBYTE;
    public static final enum UnsignedType UINT;
    public static final enum UnsignedType ULONG;
    public static final enum UnsignedType USHORT;
    private final c arrayClassId;
    private final c classId;
    private final i typeName;

    private static final UnsignedType[] $values() [...] // Inlined contents

    static {
        c c0 = c.fromString("kotlin/UByte", false);
        if(c0 == null) {
            NullPointerException nullPointerException0 = new NullPointerException("fromString(\"kotlin/UByte\") must not be null");
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        UnsignedType.UBYTE = new UnsignedType("UBYTE", 0, c0);
        c c1 = c.fromString("kotlin/UShort", false);
        if(c1 == null) {
            NullPointerException nullPointerException1 = new NullPointerException("fromString(\"kotlin/UShort\") must not be null");
            A.b(A.class.getName(), nullPointerException1);
            throw nullPointerException1;
        }
        UnsignedType.USHORT = new UnsignedType("USHORT", 1, c1);
        c c2 = c.fromString("kotlin/UInt", false);
        if(c2 == null) {
            NullPointerException nullPointerException2 = new NullPointerException("fromString(\"kotlin/UInt\") must not be null");
            A.b(A.class.getName(), nullPointerException2);
            throw nullPointerException2;
        }
        UnsignedType.UINT = new UnsignedType("UINT", 2, c2);
        c c3 = c.fromString("kotlin/ULong", false);
        if(c3 == null) {
            NullPointerException nullPointerException3 = new NullPointerException("fromString(\"kotlin/ULong\") must not be null");
            A.b(A.class.getName(), nullPointerException3);
            throw nullPointerException3;
        }
        UnsignedType.ULONG = new UnsignedType("ULONG", 3, c3);
        UnsignedType.$VALUES = new UnsignedType[]{UnsignedType.UBYTE, UnsignedType.USHORT, UnsignedType.UINT, UnsignedType.ULONG};
    }

    private UnsignedType(String s, int v, c c0) {
        super(s, v);
        this.classId = c0;
        i i0 = c0.getShortClassName();
        A.checkNotNullExpressionValue(i0, "classId.shortClassName");
        this.typeName = i0;
        this.arrayClassId = new c(c0.getPackageFqName(), i.identifier((i0.asString() + "Array")));
    }

    public final c getArrayClassId() {
        return this.arrayClassId;
    }

    public final c getClassId() {
        return this.classId;
    }

    public final i getTypeName() {
        return this.typeName;
    }

    public static UnsignedType valueOf(String s) {
        return (UnsignedType)Enum.valueOf(UnsignedType.class, s);
    }

    public static UnsignedType[] values() {
        return (UnsignedType[])UnsignedType.$VALUES.clone();
    }
}

