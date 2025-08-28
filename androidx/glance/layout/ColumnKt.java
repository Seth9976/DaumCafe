package androidx.glance.layout;

import U7.a;
import U7.p;
import U7.q;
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

public abstract class ColumnKt {
    public static final void Column-K4GKKTE(y y0, int v, int v1, q q0, o o0, int v2, int v3) {
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x8FB5CF93);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(q0) ? 0x800 : 0x400);
        }
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v3 & 1) != 0) {
                y0 = y.Companion;
            }
            if((v3 & 2) != 0) {
                v = f.Companion.getTop-mnfRV0w();
            }
            if((v3 & 4) != 0) {
                v1 = f.Companion.getStart-PGIyAqw();
            }
            androidx.glance.layout.ColumnKt.Column.1 columnKt$Column$10 = androidx.glance.layout.ColumnKt.Column.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0x227C4E56);
            ((s)o1).startReplaceableGroup(0xDF52C09C);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(columnKt$Column$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, y0, androidx.glance.layout.ColumnKt.Column.2.1.INSTANCE);
            Updater.set-impl(o2, c.box-impl(v1), androidx.glance.layout.ColumnKt.Column.2.2.INSTANCE);
            Updater.set-impl(o2, e.box-impl(v), androidx.glance.layout.ColumnKt.Column.2.3.INSTANCE);
            q0.invoke(h.INSTANCE, ((s)o1), ((int)(v4 >> 6 & 0x70 | 6)));
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, v, v1, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final int $horizontalAlignment;
                final y $modifier;
                final int $verticalAlignment;

                {
                    this.$modifier = y0;
                    this.$verticalAlignment = v;
                    this.$horizontalAlignment = v1;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ColumnKt.Column-K4GKKTE(this.$modifier, this.$verticalAlignment, this.$horizontalAlignment, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.layout.ColumnKt.Column.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.layout.ColumnKt.Column.1 INSTANCE;

            static {
                androidx.glance.layout.ColumnKt.Column.1.INSTANCE = new androidx.glance.layout.ColumnKt.Column.1();
            }

            public androidx.glance.layout.ColumnKt.Column.1() {
                super(0, l.class, "<init>", "<init>()V", 0);
            }

            public final l invoke() {
                return new l();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/l;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/layout/l;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.ColumnKt.Column.2.1 extends Lambda implements p {
            public static final androidx.glance.layout.ColumnKt.Column.2.1 INSTANCE;

            static {
                androidx.glance.layout.ColumnKt.Column.2.1.INSTANCE = new androidx.glance.layout.ColumnKt.Column.2.1();
            }

            public androidx.glance.layout.ColumnKt.Column.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((l)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(l l0, y y0) {
                l0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/l;", "Landroidx/glance/layout/c;", "it", "Lkotlin/L;", "invoke-h_Kf0XE", "(Landroidx/glance/layout/l;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.ColumnKt.Column.2.2 extends Lambda implements p {
            public static final androidx.glance.layout.ColumnKt.Column.2.2 INSTANCE;

            static {
                androidx.glance.layout.ColumnKt.Column.2.2.INSTANCE = new androidx.glance.layout.ColumnKt.Column.2.2();
            }

            public androidx.glance.layout.ColumnKt.Column.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-h_Kf0XE(((l)object0), ((c)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-h_Kf0XE(l l0, int v) {
                l0.setHorizontalAlignment-uMT2-20(v);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/l;", "Landroidx/glance/layout/e;", "it", "Lkotlin/L;", "invoke-UKyfEZk", "(Landroidx/glance/layout/l;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.ColumnKt.Column.2.3 extends Lambda implements p {
            public static final androidx.glance.layout.ColumnKt.Column.2.3 INSTANCE;

            static {
                androidx.glance.layout.ColumnKt.Column.2.3.INSTANCE = new androidx.glance.layout.ColumnKt.Column.2.3();
            }

            public androidx.glance.layout.ColumnKt.Column.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-UKyfEZk(((l)object0), ((e)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-UKyfEZk(l l0, int v) {
                l0.setVerticalAlignment-Je2gTW8(v);
            }
        }

    }
}

