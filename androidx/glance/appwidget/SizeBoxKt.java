package androidx.glance.appwidget;

import U7.a;
import U7.p;
import android.os.Build.VERSION;
import android.os.Bundle;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.m;
import g0.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class SizeBoxKt {
    public static final void ForEachSize-eVKgIn8(B0 b00, long v, p p0, o o0, int v1) {
        Collection collection2;
        List list0;
        Collection collection0;
        o o1 = ((s)o0).startRestartGroup(1526030150);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(b00) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            goto label_65;
        }
        if(b00 instanceof A0) {
            ((s)o1).startReplaceableGroup(0xBA0D31FC);
            ((s)o1).endReplaceableGroup();
            collection0 = f0.listOf(q.box-impl(v));
            goto label_57;
        }
        boolean z1 = false;
        if(b00 instanceof y0) {
            z1 = true;
            ((s)o1).startReplaceableGroup(0xBA0D3894);
            if(Build.VERSION.SDK_INT >= 0x1F) {
                ((s)o1).startReplaceableGroup(-2019914396);
                Bundle bundle0 = (Bundle)((s)o1).consume(v.getLocalAppWidgetOptions());
                ((s)o1).startReplaceableGroup(0xBA0D4598);
                boolean z = ((s)o1).changed(v);
                Object object0 = ((s)o1).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new a(v) {
                        final long $minSize;

                        {
                            this.$minSize = v;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return q.box-impl(this.invoke-MYxV2XQ());
                        }

                        public final long invoke-MYxV2XQ() {
                            return this.$minSize;
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                ((s)o1).endReplaceableGroup();
                list0 = AppWidgetUtilsKt.extractAllSizes(bundle0, ((a)object0));
            }
            else {
                ((s)o1).startReplaceableGroup(-2019826759);
                Collection collection1 = AppWidgetUtilsKt.extractOrientationSizes(((Bundle)((s)o1).consume(v.getLocalAppWidgetOptions())));
                if(collection1.isEmpty()) {
                    collection1 = f0.listOf(q.box-impl(v));
                }
                list0 = (List)collection1;
            }
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
            collection0 = list0;
        }
        else if(b00 instanceof z0) {
            z1 = true;
            ((s)o1).startReplaceableGroup(-2019661188);
            if(Build.VERSION.SDK_INT >= 0x1F) {
                collection2 = ((z0)b00).getSizes();
            }
            else {
                long v3 = ((q)AppWidgetUtilsKt.sortedBySize(((z0)b00).getSizes()).get(0)).unbox-impl();
                Iterable iterable0 = AppWidgetUtilsKt.extractOrientationSizes(((Bundle)((s)o1).consume(v.getLocalAppWidgetOptions())));
                List list1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object1: iterable0) {
                    q q0 = AppWidgetUtilsKt.findBestSize-itqla9I(((q)object1).unbox-impl(), ((z0)b00).getSizes());
                    list1.add(q.box-impl((q0 == null ? v3 : q0.unbox-impl())));
                }
                if(list1.isEmpty()) {
                    list1 = h0.listOf(new q[]{q.box-impl(v3), q.box-impl(v3)});
                }
                collection2 = list1;
            }
            ((s)o1).endReplaceableGroup();
            collection0 = collection2;
        }
        if(z1) {
        label_57:
            Iterable iterable1 = s0.distinct(collection0);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object2: iterable1) {
                SizeBoxKt.SizeBox-IbIYxLY(((q)object2).unbox-impl(), b00, p0, o1, v2 << 3 & 0x70 | v2 & 0x380);
                arrayList0.add(L.INSTANCE);
            }
        label_65:
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new p(b00, v, p0, v1) {
                    final int $$changed;
                    final p $content;
                    final long $minSize;
                    final B0 $sizeMode;

                    {
                        this.$sizeMode = b00;
                        this.$minSize = v;
                        this.$content = p0;
                        this.$$changed = v1;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        SizeBoxKt.ForEachSize-eVKgIn8(this.$sizeMode, this.$minSize, this.$content, o0, this.$$changed | 1);
                    }
                });
            }
            return;
        }
        ((s)o1).startReplaceableGroup(0xBA0B966D);
        ((s)o1).endReplaceableGroup();
        throw new NoWhenBranchMatchedException();
    }

    public static final void SizeBox-IbIYxLY(long v, B0 b00, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xFCC93999);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(b00) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(new a1[]{m.getLocalSize().provides(q.box-impl(v))}, b.composableLambda(o1, -1209815847, true, new p(p0, v, b00) {
                final p $content;
                final long $size;
                final B0 $sizeMode;

                {
                    this.$content = p0;
                    this.$size = v;
                    this.$sizeMode = b00;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1 sizeBoxKt$SizeBox$1$10 = androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1.INSTANCE;
                    long v1 = this.$size;
                    B0 b00 = this.$sizeMode;
                    p p0 = this.$content;
                    ((s)o0).startReplaceableGroup(0x227C4E56);
                    ((s)o0).startReplaceableGroup(0xDF52C09C);
                    if(!(((s)o0).getApplier() instanceof androidx.glance.b)) {
                        k.invalidApplier();
                    }
                    ((s)o0).startNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(sizeBoxKt$SizeBox$1$10);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    Updater.set-impl(o1, q.box-impl(v1), androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.1.INSTANCE);
                    Updater.set-impl(o1, b00, androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.2.INSTANCE);
                    p0.invoke(((s)o0), 0);
                    ((s)o0).endNode();
                    ((s)o0).endReplaceableGroup();
                    ((s)o0).endReplaceableGroup();

                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
                    final class androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1 extends FunctionReferenceImpl implements a {
                        public static final androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1 INSTANCE;

                        static {
                            androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1.INSTANCE = new androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1();
                        }

                        public androidx.glance.appwidget.SizeBoxKt.SizeBox.1.1() {
                            super(0, J.class, "<init>", "<init>()V", 0);
                        }

                        public final J invoke() {
                            return new J();
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    }


                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/J;", "Lg0/q;", "it", "Lkotlin/L;", "invoke-6HolHcs", "(Landroidx/glance/appwidget/J;J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.1 extends Lambda implements p {
                        public static final androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.1 INSTANCE;

                        static {
                            androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.1.INSTANCE = new androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.1();
                        }

                        public androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.1() {
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke-6HolHcs(((J)object0), ((q)object1).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-6HolHcs(J j0, long v) {
                            j0.setSize-EaSLcWc(v);
                        }
                    }


                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/J;", "Landroidx/glance/appwidget/B0;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/J;Landroidx/glance/appwidget/B0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.2 extends Lambda implements p {
                        public static final androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.2 INSTANCE;

                        static {
                            androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.2.INSTANCE = new androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.2();
                        }

                        public androidx.glance.appwidget.SizeBoxKt.SizeBox.1.2.2() {
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((J)object0), ((B0)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke(J j0, B0 b00) {
                            j0.setSizeMode(b00);
                        }
                    }

                }
            }), o1, 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, b00, p0, v1) {
                final int $$changed;
                final p $content;
                final long $size;
                final B0 $sizeMode;

                {
                    this.$size = v;
                    this.$sizeMode = b00;
                    this.$content = p0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SizeBoxKt.SizeBox-IbIYxLY(this.$size, this.$sizeMode, this.$content, o0, this.$$changed | 1);
                }
            });
        }
    }
}

