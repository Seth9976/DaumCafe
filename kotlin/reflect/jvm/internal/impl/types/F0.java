package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;

public final class f0 {
    public static final e0 Companion;
    public final f0 a;
    public final u0 b;
    public final List c;
    public final Map d;

    static {
        f0.Companion = new e0(null);
    }

    public f0(f0 f00, u0 u00, List list0, Map map0, s s0) {
        super();
        this.a = f00;
        this.b = u00;
        this.c = list0;
        this.d = map0;
    }

    public final List getArguments() {
        return this.c;
    }

    public final u0 getDescriptor() {
        return this.b;
    }

    public final E0 getReplacement(x0 x00) {
        A.checkNotNullParameter(x00, "constructor");
        h h0 = x00.getDeclarationDescriptor();
        return h0 instanceof v0 ? ((E0)this.d.get(h0)) : null;
    }

    public final boolean isRecursion(u0 u00) {
        A.checkNotNullParameter(u00, "descriptor");
        if(!A.areEqual(this.b, u00)) {
            return this.a == null ? false : this.a.isRecursion(u00);
        }
        return true;
    }
}

