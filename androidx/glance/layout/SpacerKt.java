package androidx.glance.layout;

import U7.a;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.GlanceNodeKt.GlanceNode..inlined.ComposeNode.1;
import androidx.glance.b;
import androidx.glance.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class SpacerKt {
    public static final void Spacer(y y0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(1380468206);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                y0 = y.Companion;
            }
            androidx.glance.layout.SpacerKt.Spacer.1 spacerKt$Spacer$10 = androidx.glance.layout.SpacerKt.Spacer.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new GlanceNodeKt.GlanceNode..inlined.ComposeNode.1(spacerKt$Spacer$10));
            }
            else {
                ((s)o1).useNode();
            }
            Updater.set-impl(Updater.constructor-impl(((s)o1)), y0, androidx.glance.layout.SpacerKt.Spacer.2.1.INSTANCE);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, v, v1) {
                final int $$changed;
                final int $$default;
                final y $modifier;

                {
                    this.$modifier = y0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SpacerKt.Spacer(this.$modifier, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.layout.SpacerKt.Spacer.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.layout.SpacerKt.Spacer.1 INSTANCE;

            static {
                androidx.glance.layout.SpacerKt.Spacer.1.INSTANCE = new androidx.glance.layout.SpacerKt.Spacer.1();
            }

            public androidx.glance.layout.SpacerKt.Spacer.1() {
                super(0, n.class, "<init>", "<init>()V", 0);
            }

            public final n invoke() {
                return new n();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/n;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/layout/n;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.SpacerKt.Spacer.2.1 extends Lambda implements p {
            public static final androidx.glance.layout.SpacerKt.Spacer.2.1 INSTANCE;

            static {
                androidx.glance.layout.SpacerKt.Spacer.2.1.INSTANCE = new androidx.glance.layout.SpacerKt.Spacer.2.1();
            }

            public androidx.glance.layout.SpacerKt.Spacer.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((n)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(n n0, y y0) {
                n0.setModifier(y0);
            }
        }

    }
}

