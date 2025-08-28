package c1;

import android.app.PendingIntent;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutConfiguration;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.Z;
import androidx.glance.appwidget.a0;
import androidx.glance.appwidget.lazy.a;
import androidx.glance.appwidget.lazy.c;
import androidx.glance.appwidget.m0;
import androidx.glance.appwidget.o0;
import androidx.glance.appwidget.v0;
import androidx.glance.layout.f;
import androidx.glance.n;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final void translateEmittableLazyColumn(RemoteViews remoteViews0, J0 j00, a a0) {
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.List, a0.getModifier());
        if(j00.isLazyCollectionDescendant()) {
            throw new IllegalStateException("Glance does not support nested list views.");
        }
        remoteViews0.setPendingIntentTemplate(a00.getMainViewId(), PendingIntent.getActivity(j00.getContext(), 0, new Intent(), 0xB000008, a0.getActivityOptions()));
        m0 m00 = new m0();
        J0 j01 = j00.forLazyCollection(a00.getMainViewId());
        boolean z = false;
        int v = 0;
        for(Object object0: a0.getChildren()) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            A.checkNotNull(((n)object0), "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyListItem");
            long v1 = ((c)(((n)object0))).getItemId();
            LayoutConfiguration layoutConfiguration0 = j00.getLayoutConfiguration();
            m00.addItem(v1, v0.translateComposition(j01.forLazyViewItem(v, 0x100000), f0.listOf(((n)object0)), (layoutConfiguration0 == null ? -1 : layoutConfiguration0.addLayout(((n)object0)))));
            z = z || v1 > 0xC000000000000000L;
            ++v;
        }
        m00.setHasStableIds(z);
        m00.setViewTypeCount(LayoutSelectionKt.getTopLevelLayoutsCount());
        o0 o00 = m00.build();
        Z.setRemoteAdapter(remoteViews0, j00.getContext(), j00.getAppWidgetId(), a00.getMainViewId(), v0.toSizeString-EaSLcWc(j00.getLayoutSize-MYxV2XQ()), o00);
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, a0.getModifier(), a00);
    }

    public static final void translateEmittableLazyListItem(RemoteViews remoteViews0, J0 j00, c c0) {
        if(c0.getChildren().size() != 1 || !A.areEqual(c0.getAlignment(), f.Companion.getCenterStart())) {
            throw new IllegalArgumentException("Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
        }
        v0.translateChild(remoteViews0, j00, ((n)s0.first(c0.getChildren())));
    }
}

