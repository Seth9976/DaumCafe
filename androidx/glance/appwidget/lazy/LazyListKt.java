package androidx.glance.appwidget.lazy;

import U7.l;
import U7.p;
import U7.r;
import android.os.Bundle;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.layout.c;
import androidx.glance.layout.e;
import androidx.glance.layout.f;
import androidx.glance.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class LazyListKt {
    public static final long ReservedItemIdRangeEnd = 0xC000000000000000L;

    public static final void LazyColumn-EiNPFjs(y y0, int v, l l0, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(1060451148);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= ((v2 & 2) != 0 || !((s)o1).changed(v) ? 16 : 0x20);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(l0) ? 0x100 : 0x80);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 1) != 0) {
                    y0 = y.Companion;
                }
                if((v2 & 2) != 0) {
                    v = f.Companion.getStart-PGIyAqw();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1 lazyListKt$LazyColumn$10 = androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1.INSTANCE;
            f f0 = new f(v, e.Companion.getCenterVertically-mnfRV0w(), null);
            ArrayList arrayList0 = new ArrayList();
            l0.invoke(new LazyListKt.applyListScope.listScopeImpl.1(arrayList0));
            a a0 = b.composableLambdaInstance(0x6835FACB, true, new LazyListKt.applyListScope.1(arrayList0, f0));
            ((s)o1).startReplaceableGroup(0x227C4E56);
            ((s)o1).startReplaceableGroup(0xDF52C09C);
            if(!(((s)o1).getApplier() instanceof androidx.glance.b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(lazyListKt$LazyColumn$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, y0, androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.1.INSTANCE);
            Updater.set-impl(o2, c.box-impl(v), androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.2.INSTANCE);
            ((ComposableLambdaImpl)a0).invoke(((s)o1), 0);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, v, l0, v1, v2) {
                final int $$changed;
                final int $$default;
                final l $content;
                final int $horizontalAlignment;
                final y $modifier;

                {
                    this.$modifier = y0;
                    this.$horizontalAlignment = v;
                    this.$content = l0;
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
                    LazyListKt.LazyColumn-EiNPFjs(this.$modifier, this.$horizontalAlignment, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1 extends FunctionReferenceImpl implements U7.a {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.1() {
                super(0, androidx.glance.appwidget.lazy.a.class, "<init>", "<init>()V", 0);
            }

            public final androidx.glance.appwidget.lazy.a invoke() {
                return new androidx.glance.appwidget.lazy.a();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/lazy/a;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/lazy/a;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.1 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.1.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.1();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.appwidget.lazy.a)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.appwidget.lazy.a a0, y y0) {
                a0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/lazy/a;", "Landroidx/glance/layout/c;", "it", "Lkotlin/L;", "invoke-h_Kf0XE", "(Landroidx/glance/appwidget/lazy/a;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.2 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.2.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.2();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-h_Kf0XE(((androidx.glance.appwidget.lazy.a)object0), ((c)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-h_Kf0XE(androidx.glance.appwidget.lazy.a a0, int v) {
                a0.setHorizontalAlignment-uMT2-20(v);
            }
        }

    }

    public static final void LazyColumn-ca5uSD8(Bundle bundle0, y y0, int v, l l0, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x316601F6);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(bundle0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(l0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 2) != 0) {
                    y0 = y.Companion;
                }
                if((v2 & 4) != 0) {
                    v = f.Companion.getStart-PGIyAqw();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4 lazyListKt$LazyColumn$40 = androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4.INSTANCE;
            f f0 = new f(v, e.Companion.getCenterVertically-mnfRV0w(), null);
            ArrayList arrayList0 = new ArrayList();
            l0.invoke(new LazyListKt.applyListScope.listScopeImpl.1(arrayList0));
            a a0 = b.composableLambdaInstance(0x6835FACB, true, new LazyListKt.applyListScope.1(arrayList0, f0));
            ((s)o1).startReplaceableGroup(0x227C4E56);
            ((s)o1).startReplaceableGroup(0xDF52C09C);
            if(!(((s)o1).getApplier() instanceof androidx.glance.b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(lazyListKt$LazyColumn$40);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, y0, androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.1.INSTANCE);
            Updater.set-impl(o2, c.box-impl(v), androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.2.INSTANCE);
            Updater.set-impl(o2, bundle0, androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.3.INSTANCE);
            ((ComposableLambdaImpl)a0).invoke(((s)o1), 0);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(bundle0, y0, v, l0, v1, v2) {
                final int $$changed;
                final int $$default;
                final Bundle $activityOptions;
                final l $content;
                final int $horizontalAlignment;
                final y $modifier;

                {
                    this.$activityOptions = bundle0;
                    this.$modifier = y0;
                    this.$horizontalAlignment = v;
                    this.$content = l0;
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
                    LazyListKt.LazyColumn-ca5uSD8(this.$activityOptions, this.$modifier, this.$horizontalAlignment, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4 extends FunctionReferenceImpl implements U7.a {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.4() {
                super(0, androidx.glance.appwidget.lazy.a.class, "<init>", "<init>()V", 0);
            }

            public final androidx.glance.appwidget.lazy.a invoke() {
                return new androidx.glance.appwidget.lazy.a();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/lazy/a;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/lazy/a;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.1 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.1.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.1();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.appwidget.lazy.a)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.appwidget.lazy.a a0, y y0) {
                a0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/lazy/a;", "Landroidx/glance/layout/c;", "it", "Lkotlin/L;", "invoke-h_Kf0XE", "(Landroidx/glance/appwidget/lazy/a;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.2 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.2.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.2();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-h_Kf0XE(((androidx.glance.appwidget.lazy.a)object0), ((c)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-h_Kf0XE(androidx.glance.appwidget.lazy.a a0, int v) {
                a0.setHorizontalAlignment-uMT2-20(v);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/lazy/a;", "Landroid/os/Bundle;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/lazy/a;Landroid/os/Bundle;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.3 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.3 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.3.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.3();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.LazyColumn.5.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.appwidget.lazy.a)object0), ((Bundle)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.appwidget.lazy.a a0, Bundle bundle0) {
                a0.setActivityOptions(bundle0);
            }
        }

    }

    public static final void access$LazyListItem(long v, f f0, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x87DF2E9A);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(f0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startMovableGroup(0x4234D0B7, v);
            LazyListKt.LazyListItem.1 lazyListKt$LazyListItem$10 = LazyListKt.LazyListItem.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0x227C4E56);
            ((s)o1).startReplaceableGroup(0xDF52C09C);
            if(!(((s)o1).getApplier() instanceof androidx.glance.b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(lazyListKt$LazyListItem$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, v, LazyListKt.LazyListItem.2.1.INSTANCE);
            Updater.set-impl(o2, f0, LazyListKt.LazyListItem.2.2.INSTANCE);
            p0.invoke(((s)o1), ((int)((v2 & 0x380) >> 6 & 14)));
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endMovableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new LazyListKt.LazyListItem.3(v, f0, p0, v1));
        }
    }

    public static final void items(LazyListScope lazyListScope0, List list0, l l0, r r0) {
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(list0.size(), new l(l0, list0) {
            final l $itemId;
            final List $items;

            {
                this.$itemId = l0;
                this.$items = list0;
                super(1);
            }

            public final Long invoke(int v) {
                Object object0 = this.$items.get(v);
                return (Long)this.$itemId.invoke(object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(0x1FF045E, true, new r(r0, list0) {
            final r $itemContent;
            final List $items;

            {
                this.$itemContent = r0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((j)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(j j0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(j0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(j0, object0, o0, ((int)(v2 & 14)));
            }
        }));
    }

    public static final void items(LazyListScope lazyListScope0, Object[] arr_object, l l0, r r0) {
        androidx.glance.appwidget.lazy.LazyListKt.items.5 lazyListKt$items$50 = new l(l0, arr_object) {
            final l $itemId;
            final Object[] $items;

            {
                this.$itemId = l0;
                this.$items = arr_object;
                super(1);
            }

            public final Long invoke(int v) {
                return (Long)this.$itemId.invoke(this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        a a0 = b.composableLambdaInstance(663369809, true, new r(r0, arr_object) {
            final r $itemContent;
            final Object[] $items;

            {
                this.$itemContent = r0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((j)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(j j0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(j0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(j0, this.$items[v], o0, ((int)(v2 & 14)));
            }
        });
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(arr_object.length, lazyListKt$items$50, a0);
    }

    public static void items$default(LazyListScope lazyListScope0, List list0, l l0, r r0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = androidx.glance.appwidget.lazy.LazyListKt.items.1.INSTANCE;
        }
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(list0.size(), new androidx.glance.appwidget.lazy.LazyListKt.items.2(l0, list0), b.composableLambdaInstance(0x1FF045E, true, new androidx.glance.appwidget.lazy.LazyListKt.items.3(r0, list0)));

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.glance.appwidget.lazy.LazyListKt.items.1 extends Lambda implements l {
            public static final androidx.glance.appwidget.lazy.LazyListKt.items.1 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.items.1.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.items.1();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.items.1() {
                super(1);
            }

            public final Long invoke(Object object0) {
                return 0x8000000000000000L;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public static void items$default(LazyListScope lazyListScope0, Object[] arr_object, l l0, r r0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = androidx.glance.appwidget.lazy.LazyListKt.items.4.INSTANCE;
        }
        androidx.glance.appwidget.lazy.LazyListKt.items.5 lazyListKt$items$50 = new androidx.glance.appwidget.lazy.LazyListKt.items.5(l0, arr_object);
        a a0 = b.composableLambdaInstance(663369809, true, new androidx.glance.appwidget.lazy.LazyListKt.items.6(r0, arr_object));
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(arr_object.length, lazyListKt$items$50, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.glance.appwidget.lazy.LazyListKt.items.4 extends Lambda implements l {
            public static final androidx.glance.appwidget.lazy.LazyListKt.items.4 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.items.4.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.items.4();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.items.4() {
                super(1);
            }

            public final Long invoke(Object object0) {
                return 0x8000000000000000L;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public static final void itemsIndexed(LazyListScope lazyListScope0, List list0, p p0, U7.s s0) {
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(list0.size(), new l(p0, list0) {
            final p $itemId;
            final List $items;

            {
                this.$itemId = p0;
                this.$items = list0;
                super(1);
            }

            public final Long invoke(int v) {
                Object object0 = this.$items.get(v);
                return (Long)this.$itemId.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(-1405343893, true, new r(s0, list0) {
            final U7.s $itemContent;
            final List $items;

            {
                this.$itemContent = s0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((j)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(j j0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(j0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(j0, v, object0, o0, ((int)(v2 & 0x7E)));
            }
        }));
    }

    public static final void itemsIndexed(LazyListScope lazyListScope0, Object[] arr_object, p p0, U7.s s0) {
        androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.5 lazyListKt$itemsIndexed$50 = new l(p0, arr_object) {
            final p $itemId;
            final Object[] $items;

            {
                this.$itemId = p0;
                this.$items = arr_object;
                super(1);
            }

            public final Long invoke(int v) {
                return (Long)this.$itemId.invoke(v, this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        a a0 = b.composableLambdaInstance(-331010528, true, new r(s0, arr_object) {
            final U7.s $itemContent;
            final Object[] $items;

            {
                this.$itemContent = s0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((j)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(j j0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(j0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(j0, v, this.$items[v], o0, ((int)(v2 & 0x7E)));
            }
        });
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(arr_object.length, lazyListKt$itemsIndexed$50, a0);
    }

    public static void itemsIndexed$default(LazyListScope lazyListScope0, List list0, p p0, U7.s s0, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.1.INSTANCE;
        }
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(list0.size(), new androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.2(p0, list0), b.composableLambdaInstance(-1405343893, true, new androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.3(s0, list0)));

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.1 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.1.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.1();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.1() {
                super(2);
            }

            public final Long invoke(int v, Object object0) {
                return 0x8000000000000000L;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), object1);
            }
        }

    }

    public static void itemsIndexed$default(LazyListScope lazyListScope0, Object[] arr_object, p p0, U7.s s0, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.4.INSTANCE;
        }
        androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.5 lazyListKt$itemsIndexed$50 = new androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.5(p0, arr_object);
        a a0 = b.composableLambdaInstance(-331010528, true, new androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.6(s0, arr_object));
        ((LazyListKt.applyListScope.listScopeImpl.1)lazyListScope0).items(arr_object.length, lazyListKt$itemsIndexed$50, a0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.4 extends Lambda implements p {
            public static final androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.4 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.4.INSTANCE = new androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.4();
            }

            public androidx.glance.appwidget.lazy.LazyListKt.itemsIndexed.4() {
                super(2);
            }

            public final Long invoke(int v, Object object0) {
                return 0x8000000000000000L;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), object1);
            }
        }

    }
}

