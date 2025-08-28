package androidx.glance.appwidget;

import U7.a;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.b;
import androidx.glance.n;
import java.util.Collection;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

public abstract class IgnoreResultKt {
    public static final void IgnoreResult(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x4AF006C4);
        if(v != 0 || !((s)o1).getSkipping()) {
            androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1 ignoreResultKt$IgnoreResult$10 = androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new a(ignoreResultKt$IgnoreResult$10) {
                    final a $factory;

                    {
                        this.$factory = a0;
                        super(0);
                    }

                    @Override  // U7.a
                    public final Object invoke() {
                        return this.$factory.invoke();
                    }
                });
            }
            else {
                ((s)o1).useNode();
            }
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;

                {
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    IgnoreResultKt.IgnoreResult(o0, this.$$changed | 1);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1 INSTANCE;

            static {
                androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1.INSTANCE = new androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1();
            }

            public androidx.glance.appwidget.IgnoreResultKt.IgnoreResult.1() {
                super(0, G.class, "<init>", "<init>()V", 0);
            }

            public final G invoke() {
                return new G();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final boolean shouldIgnoreResult(n n0) {
        if(n0 instanceof G) {
            return true;
        }
        if(n0 instanceof androidx.glance.s) {
            Iterable iterable0 = ((androidx.glance.s)n0).getChildren();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(IgnoreResultKt.shouldIgnoreResult(((n)object0))) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return false;
    }
}

