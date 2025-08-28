package androidx.glance.appwidget;

import U7.p;
import Z7.B;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.glance.layout.c;
import androidx.glance.layout.o;
import androidx.glance.layout.w;
import androidx.glance.x;
import androidx.glance.y;
import f1.d;
import f1.e;
import f1.f;
import f1.g;
import f1.h;
import f1.i;
import g0.j;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

public abstract class LayoutSelectionKt {
    public static final Map a;
    public static final int b;
    public static final int c;

    static {
        LayoutSelectionKt.a = G0.mapOf(new Pair[]{t.to(LayoutType.Text, i0.glance_text), t.to(LayoutType.List, i0.glance_list), t.to(LayoutType.CheckBox, i0.glance_check_box), t.to(LayoutType.CheckBoxBackport, i0.glance_check_box_backport), t.to(LayoutType.Button, i0.glance_button), t.to(LayoutType.Swtch, i0.glance_swtch), t.to(LayoutType.SwtchBackport, i0.glance_swtch_backport), t.to(LayoutType.Frame, i0.glance_frame), t.to(LayoutType.ImageCrop, i0.glance_image_crop), t.to(LayoutType.ImageCropDecorative, i0.glance_image_crop_decorative), t.to(LayoutType.ImageFit, i0.glance_image_fit), t.to(LayoutType.ImageFitDecorative, i0.glance_image_fit_decorative), t.to(LayoutType.ImageFillBounds, i0.glance_image_fill_bounds), t.to(LayoutType.ImageFillBoundsDecorative, i0.glance_image_fill_bounds_decorative), t.to(LayoutType.LinearProgressIndicator, i0.glance_linear_progress_indicator), t.to(LayoutType.CircularProgressIndicator, i0.glance_circular_progress_indicator), t.to(LayoutType.VerticalGridOneColumn, i0.glance_vertical_grid_one_column), t.to(LayoutType.VerticalGridTwoColumns, i0.glance_vertical_grid_two_columns), t.to(LayoutType.VerticalGridThreeColumns, i0.glance_vertical_grid_three_columns), t.to(LayoutType.VerticalGridFourColumns, i0.glance_vertical_grid_four_columns), t.to(LayoutType.VerticalGridFiveColumns, i0.glance_vertical_grid_five_columns), t.to(LayoutType.VerticalGridAutoFit, i0.glance_vertical_grid_auto_fit), t.to(LayoutType.RadioButton, i0.glance_radio_button), t.to(LayoutType.RadioButtonBackport, i0.glance_radio_button_backport)});
        int v = O.getGeneratedRootLayoutShifts().size();
        LayoutSelectionKt.b = v;
        LayoutSelectionKt.c = Build.VERSION.SDK_INT < 0x1F ? O.getRootAliasCount() / v : O.getRootAliasCount();
    }

