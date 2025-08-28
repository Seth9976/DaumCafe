package androidx.lifecycle;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.reflect.d;
import n1.c;

public final class ViewModelLazy implements l {
    public final d b;
    public final a c;
    public final a d;
    public final a e;
    public D0 f;

    public ViewModelLazy(d d0, a a0, a a1) {
        A.checkNotNullParameter(d0, "viewModelClass");
        A.checkNotNullParameter(a0, "storeProducer");
        A.checkNotNullParameter(a1, "factoryProducer");
        this(d0, a0, a1, null, 8, null);
    }

    public ViewModelLazy(d d0, a a0, a a1, a a2) {
        A.checkNotNullParameter(d0, "viewModelClass");
        A.checkNotNullParameter(a0, "storeProducer");
        A.checkNotNullParameter(a1, "factoryProducer");
        A.checkNotNullParameter(a2, "extrasProducer");
        super();
        this.b = d0;
        this.c = a0;
        this.d = a1;
        this.e = a2;
    }

    public ViewModelLazy(d d0, a a0, a a1, a a2, int v, s s0) {
        if((v & 8) != 0) {
            a2 = androidx.lifecycle.ViewModelLazy.1.INSTANCE;
        }
        this(d0, a0, a1, a2);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/D0;", "VM", "Ln1/a;", "invoke", "()Ln1/a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.lifecycle.ViewModelLazy.1 extends Lambda implements a {
            public static final androidx.lifecycle.ViewModelLazy.1 INSTANCE;

            static {
                androidx.lifecycle.ViewModelLazy.1.INSTANCE = new androidx.lifecycle.ViewModelLazy.1();
            }

            public androidx.lifecycle.ViewModelLazy.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.a invoke() {
                return n1.a.INSTANCE;
            }
        }

    }

    public D0 getValue() {
        D0 d00 = this.f;
        if(d00 == null) {
            O0 o00 = (O0)this.c.invoke();
            J0 j00 = (J0)this.d.invoke();
            c c0 = (c)this.e.invoke();
            d00 = N0.Companion.create(o00, j00, c0).get(this.b);
            this.f = d00;
        }
        return d00;
    }

    @Override  // kotlin.l
    public Object getValue() {
        return this.getValue();
    }

    @Override  // kotlin.l
    public boolean isInitialized() {
        return this.f != null;
    }
}

