package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;

public final class LazyScopeAdapter extends a {
    public final y a;

    public LazyScopeAdapter(U7.a a0) {
        A.checkNotNullParameter(a0, "getScope");
        this(null, a0, 1, null);
    }

    public LazyScopeAdapter(E e0, U7.a a0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(a0, "getScope");
        super();
        this.a = ((v)e0).createLazyValue(new U7.a() {
            final U7.a $getScope;

            {
                this.$getScope = a0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o invoke() {
                o o0 = (o)this.$getScope.invoke();
                return o0 instanceof a ? ((a)o0).getActualScope() : o0;
            }
        });
    }

    public LazyScopeAdapter(E e0, U7.a a0, int v, s s0) {
        if((v & 1) != 0) {
            e0 = v.NO_LOCKS;
            A.checkNotNullExpressionValue(e0, "NO_LOCKS");
        }
        this(e0, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.a
    public final o a() {
        return (o)this.a.invoke();
    }
}

