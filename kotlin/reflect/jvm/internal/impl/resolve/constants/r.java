package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class r implements x0 {
    public static final q Companion;
    public final long a;
    public final U b;
    public final Set c;
    public final T d;
    public final l e;

    static {
        r.Companion = new q(null);
    }

    public r(long v, U u0, Set set0, s s0) {
        super();
        this.d = KotlinTypeFactory.integerLiteralType(m0.Companion.getEmpty(), this, false);
        this.e = n.lazy(new IntegerLiteralTypeConstructor.supertypes.2(this));
        this.a = v;
        this.b = u0;
        this.c = set0;
    }

    public static final U access$getModule$p(r r0) {
        return r0.b;
    }

    public static final T access$getType$p(r r0) {
        return r0.d;
    }

    public static final long access$getValue$p(r r0) {
        return r0.a;
    }

    public static final boolean access$isContainsOnlyUnsignedTypes(r r0) {
        Iterable iterable0 = A.getAllSignedLiteralTypes(r0.b);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(r0.c.contains(((L)object0))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public kotlin.reflect.jvm.internal.impl.builtins.n getBuiltIns() {
        return this.b.getBuiltIns();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public h getDeclarationDescriptor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public List getParameters() {
        return h0.emptyList();
    }

    public final Set getPossibleTypes() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public Collection getSupertypes() {
        return (List)this.e.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public boolean isDenotable() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public x0 refine(k k0) {
        kotlin.jvm.internal.A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }

    @Override
    public String toString() {
        return "IntegerLiteralType" + ("[" + s0.joinToString$default(this.c, ",", null, null, 0, null, IntegerLiteralTypeConstructor.valueToString.1.INSTANCE, 30, null) + ']');
    }
}

