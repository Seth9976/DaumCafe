package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class UnsignedArrayType extends Enum {
    private static final UnsignedArrayType[] $VALUES;
    public static final enum UnsignedArrayType UBYTEARRAY;
    public static final enum UnsignedArrayType UINTARRAY;
    public static final enum UnsignedArrayType ULONGARRAY;
    public static final enum UnsignedArrayType USHORTARRAY;
    private final c classId;
    private final i typeName;

    private static final UnsignedArrayType[] $values() [...] // Inlined contents

    static {
        c c0 = c.fromString("kotlin/UByteArray", false);
        if(c0 == null) {
            NullPointerException nullPointerException0 = new NullPointerException("fromString(\"kotlin/UByteArray\") must not be null");
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        UnsignedArrayType.UBYTEARRAY = new UnsignedArrayType("UBYTEARRAY", 0, c0);
        c c1 = c.fromString("kotlin/UShortArray", false);
        if(c1 == null) {
            NullPointerException nullPointerException1 = new NullPointerException("fromString(\"kotlin/UShortArray\") must not be null");
            A.b(A.class.getName(), nullPointerException1);
            throw nullPointerException1;
        }
        UnsignedArrayType.USHORTARRAY = new UnsignedArrayType("USHORTARRAY", 1, c1);
        c c2 = c.fromString("kotlin/UIntArray", false);
        if(c2 == null) {
            NullPointerException nullPointerException2 = new NullPointerException("fromString(\"kotlin/UIntArray\") must not be null");
            A.b(A.class.getName(), nullPointerException2);
            throw nullPointerException2;
        }
        UnsignedArrayType.UINTARRAY = new UnsignedArrayType("UINTARRAY", 2, c2);
        c c3 = c.fromString("kotlin/ULongArray", false);
        if(c3 == null) {
            NullPointerException nullPointerException3 = new NullPointerException("fromString(\"kotlin/ULongArray\") must not be null");
            A.b(A.class.getName(), nullPointerException3);
            throw nullPointerException3;
        }
        UnsignedArrayType.ULONGARRAY = new UnsignedArrayType("ULONGARRAY", 3, c3);
        UnsignedArrayType.$VALUES = new UnsignedArrayType[]{UnsignedArrayType.UBYTEARRAY, UnsignedArrayType.USHORTARRAY, UnsignedArrayType.UINTARRAY, UnsignedArrayType.ULONGARRAY};
    }

    private UnsignedArrayType(String s, int v, c c0) {
        super(s, v);
        this.classId = c0;
        i i0 = c0.getShortClassName();
        A.checkNotNullExpressionValue(i0, "classId.shortClassName");
        this.typeName = i0;
    }

    public final i getTypeName() {
        return this.typeName;
    }

    public static UnsignedArrayType valueOf(String s) {
        return (UnsignedArrayType)Enum.valueOf(UnsignedArrayType.class, s);
    }

    public static UnsignedArrayType[] values() {
        return (UnsignedArrayType[])UnsignedArrayType.$VALUES.clone();
    }
}

