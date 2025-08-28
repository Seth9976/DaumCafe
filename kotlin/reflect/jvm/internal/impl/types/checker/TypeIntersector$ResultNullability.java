package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.b0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class TypeIntersector.ResultNullability extends Enum {
    static final class ACCEPT_NULL extends TypeIntersector.ResultNullability {
        public ACCEPT_NULL(String s, int v) {
            super(s, v, null);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector.ResultNullability combine(U0 u00) {
            A.checkNotNullParameter(u00, "nextType");
            return this.getResultNullability(u00);
        }
    }

    static final class NOT_NULL extends TypeIntersector.ResultNullability {
        public NOT_NULL(String s, int v) {
            super(s, v, null);
        }

        public NOT_NULL combine(U0 u00) {
            A.checkNotNullParameter(u00, "nextType");
            return this;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector.ResultNullability combine(U0 u00) {
            return this.combine(u00);
        }
    }

    static final class START extends TypeIntersector.ResultNullability {
        public START(String s, int v) {
            super(s, v, null);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector.ResultNullability combine(U0 u00) {
            A.checkNotNullParameter(u00, "nextType");
            return this.getResultNullability(u00);
        }
    }

    static final class UNKNOWN extends TypeIntersector.ResultNullability {
        public UNKNOWN(String s, int v) {
            super(s, v, null);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector.ResultNullability combine(U0 u00) {
            A.checkNotNullParameter(u00, "nextType");
            TypeIntersector.ResultNullability typeIntersector$ResultNullability0 = this.getResultNullability(u00);
            return typeIntersector$ResultNullability0 == TypeIntersector.ResultNullability.ACCEPT_NULL ? this : typeIntersector$ResultNullability0;
        }
    }

    private static final TypeIntersector.ResultNullability[] $VALUES;
    public static final enum TypeIntersector.ResultNullability ACCEPT_NULL;
    public static final enum TypeIntersector.ResultNullability NOT_NULL;
    public static final enum TypeIntersector.ResultNullability START;
    public static final enum TypeIntersector.ResultNullability UNKNOWN;

    private static final TypeIntersector.ResultNullability[] $values() [...] // Inlined contents

    static {
        TypeIntersector.ResultNullability.START = new START("START", 0);
        TypeIntersector.ResultNullability.ACCEPT_NULL = new ACCEPT_NULL("ACCEPT_NULL", 1);
        TypeIntersector.ResultNullability.UNKNOWN = new UNKNOWN("UNKNOWN", 2);
        TypeIntersector.ResultNullability.NOT_NULL = new NOT_NULL("NOT_NULL", 3);
        TypeIntersector.ResultNullability.$VALUES = new TypeIntersector.ResultNullability[]{TypeIntersector.ResultNullability.START, TypeIntersector.ResultNullability.ACCEPT_NULL, TypeIntersector.ResultNullability.UNKNOWN, TypeIntersector.ResultNullability.NOT_NULL};
    }

    private TypeIntersector.ResultNullability(String s, int v) {
        super(s, v);
    }

    public TypeIntersector.ResultNullability(String s, int v, s s1) {
        this(s, v);
    }

    public abstract TypeIntersector.ResultNullability combine(U0 arg1);

    public final TypeIntersector.ResultNullability getResultNullability(U0 u00) {
        A.checkNotNullParameter(u00, "<this>");
        if(u00.isMarkedNullable()) {
            return TypeIntersector.ResultNullability.ACCEPT_NULL;
        }
        if(u00 instanceof kotlin.reflect.jvm.internal.impl.types.s && ((kotlin.reflect.jvm.internal.impl.types.s)u00).getOriginal() instanceof b0) {
            return TypeIntersector.ResultNullability.NOT_NULL;
        }
        if(u00 instanceof b0) {
            return TypeIntersector.ResultNullability.UNKNOWN;
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.s.INSTANCE.isSubtypeOfAny(u00) ? TypeIntersector.ResultNullability.NOT_NULL : TypeIntersector.ResultNullability.UNKNOWN;
    }

    public static TypeIntersector.ResultNullability valueOf(String s) {
        return (TypeIntersector.ResultNullability)Enum.valueOf(TypeIntersector.ResultNullability.class, s);
    }

    public static TypeIntersector.ResultNullability[] values() {
        return (TypeIntersector.ResultNullability[])TypeIntersector.ResultNullability.$VALUES.clone();
    }
}

