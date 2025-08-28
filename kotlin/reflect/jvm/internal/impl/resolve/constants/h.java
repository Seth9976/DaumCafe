package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final b a(List list0, U u0, PrimitiveType primitiveType0) {
        Iterable iterable0 = s0.toList(list0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            g g0 = h.createConstantValue$default(this, object0, null, 2, null);
            if(g0 != null) {
                arrayList0.add(g0);
            }
        }
        if(u0 != null) {
            T t0 = u0.getBuiltIns().getPrimitiveArrayKotlinType(primitiveType0);
            A.checkNotNullExpressionValue(t0, "module.builtIns.getPrimi…KotlinType(componentType)");
            return new TypedArrayValue(arrayList0, t0);
        }
        return new b(arrayList0, new ConstantValueFactory.createArrayValue.1(primitiveType0));
    }

    public final b createArrayValue(List list0, L l0) {
        A.checkNotNullParameter(list0, "value");
        A.checkNotNullParameter(l0, "type");
        return new TypedArrayValue(list0, l0);
    }

    public final g createConstantValue(Object object0, U u0) {
        if(object0 instanceof Byte) {
            return new d(((Number)object0).byteValue());
        }
        if(object0 instanceof Short) {
            return new B(((Number)object0).shortValue());
        }
        if(object0 instanceof Integer) {
            return new o(((Number)object0).intValue());
        }
        if(object0 instanceof Long) {
            return new y(((Number)object0).longValue());
        }
        if(object0 instanceof Character) {
            return new e(((Character)object0).charValue());
        }
        if(object0 instanceof Float) {
            return new n(((Number)object0).floatValue());
        }
        if(object0 instanceof Double) {
            return new i(((Number)object0).doubleValue());
        }
        if(object0 instanceof Boolean) {
            return new c(((Boolean)object0).booleanValue());
        }
        if(object0 instanceof String) {
            return new C(((String)object0));
        }
        if(object0 instanceof byte[]) {
            return this.a(b0.toList(((byte[])object0)), u0, PrimitiveType.BYTE);
        }
        if(object0 instanceof short[]) {
            return this.a(b0.toList(((short[])object0)), u0, PrimitiveType.SHORT);
        }
        if(object0 instanceof int[]) {
            return this.a(b0.toList(((int[])object0)), u0, PrimitiveType.INT);
        }
        if(object0 instanceof long[]) {
            return this.a(b0.toList(((long[])object0)), u0, PrimitiveType.LONG);
        }
        if(object0 instanceof char[]) {
            return this.a(b0.toList(((char[])object0)), u0, PrimitiveType.CHAR);
        }
        if(object0 instanceof float[]) {
            return this.a(b0.toList(((float[])object0)), u0, PrimitiveType.FLOAT);
        }
        if(object0 instanceof double[]) {
            return this.a(b0.toList(((double[])object0)), u0, PrimitiveType.DOUBLE);
        }
        if(object0 instanceof boolean[]) {
            return this.a(b0.toList(((boolean[])object0)), u0, PrimitiveType.BOOLEAN);
        }
        return object0 == null ? new z() : null;
    }

    public static g createConstantValue$default(h h0, Object object0, U u0, int v, Object object1) {
        if((v & 2) != 0) {
            u0 = null;
        }
        return h0.createConstantValue(object0, u0);
    }
}

