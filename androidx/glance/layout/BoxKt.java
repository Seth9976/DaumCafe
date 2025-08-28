package androidx.glance.layout;

import U7.a;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.b;
import androidx.glance.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class BoxKt {
    public static final void Box(y y0, f f0, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x74C75949);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(f0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                y0 = y.Companion;
            }
            if((v1 & 2) != 0) {
                f0 = f.Companion.getTopStart();
            }
            androidx.glance.layout.BoxKt.Box.1 boxKt$Box$10 = androidx.glance.layout.BoxKt.Box.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0x227C4E56);
            ((s)o1).startReplaceableGroup(0xDF52C09C);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(boxKt$Box$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, y0, androidx.glance.layout.BoxKt.Box.2.1.INSTANCE);
            Updater.set-impl(o2, f0, androidx.glance.layout.BoxKt.Box.2.2.INSTANCE);
            p0.invoke(((s)o1), ((int)((v2 & 0x380) >> 6 & 14)));
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, f0, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final f $contentAlignment;
                final y $modifier;

                {
                    this.$modifier = y0;
                    this.$contentAlignment = f0;
                    this.$content = p0;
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
                    BoxKt.Box(this.$modifier, this.$contentAlignment, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.layout.BoxKt.Box.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.layout.BoxKt.Box.1 INSTANCE;

            static {
                androidx.glance.layout.BoxKt.Box.1.INSTANCE = new androidx.glance.layout.BoxKt.Box.1();
            }

            public androidx.glance.layout.BoxKt.Box.1() {
                super(0, androidx.glance.layout.k.class, "<init>", "<init>()V", 0);
            }

            public final androidx.glance.layout.k invoke() {
                return new androidx.glance.layout.k();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/k;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/layout/k;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.BoxKt.Box.2.1 extends Lambda implements p {
            public static final androidx.glance.layout.BoxKt.Box.2.1 INSTANCE;

            static {
                androidx.glance.layout.BoxKt.Box.2.1.INSTANCE = new androidx.glance.layout.BoxKt.Box.2.1();
            }

            public androidx.glance.layout.BoxKt.Box.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.layout.k)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.layout.k k0, y y0) {
                k0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/k;", "Landroidx/glance/layout/f;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/layout/k;Landroidx/glance/layout/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.BoxKt.Box.2.2 extends Lambda implements p {
            public static final androidx.glance.layout.BoxKt.Box.2.2 INSTANCE;

            static {
                androidx.glance.layout.BoxKt.Box.2.2.INSTANCE = new androidx.glance.layout.BoxKt.Box.2.2();
            }

            public androidx.glance.layout.BoxKt.Box.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.layout.k)object0), ((f)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.layout.k k0, f f0) {
                k0.setContentAlignment(f0);
            }
        }

    }
}