    public static final a0 a(RemoteViews remoteViews0, J0 j00, int v, y y0) {
        i i1;
        i i0;
        int v1 = j00.getItemPosition();
        Integer integer0 = null;
        w w0 = (w)y0.foldIn(null, LayoutSelectionKt.insertViewInternal..inlined.findModifier.1.INSTANCE);
        if(w0 == null) {
            i0 = h.INSTANCE;
        }
        else {
            i0 = w0.getWidth();
            if(i0 == null) {
                i0 = h.INSTANCE;
            }
        }
        o o0 = (o)y0.foldIn(null, LayoutSelectionKt.insertViewInternal..inlined.findModifier.2.INSTANCE);
        if(o0 == null) {
            i1 = h.INSTANCE;
        }
        else {
            i1 = o0.getHeight();
            if(i1 == null) {
                i1 = h.INSTANCE;
            }
        }
        if(!y0.all(LayoutSelectionKt.insertViewInternal.specifiedViewId.1.INSTANCE)) {
            if(j00.isBackgroundSpecified().getAndSet(true)) {
                throw new IllegalStateException("At most one view can be set as AppWidgetBackground.");
            }
            integer0 = 0x1020000;
        }
        int v2 = Build.VERSION.SDK_INT;
        if(v2 >= 33) {
            int v3 = integer0 == null ? j00.nextViewId() : ((int)integer0);
            String s = j00.getContext().getPackageName();
            v0.addChildView(remoteViews0, j00.getParentContext().getMainViewId(), c0.INSTANCE.remoteViews(s, v, v3), v1);
            return new a0(v3, 0, null, 6, null);
        }
        if(v2 >= 0x1F) {
            LayoutSize layoutSize0 = A.areEqual(i0, e.INSTANCE) ? LayoutSize.Expand : LayoutSize.Wrap;
            return A.areEqual(i1, e.INSTANCE) ? new a0(M0.inflateViewStub(remoteViews0, j00, LayoutSelectionKt.b(remoteViews0, j00, v1, layoutSize0, LayoutSize.Expand), v, integer0), 0, null, 6, null) : new a0(M0.inflateViewStub(remoteViews0, j00, LayoutSelectionKt.b(remoteViews0, j00, v1, layoutSize0, LayoutSize.Wrap), v, integer0), 0, null, 6, null);
        }
        Context context0 = j00.getContext();
        LayoutSize layoutSize1 = LayoutSelectionKt.d(LayoutSelectionKt.resolveDimension(i0, context0));
        LayoutSize layoutSize2 = LayoutSelectionKt.d(LayoutSelectionKt.resolveDimension(i1, context0));
        int v4 = LayoutSelectionKt.b(remoteViews0, j00, v1, layoutSize1, layoutSize2);
        if(layoutSize1 != LayoutSize.Fixed && layoutSize2 != LayoutSize.Fixed) {
            return new a0(M0.inflateViewStub(remoteViews0, j00, v4, v, integer0), 0, null, 6, null);
        }
        b0 b00 = (b0)O.getGeneratedComplexLayouts().get(new C0(layoutSize1, layoutSize2));
        if(b00 == null) {
            throw new IllegalArgumentException("Could not find complex layout for width=" + layoutSize1 + ", height=" + layoutSize2);
        }
        int v5 = M0.inflateViewStub$default(remoteViews0, j00, v4, b00.getLayoutId(), null, 8, null);
        return new a0(M0.inflateViewStub(remoteViews0, j00, h0.glanceViewStub, v, integer0), v5, null, 4, null);
    }

