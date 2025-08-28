package androidx.glance.appwidget;

import U7.a;
import U7.p;
import android.widget.RemoteViews;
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
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class AndroidRemoteViewsKt {
    public static final void AndroidRemoteViews(RemoteViews remoteViews0, int v, y y0, p p0, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xAD3E8F88);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(remoteViews0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(y0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(p0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v2 & 4) != 0) {
                y0 = y.Companion;
            }
            androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2 androidRemoteViewsKt$AndroidRemoteViews$20 = androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2.INSTANCE;
            ((s)o1).startReplaceableGroup(0x227C4E56);
            ((s)o1).startReplaceableGroup(0xDF52C09C);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(androidRemoteViewsKt$AndroidRemoteViews$20);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, remoteViews0, androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.1.INSTANCE);
            androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2 androidRemoteViewsKt$AndroidRemoteViews$3$20 = androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2.INSTANCE;
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v)) {
                ((s)o2).updateRememberedValue(v);
                ((s)o2).apply(v, androidRemoteViewsKt$AndroidRemoteViews$3$20);
            }
            Updater.set-impl(((s)o2), y0, androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.3.INSTANCE);
            p0.invoke(((s)o1), ((int)((v3 >> 3 & 0x380) >> 6 & 14)));
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(remoteViews0, v, y0, p0, v1, v2) {
                final int $$changed;
                final int $$default;
                final int $containerViewId;
                final p $content;
                final y $modifier;
                final RemoteViews $remoteViews;

                {
                    this.$remoteViews = remoteViews0;
                    this.$containerViewId = v;
                    this.$modifier = y0;
                    this.$content = p0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidRemoteViewsKt.AndroidRemoteViews(this.$remoteViews, this.$containerViewId, this.$modifier, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2 INSTANCE;

            static {
                androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2.INSTANCE = new androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2();
            }

            public androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.2() {
                super(0, D.class, "<init>", "<init>()V", 0);
            }

            public final D invoke() {
                return new D();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/D;", "Landroid/widget/RemoteViews;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/D;Landroid/widget/RemoteViews;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.1 INSTANCE;

            static {
                androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.1.INSTANCE = new androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.1();
            }

            public androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((D)object0), ((RemoteViews)object1));
                return L.INSTANCE;
            }

            public final void invoke(D d0, RemoteViews remoteViews0) {
                d0.setRemoteViews(remoteViews0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/D;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/D;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2 INSTANCE;

            static {
                androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2.INSTANCE = new androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2();
            }

            public androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((D)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(D d0, int v) {
                d0.setContainerViewId(v);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/D;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/D;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.3 extends Lambda implements p {
            public static final androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.3 INSTANCE;

            static {
                androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.3.INSTANCE = new androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.3();
            }

            public androidx.glance.appwidget.AndroidRemoteViewsKt.AndroidRemoteViews.3.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((D)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(D d0, y y0) {
                d0.setModifier(y0);
            }
        }

    }

    public static final void AndroidRemoteViews(RemoteViews remoteViews0, y y0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xD96A2BFF);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(remoteViews0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                y0 = y.Companion;
            }
            AndroidRemoteViewsKt.AndroidRemoteViews(remoteViews0, -1, y0, u.INSTANCE.getLambda-1$glance_appwidget_release(), o1, v2 & 14 | 0xC30 | v2 << 3 & 0x380, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(remoteViews0, y0, v, v1) {
                final int $$changed;
                final int $$default;
                final y $modifier;
                final RemoteViews $remoteViews;

                {
                    this.$remoteViews = remoteViews0;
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
                    AndroidRemoteViewsKt.AndroidRemoteViews(this.$remoteViews, this.$modifier, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }
}

