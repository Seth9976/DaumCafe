package kotlin.reflect.jvm.internal.impl.builtins;

import U7.a;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PrimitiveType extends Enum {
    private static final PrimitiveType[] $VALUES;
    public static final enum PrimitiveType BOOLEAN;
    public static final enum PrimitiveType BYTE;
    public static final enum PrimitiveType CHAR;
    public static final o Companion;
    public static final enum PrimitiveType DOUBLE;
    public static final enum PrimitiveType FLOAT;
    public static final enum PrimitiveType INT;
    public static final enum PrimitiveType LONG;
    public static final Set NUMBER_TYPES;
    public static final enum PrimitiveType SHORT;
    private final l arrayTypeFqName$delegate;
    private final i arrayTypeName;
    private final l typeFqName$delegate;
    private final i typeName;

    private static final PrimitiveType[] $values() [...] // Inlined contents

    static {
        PrimitiveType.BOOLEAN = new PrimitiveType("BOOLEAN", 0, "Boolean");
        PrimitiveType.CHAR = new PrimitiveType("CHAR", 1, "Char");
        PrimitiveType.BYTE = new PrimitiveType("BYTE", 2, "Byte");
        PrimitiveType.SHORT = new PrimitiveType("SHORT", 3, "Short");
        PrimitiveType.INT = new PrimitiveType("INT", 4, "Int");
        PrimitiveType.FLOAT = new PrimitiveType("FLOAT", 5, "Float");
        PrimitiveType.LONG = new PrimitiveType("LONG", 6, "Long");
        PrimitiveType.DOUBLE = new PrimitiveType("DOUBLE", 7, "Double");
        PrimitiveType.$VALUES = new PrimitiveType[]{PrimitiveType.BOOLEAN, PrimitiveType.CHAR, PrimitiveType.BYTE, PrimitiveType.SHORT, PrimitiveType.INT, PrimitiveType.FLOAT, PrimitiveType.LONG, PrimitiveType.DOUBLE};
        PrimitiveType.Companion = new o(null);
        Object[] arr_object = {PrimitiveType.CHAR, PrimitiveType.BYTE, PrimitiveType.SHORT, PrimitiveType.INT, PrimitiveType.FLOAT, PrimitiveType.LONG, PrimitiveType.DOUBLE};
        A.checkNotNullParameter(arr_object, "elements");
        PrimitiveType.NUMBER_TYPES = b0.toSet(arr_object);
    }

    private PrimitiveType(String s, int v, String s1) {
        super(s, v);
        i i0 = i.identifier(s1);
        A.checkNotNullExpressionValue(i0, "identifier(typeName)");
        this.typeName = i0;
        i i1 = i.identifier((s1 + "Array"));
        A.checkNotNullExpressionValue(i1, "identifier(\"${typeName}Array\")");
        this.arrayTypeName = i1;
        kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType.typeFqName.2 primitiveType$typeFqName$20 = new a() {
            {
                PrimitiveType.this = primitiveType0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final d invoke() {
                d d0 = s.BUILT_INS_PACKAGE_FQ_NAME.child(PrimitiveType.this.getTypeName());
                A.checkNotNullExpressionValue(d0, "BUILT_INS_PACKAGE_FQ_NAME.child(this.typeName)");
                return d0;
            }
        };
        this.typeFqName$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, primitiveType$typeFqName$20);
        kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType.arrayTypeFqName.2 primitiveType$arrayTypeFqName$20 = new a() {
            {
                PrimitiveType.this = primitiveType0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final d invoke() {
                d d0 = s.BUILT_INS_PACKAGE_FQ_NAME.child(PrimitiveType.this.getArrayTypeName());
                A.checkNotNullExpressionValue(d0, "BUILT_INS_PACKAGE_FQ_NAME.child(arrayTypeName)");
                return d0;
            }
        };
        this.arrayTypeFqName$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, primitiveType$arrayTypeFqName$20);
    }

    public final d getArrayTypeFqName() {
        return (d)this.arrayTypeFqName$delegate.getValue();
    }

    public final i getArrayTypeName() {
        return this.arrayTypeName;
    }

    public final d getTypeFqName() {
        return (d)this.typeFqName$delegate.getValue();
    }

    public final i getTypeName() {
        return this.typeName;
    }

    public static PrimitiveType valueOf(String s) {
        return (PrimitiveType)Enum.valueOf(PrimitiveType.class, s);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[])PrimitiveType.$VALUES.clone();
    }
}

