package androidx.compose.runtime;

import U7.l;
import U7.p;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class Updater {
    public final o a;

    public Updater(o o0) {
        super();
        this.a = o0;
    }

    public static final Updater box-impl(o o0) {
        return new Updater(o0);
    }

    public static o constructor-impl(o o0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return Updater.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(o o0, Object object0) {
        return object0 instanceof Updater ? A.areEqual(o0, ((Updater)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(o o0, o o1) {
        return A.areEqual(o0, o1);
    }

    public static void getComposer$annotations() {
    }

    @Override
    public int hashCode() {
        return Updater.hashCode-impl(this.a);
    }

    public static int hashCode-impl(o o0) {
        return o0.hashCode();
    }

    public static final void init-impl(o o0, l l0) {
        if(((s)o0).getInserting()) {
            androidx.compose.runtime.Updater.init.1 updater$init$10 = new p(l0) {
                final l $block;

                {
                    this.$block = l0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(object0, ((L)object1));
                    return L.INSTANCE;
                }

                public final void invoke(Object object0, L l0) {
                    this.$block.invoke(object0);
                }
            };
            ((s)o0).apply(L.INSTANCE, updater$init$10);
        }
    }

    public static final void reconcile-impl(o o0, l l0) {
        androidx.compose.runtime.Updater.reconcile.1 updater$reconcile$10 = new p(l0) {
            final l $block;

            {
                this.$block = l0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(object0, ((L)object1));
                return L.INSTANCE;
            }

            public final void invoke(Object object0, L l0) {
                this.$block.invoke(object0);
            }
        };
        ((s)o0).apply(L.INSTANCE, updater$reconcile$10);
    }

    public static final void set-impl(o o0, int v, p p0) {
        if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
            z.w(v, ((s)o0), v, p0);
        }
    }

    public static final void set-impl(o o0, Object object0, p p0) {
        if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), object0)) {
            ((s)o0).updateRememberedValue(object0);
            ((s)o0).apply(object0, p0);
        }
    }

    @Override
    public String toString() {
        return "Updater(composer=" + this.a + ')';
    }

    public static String toString-impl(o o0) [...] // Inlined contents

    public final o unbox-impl() {
        return this.a;
    }

    public static final void update-impl(o o0, int v, p p0) {
        boolean z = ((s)o0).getInserting();
        if(z || !A.areEqual(((s)o0).rememberedValue(), v)) {
            ((s)o0).updateRememberedValue(v);
            if(!z) {
                ((s)o0).apply(v, p0);
            }
        }
    }

    public static final void update-impl(o o0, Object object0, p p0) {
        boolean z = ((s)o0).getInserting();
        if(z || !A.areEqual(((s)o0).rememberedValue(), object0)) {
            ((s)o0).updateRememberedValue(object0);
            if(!z) {
                ((s)o0).apply(object0, p0);
            }
        }
    }
}

