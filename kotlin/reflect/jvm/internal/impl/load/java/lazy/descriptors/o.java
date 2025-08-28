package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import java.util.Collection;
import java.util.Set;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.utils.c;

public final class o extends c {
    public final f a;
    public final Set b;
    public final Lambda c;

    public o(f f0, Set set0, l l0) {
        this.a = f0;
        this.b = set0;
        this.c = (Lambda)l0;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public boolean beforeChildren(Object object0) {
        return this.beforeChildren(((f)object0));
    }

    public boolean beforeChildren(f f0) {
        A.checkNotNullParameter(f0, "current");
        if(f0 == this.a) {
            return true;
        }
        kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0 = f0.getStaticScope();
        A.checkNotNullExpressionValue(o0, "current.staticScope");
        if(o0 instanceof q) {
            Collection collection0 = (Collection)((l)this.c).invoke(o0);
            this.b.addAll(collection0);
            return false;
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public Object result() {
        return L.INSTANCE;
    }

    public void result() {
    }
}

