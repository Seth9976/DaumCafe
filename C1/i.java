package c1;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build.VERSION;
import android.widget.RemoteViews;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutConfiguration;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.Z;
import androidx.glance.appwidget.a0;
import androidx.glance.appwidget.lazy.d;
import androidx.glance.appwidget.lazy.f;
import androidx.glance.appwidget.lazy.g;
import androidx.glance.appwidget.lazy.h;
import androidx.glance.appwidget.m0;
import androidx.glance.appwidget.o0;
import androidx.glance.appwidget.v0;
import androidx.glance.n;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final void translateEmittableLazyVerticalGrid(RemoteViews remoteViews0, J0 j00, d d0) {
        LayoutType layoutType0;
        androidx.glance.appwidget.lazy.i i0 = d0.getGridCells();
        if(A.areEqual(i0, new h(1))) {
            layoutType0 = LayoutType.VerticalGridOneColumn;
        }
        else if(A.areEqual(i0, new h(2))) {
            layoutType0 = LayoutType.VerticalGridTwoColumns;
        }
        else if(A.areEqual(i0, new h(3))) {
            layoutType0 = LayoutType.VerticalGridThreeColumns;
        }
        else if(A.areEqual(i0, new h(4))) {
            layoutType0 = LayoutType.VerticalGridFourColumns;
        }
        else {
            layoutType0 = A.areEqual(i0, new h(5)) ? LayoutType.VerticalGridFiveColumns : LayoutType.VerticalGridAutoFit;
        }
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, layoutType0, d0.getModifier());
        if(j00.isLazyCollectionDescendant()) {
            throw new IllegalStateException("Glance does not support nested list views.");
        }
        androidx.glance.appwidget.lazy.i i1 = d0.getGridCells();
        if(i1 instanceof h) {
            int v = ((h)i1).getCount();
            if(1 > v || v >= 6) {
                throw new IllegalArgumentException("Only counts from 1 to 5 are supported.");
            }
        }
        remoteViews0.setPendingIntentTemplate(a00.getMainViewId(), PendingIntent.getActivity(j00.getContext(), 0, new Intent(), 0xB000008, d0.getActivityOptions()));
        m0 m00 = new m0();
        J0 j01 = j00.forLazyCollection(a00.getMainViewId());
        boolean z = false;
        int v1 = 0;
        for(Object object0: d0.getChildren()) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            A.checkNotNull(((n)object0), "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyVerticalGridListItem");
            long v2 = ((f)(((n)object0))).getItemId();
            LayoutConfiguration layoutConfiguration0 = j00.getLayoutConfiguration();
            m00.addItem(v2, v0.translateComposition(j01.forLazyViewItem(v1, 0x100000), f0.listOf(((n)object0)), (layoutConfiguration0 == null ? -1 : layoutConfiguration0.addLayout(((n)object0)))));
            z = z || v2 > 0xC000000000000000L;
            ++v1;
        }
        m00.setHasStableIds(z);
        m00.setViewTypeCount(LayoutSelectionKt.getTopLevelLayoutsCount());
        o0 o00 = m00.build();
        Z.setRemoteAdapter(remoteViews0, j00.getContext(), j00.getAppWidgetId(), a00.getMainViewId(), v0.toSizeString-EaSLcWc(j00.getLayoutSize-MYxV2XQ()), o00);
        if(Build.VERSION.SDK_INT >= 0x1F && i1 instanceof g) {
            C.setGridViewColumnWidth(remoteViews0, a00.getMainViewId(), ((g)i1).getMinSize-D9Ej5fM(), 1);
        }
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, d0.getModifier(), a00);
    }

    public static final void translateEmittableLazyVerticalGridListItem(RemoteViews remoteViews0, J0 j00, f f0) {
        if(f0.getChildren().size() != 1 || !A.areEqual(f0.getAlignment(), androidx.glance.layout.f.Companion.getCenterStart())) {
            throw new IllegalArgumentException("Lazy vertical grid items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
        }
        v0.translateChild(remoteViews0, j00, ((n)s0.first(f0.getChildren())));
    }
}

