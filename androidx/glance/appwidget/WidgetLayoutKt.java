package androidx.glance.appwidget;

import U7.p;
import android.content.Context;
import android.os.Build.VERSION;
import androidx.glance.ImageKt;
import androidx.glance.appwidget.proto.LayoutProto.ContentScale;
import androidx.glance.appwidget.proto.LayoutProto.DimensionType;
import androidx.glance.appwidget.proto.LayoutProto.HorizontalAlignment;
import androidx.glance.appwidget.proto.LayoutProto.LayoutType;
import androidx.glance.appwidget.proto.LayoutProto.NodeIdentity;
import androidx.glance.appwidget.proto.LayoutProto.VerticalAlignment;
import androidx.glance.layout.b;
import androidx.glance.layout.c;
import androidx.glance.layout.j;
import androidx.glance.layout.k;
import androidx.glance.layout.l;
import androidx.glance.layout.m;
import androidx.glance.layout.w;
import androidx.glance.n;
import androidx.glance.q;
import androidx.glance.s;
import androidx.glance.text.a;
import androidx.glance.x;
import b1.o;
import f1.d;
import f1.e;
import f1.f;
import f1.h;
import f1.i;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;

public abstract class WidgetLayoutKt {
    public static final LayoutProto.DimensionType a(i i0, Context context0) {
        if(Build.VERSION.SDK_INT >= 0x1F) {
            return N0.INSTANCE.toProto(i0);
        }
        i i1 = LayoutSelectionKt.resolveDimension(i0, context0);
        if(i1 instanceof d) {
            return LayoutProto.DimensionType.EXACT;
        }
        if(i1 instanceof h) {
            return LayoutProto.DimensionType.WRAP;
        }
        if(i1 instanceof f) {
            return LayoutProto.DimensionType.FILL;
        }
        if(!(i1 instanceof e)) {
            throw new IllegalStateException("After resolution, no other type should be present");
        }
        return LayoutProto.DimensionType.EXPAND;
    }

    public static final String access$layoutDatastoreKey(int v) {
        return "appWidgetLayout-" + v;
    }

    public static final LayoutProto.VerticalAlignment b(int v) {
        androidx.glance.layout.d d0 = androidx.glance.layout.e.Companion;
        if(androidx.glance.layout.e.equals-impl0(v, d0.getTop-mnfRV0w())) {
            return LayoutProto.VerticalAlignment.TOP;
        }
        if(androidx.glance.layout.e.equals-impl0(v, d0.getCenterVertically-mnfRV0w())) {
            return LayoutProto.VerticalAlignment.CENTER_VERTICALLY;
        }
        if(!androidx.glance.layout.e.equals-impl0(v, d0.getBottom-mnfRV0w())) {
            throw new IllegalStateException(("unknown vertical alignment " + androidx.glance.layout.e.toString-impl(v)).toString());
        }
        return LayoutProto.VerticalAlignment.BOTTOM;
    }

    public static final LayoutProto.HorizontalAlignment c(int v) {
        b b0 = c.Companion;
        if(c.equals-impl0(v, b0.getStart-PGIyAqw())) {
            return LayoutProto.HorizontalAlignment.START;
        }
        if(c.equals-impl0(v, b0.getCenterHorizontally-PGIyAqw())) {
            return LayoutProto.HorizontalAlignment.CENTER_HORIZONTALLY;
        }
        if(!c.equals-impl0(v, b0.getEnd-PGIyAqw())) {
            throw new IllegalStateException(("unknown horizontal alignment " + c.toString-impl(v)).toString());
        }
        return LayoutProto.HorizontalAlignment.END;
    }