    public static final int b(RemoteViews remoteViews0, J0 j00, int v, LayoutSize layoutSize0, LayoutSize layoutSize1) {
        C0 c00 = new C0((layoutSize0 == LayoutSize.Fixed ? LayoutSize.Wrap : layoutSize0), (layoutSize1 == LayoutSize.Fixed ? LayoutSize.Wrap : layoutSize1));
        Map map0 = (Map)j00.getParentContext().getChildren().get(v);
        if(map0 == null) {
            throw new IllegalStateException("Parent doesn\'t have child position " + v);
        }
        Integer integer0 = (Integer)map0.get(c00);
        if(integer0 == null) {
            throw new IllegalStateException("No child for position " + v + " and size " + layoutSize0 + " x " + layoutSize1);
        }
        int v1 = (int)integer0;
        Iterable iterable0 = map0.values();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Number)object0).intValue() != v1) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            M0.inflateViewStub(remoteViews0, j00, ((Number)object1).intValue(), i0.glance_deleted_view, h0.deletedViewId);
        }
        return v1;
    }

    public static final Integer c(LayoutType layoutType0, y y0) {
        if(Build.VERSION.SDK_INT < 33) {
            return null;
        }
        a a0 = (a)y0.foldIn(null, LayoutSelectionKt.selectLayout33..inlined.findModifier.1.INSTANCE);
        w w0 = (w)y0.foldIn(null, LayoutSelectionKt.selectLayout33..inlined.findModifier.2.INSTANCE);
        boolean z = false;
        boolean z1 = w0 == null ? false : A.areEqual(w0.getWidth(), e.INSTANCE);
        o o0 = (o)y0.foldIn(null, LayoutSelectionKt.selectLayout33..inlined.findModifier.3.INSTANCE);
        if(o0 != null) {
            z = A.areEqual(o0.getHeight(), e.INSTANCE);
        }
        if(a0 != null) {
            b0 b00 = (b0)O.getGeneratedBoxChildren().get(new androidx.glance.appwidget.o(layoutType0, a0.getAlignment().getHorizontal-PGIyAqw(), a0.getAlignment().getVertical-mnfRV0w(), null));
            if(b00 == null) {
                throw new IllegalArgumentException("Cannot find " + layoutType0 + " with alignment " + a0.getAlignment());
            }
            return b00.getLayoutId();
        }
        if(!z1 && !z) {
            return null;
        }
        b0 b01 = (b0)O.getGeneratedRowColumnChildren().get(new w0(layoutType0, z1, z));
        if(b01 == null) {
            throw new IllegalArgumentException("Cannot find " + layoutType0 + " with defaultWeight set");
        }
        return b01.getLayoutId();
    }

    public static final r0 createRootView(J0 j00, y y0, int v) {
        i i3;
        i i1;
        Context context0 = j00.getContext();
        int v1 = Build.VERSION.SDK_INT;
        if(v1 >= 0x1F) {
            if(v >= O.getRootAliasCount()) {
                throw new IllegalArgumentException(("Index of the root view cannot be more than " + O.getRootAliasCount() + ", currently " + v).toString());
            }
            C0 c00 = new C0(LayoutSize.Wrap, LayoutSize.Wrap);
            RemoteViews remoteViews0 = v0.remoteViews(j00, O.getFirstRootAlias() + v);
            w w0 = (w)y0.foldIn(null, androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.1.INSTANCE);
            if(w0 != null) {
                ApplyModifiersKt.applySimpleWidthModifier(context0, remoteViews0, w0, h0.rootView);
            }
            o o0 = (o)y0.foldIn(null, androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.2.INSTANCE);
            if(o0 != null) {
                ApplyModifiersKt.applySimpleHeightModifier(context0, remoteViews0, o0, h0.rootView);
            }
            if(v1 >= 33) {
                remoteViews0.removeAllViews(h0.rootView);
            }
            int v2 = h0.rootView;
            return v1 < 33 ? new r0(remoteViews0, new a0(v2, 0, F0.mapOf(t.to(0, F0.mapOf(t.to(c00, h0.rootStubId)))), 2, null)) : new r0(remoteViews0, new a0(v2, 0, G0.emptyMap(), 2, null));
        }
        int v3 = LayoutSelectionKt.b * v;
        if(v3 >= O.getRootAliasCount()) {
            throw new IllegalArgumentException(("Index of the root view cannot be more than " + O.getRootAliasCount() / 4 + ", currently " + v).toString());
        }
        w w1 = (w)y0.foldIn(null, androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.1.INSTANCE);
        if(w1 == null) {
            i1 = h.INSTANCE;
        }
        else {
            i i0 = w1.getWidth();
            if(i0 == null) {
                i1 = h.INSTANCE;
            }
            else {
                i1 = LayoutSelectionKt.resolveDimension(i0, context0);
                if(i1 == null) {
                    i1 = h.INSTANCE;
                }
            }
        }
        o o1 = (o)y0.foldIn(null, androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.2.INSTANCE);
        if(o1 == null) {
            i3 = h.INSTANCE;
        }
        else {
            i i2 = o1.getHeight();
            if(i2 == null) {
                i3 = h.INSTANCE;
            }
            else {
                i3 = LayoutSelectionKt.resolveDimension(i2, context0);
                if(i3 == null) {
                    i3 = h.INSTANCE;
                }
            }
        }
        LayoutSize layoutSize0 = A.areEqual(i1, f.INSTANCE) ? LayoutSize.MatchParent : LayoutSize.Wrap;
        LayoutSize layoutSize1 = A.areEqual(i3, f.INSTANCE) ? LayoutSize.MatchParent : LayoutSize.Wrap;
        C0 c01 = new C0((layoutSize0 == LayoutSize.Fixed ? LayoutSize.Wrap : layoutSize0), (layoutSize1 == LayoutSize.Fixed ? LayoutSize.Wrap : layoutSize1));
        Integer integer0 = (Integer)O.getGeneratedRootLayoutShifts().get(c01);
        if(integer0 == null) {
            throw new IllegalStateException("Cannot find root element for size [" + layoutSize0 + ", " + layoutSize1 + ']');
        }
        return new r0(v0.remoteViews(j00, O.getFirstRootAlias() + v3 + ((int)integer0)), new a0(0, 0, F0.mapOf(t.to(0, F0.mapOf(t.to(c01, h0.rootStubId)))), 3, null));

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.1 INSTANCE;

            static {
                androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.1.INSTANCE = new androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.1();
            }

            public androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.1() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof w ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.2 INSTANCE;

            static {
                androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.2.INSTANCE = new androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.2();
            }

            public androidx.glance.appwidget.LayoutSelectionKt.createRootView..inlined.findModifier.2() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof o ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.1 INSTANCE;

            static {
                androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.1.INSTANCE = new androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.1();
            }

            public androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.1() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof w ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.2 INSTANCE;

            static {
                androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.2.INSTANCE = new androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.2();
            }

            public androidx.glance.appwidget.LayoutSelectionKt.createRootView.lambda.3..inlined.findModifier.2() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof o ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }

    }

    public static final LayoutSize d(i i0) {
        if(i0 instanceof h) {
            return LayoutSize.Wrap;
        }
        if(i0 instanceof e) {
            return LayoutSize.Expand;
        }
        if(i0 instanceof f) {
            return LayoutSize.MatchParent;
        }
        if(!(i0 instanceof d ? true : i0 instanceof g)) {
            throw new NoWhenBranchMatchedException();
        }
        return LayoutSize.Fixed;
    }

    public static final int getTopLevelLayoutsCount() {
        return LayoutSelectionKt.c;
    }

    public static final a0 insertContainerView-nVsUan0(RemoteViews remoteViews0, J0 j00, LayoutType layoutType0, int v, y y0, c c0, androidx.glance.layout.e e0) {
        if(v > 10) {
            Log.e("GlanceAppWidget", "Truncated " + layoutType0 + " container from " + v + " to 10 elements", new IllegalArgumentException(layoutType0 + " container cannot have more than 10 elements"));
        }
        int v1 = B.coerceAtMost(v, 10);
        Integer integer0 = LayoutSelectionKt.c(layoutType0, y0);
        if(integer0 == null) {
            androidx.glance.appwidget.w w0 = (androidx.glance.appwidget.w)O.getGeneratedContainers().get(new androidx.glance.appwidget.x(layoutType0, v1, c0, e0, null));
            integer0 = w0 == null ? null : w0.getLayoutId();
            if(integer0 == null) {
                throw new IllegalArgumentException("Cannot find container " + layoutType0 + " with " + v + " children");
            }
        }
        int v2 = (int)integer0;
        Map map0 = (Map)O.getGeneratedChildren().get(layoutType0);
        if(map0 == null) {
            throw new IllegalArgumentException("Cannot find generated children for " + layoutType0);
        }
        a0 a00 = a0.copy$default(LayoutSelectionKt.a(remoteViews0, j00, v2, y0), 0, 0, map0, 3, null);
        if(Build.VERSION.SDK_INT >= 33) {
            remoteViews0.removeAllViews(a00.getMainViewId());
        }
        return a00;
    }

    public static final a0 insertView(RemoteViews remoteViews0, J0 j00, LayoutType layoutType0, y y0) {
        Integer integer0 = LayoutSelectionKt.c(layoutType0, y0);
        if(integer0 == null) {
            integer0 = (Integer)LayoutSelectionKt.a.get(layoutType0);
            if(integer0 == null) {
                throw new IllegalArgumentException("Cannot use `insertView` with a container like " + layoutType0);
            }
        }
        return LayoutSelectionKt.a(remoteViews0, j00, ((int)integer0), y0);
    }

    public static final boolean isSimple(a0 a00) {
        return a00.getComplexViewId() == -1;
    }

    public static final i resolveDimension(i i0, Context context0) {
        if(!(i0 instanceof g)) {
            return i0;
        }
        float f = context0.getResources().getDimension(((g)i0).getRes());
        switch(((int)f)) {
            case -2: {
                return h.INSTANCE;
            }
            case -1: {
                return f.INSTANCE;
            }
            default: {
                return new d(j.constructor-impl(f / context0.getResources().getDisplayMetrics().density), null);
            }
        }
    }
}

