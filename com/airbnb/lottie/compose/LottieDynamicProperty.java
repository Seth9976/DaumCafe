package com.airbnb.lottie.compose;

import U7.l;
import kotlin.jvm.internal.A;
import q2.e;
import x2.b;

public final class LottieDynamicProperty {
    public static final int $stable = 8;
    public final Object a;
    public final e b;
    public final l c;

    public LottieDynamicProperty(Object object0, e e0, l l0) {
        A.checkNotNullParameter(e0, "keyPath");
        A.checkNotNullParameter(l0, "callback");
        super();
        this.a = object0;
        this.b = e0;
        this.c = l0;
    }

    public LottieDynamicProperty(Object object0, e e0, Object object1) {
        A.checkNotNullParameter(e0, "keyPath");
        this(object0, e0, new l() {
            final Object $value;

            {
                this.$value = object0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }

            public final Object invoke(b b0) {
                A.checkNotNullParameter(b0, "it");
                return this.$value;
            }
        });
    }

    public final l getCallback$lottie_compose_release() {
        return this.c;
    }

    public final e getKeyPath$lottie_compose_release() {
        return this.b;
    }

    public final Object getProperty$lottie_compose_release() {
        return this.a;
    }
}