    public static final o createNode(Context context0, n n0) {
        LayoutProto.ContentScale layoutProto$ContentScale0;
        i i1;
        i i0;
        LayoutProto.LayoutType layoutProto$LayoutType0;
        b1.n n1 = o.newBuilder();
        if(n0 instanceof k) {
            layoutProto$LayoutType0 = LayoutProto.LayoutType.BOX;
        }
        else {
            if(n0 instanceof androidx.glance.o) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.BUTTON;
                goto label_63;
            }
            if(n0 instanceof m) {
                if(RadioButtonKt.isSelectableGroup(n0.getModifier())) {
                    layoutProto$LayoutType0 = LayoutProto.LayoutType.RADIO_ROW;
                    goto label_63;
                }
                layoutProto$LayoutType0 = LayoutProto.LayoutType.ROW;
                goto label_63;
            }
            if(n0 instanceof l) {
                if(RadioButtonKt.isSelectableGroup(n0.getModifier())) {
                    layoutProto$LayoutType0 = LayoutProto.LayoutType.RADIO_COLUMN;
                    goto label_63;
                }
                layoutProto$LayoutType0 = LayoutProto.LayoutType.COLUMN;
                goto label_63;
            }
            if(n0 instanceof a) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.TEXT;
                goto label_63;
            }
            if(n0 instanceof androidx.glance.appwidget.lazy.c) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.LIST_ITEM;
                goto label_63;
            }
            if(n0 instanceof androidx.glance.appwidget.lazy.a) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.LAZY_COLUMN;
                goto label_63;
            }
            if(n0 instanceof D) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.ANDROID_REMOTE_VIEWS;
                goto label_63;
            }
            if(n0 instanceof E) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.CHECK_BOX;
                goto label_63;
            }
            if(n0 instanceof androidx.glance.layout.n) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.SPACER;
                goto label_63;
            }
            if(n0 instanceof K) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.SWITCH;
                goto label_63;
            }
            if(n0 instanceof q) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.IMAGE;
                goto label_63;
            }
            if(n0 instanceof H) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.LINEAR_PROGRESS_INDICATOR;
                goto label_63;
            }
            if(n0 instanceof F) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.CIRCULAR_PROGRESS_INDICATOR;
                goto label_63;
            }
            if(n0 instanceof androidx.glance.appwidget.lazy.d) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.LAZY_VERTICAL_GRID;
                goto label_63;
            }
            if(n0 instanceof androidx.glance.appwidget.lazy.f) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.LIST_ITEM;
                goto label_63;
            }
            if(n0 instanceof s0) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.REMOTE_VIEWS_ROOT;
                goto label_63;
            }
            if(n0 instanceof I) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.RADIO_BUTTON;
            }
            else if(n0 instanceof J) {
                layoutProto$LayoutType0 = LayoutProto.LayoutType.SIZE_BOX;
            }
            else {
                throw new IllegalArgumentException("Unknown element type " + n0.getClass().getCanonicalName());
            }
        }
    label_63:
        n1.setType(layoutProto$LayoutType0);
        w w0 = (w)n0.getModifier().foldIn(null, WidgetLayoutKt.special..inlined.findModifier.1.INSTANCE);
        if(w0 == null) {
            i0 = h.INSTANCE;
        }
        else {
            i0 = w0.getWidth();
            if(i0 == null) {
                i0 = h.INSTANCE;
            }
        }
        n1.setWidth(WidgetLayoutKt.a(i0, context0));
        androidx.glance.layout.o o0 = (androidx.glance.layout.o)n0.getModifier().foldIn(null, WidgetLayoutKt.special..inlined.findModifier.2.INSTANCE);
        if(o0 == null) {
            i1 = h.INSTANCE;
        }
        else {
            i1 = o0.getHeight();
            if(i1 == null) {
                i1 = h.INSTANCE;
            }
        }
        n1.setHeight(WidgetLayoutKt.a(i1, context0));
        boolean z = false;
        n1.setHasAction(n0.getModifier().foldIn(null, androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.1.INSTANCE) != null);
        if(n0.getModifier().foldIn(null, androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.2.INSTANCE) != null) {
            n1.setIdentity(LayoutProto.NodeIdentity.BACKGROUND_NODE);
        }
        if(n0 instanceof q) {
            int v = ((q)n0).getContentScale-Ae3V0ko();
            androidx.glance.layout.i i2 = j.Companion;
            if(j.equals-impl0(v, i2.getFit-Ae3V0ko())) {
                layoutProto$ContentScale0 = LayoutProto.ContentScale.FIT;
                goto label_95;
            }
            else if(j.equals-impl0(v, i2.getCrop-Ae3V0ko())) {
                layoutProto$ContentScale0 = LayoutProto.ContentScale.CROP;
                goto label_95;
            }
            else {
                if(!j.equals-impl0(v, i2.getFillBounds-Ae3V0ko())) {
                    throw new IllegalStateException(("Unknown content scale " + j.toString-impl(((q)n0).getContentScale-Ae3V0ko())).toString());
                }
                layoutProto$ContentScale0 = LayoutProto.ContentScale.FILL_BOUNDS;
            label_95:
                n1.setImageScale(layoutProto$ContentScale0);
                n1.setHasImageDescription(!ImageKt.isDecorative(((q)n0)));
                if(((q)n0).getColorFilterParams() != null) {
                    z = true;
                }
                n1.setHasImageColorFilter(z);
            }
        }
        else if(n0 instanceof l) {
            n1.setHorizontalAlignment(WidgetLayoutKt.c(((l)n0).getHorizontalAlignment-PGIyAqw()));
        }
        else if(n0 instanceof m) {
            n1.setVerticalAlignment(WidgetLayoutKt.b(((m)n0).getVerticalAlignment-mnfRV0w()));
        }
        else if(n0 instanceof k) {
            n1.setHorizontalAlignment(WidgetLayoutKt.c(((k)n0).getContentAlignment().getHorizontal-PGIyAqw()));
            n1.setVerticalAlignment(WidgetLayoutKt.b(((k)n0).getContentAlignment().getVertical-mnfRV0w()));
        }
        else if(n0 instanceof androidx.glance.appwidget.lazy.a) {
            n1.setHorizontalAlignment(WidgetLayoutKt.c(((androidx.glance.appwidget.lazy.a)n0).getHorizontalAlignment-PGIyAqw()));
        }
        if(n0 instanceof s && !(n0 instanceof androidx.glance.appwidget.lazy.b)) {
            Iterable iterable0 = ((s)n0).getChildren();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(WidgetLayoutKt.createNode(context0, ((n)object0)));
            }
            n1.addAllChildren(arrayList0);
        }
        return (o)n1.build();

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.1 INSTANCE;

            static {
                androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.1.INSTANCE = new androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.1();
            }

            public androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.1() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof a1.c ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.2 INSTANCE;

            static {
                androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.2.INSTANCE = new androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.2();
            }

            public androidx.glance.appwidget.WidgetLayoutKt.createNode.lambda.1..inlined.findModifier.2() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof androidx.glance.appwidget.d ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }

    }
}

