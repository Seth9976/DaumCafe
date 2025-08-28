package c1;

import android.content.Context;
import android.os.Build.VERSION;
import android.widget.RemoteViews;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.K;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.M0;
import androidx.glance.appwidget.a0;
import androidx.glance.appwidget.h0;
import d1.a;
import kotlin.NoWhenBranchMatchedException;

public abstract class l {
    public static final void translateEmittableSwitch(RemoteViews remoteViews0, J0 j00, K k0) {
        int v2;
        int v = Build.VERSION.SDK_INT;
        Context context0 = j00.getContext();
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, (v < 0x1F ? LayoutType.SwtchBackport : LayoutType.Swtch), k0.getModifier());
        if(v >= 0x1F) {
            int v1 = a00.getMainViewId();
            c.INSTANCE.setCompoundButtonChecked(remoteViews0, a00.getMainViewId(), k0.getChecked());
            a a0 = k0.getColors().getThumb$glance_appwidget_release();
            if(a0 instanceof d1.c) {
                e e0 = d.toDayNightColorStateList(((d1.c)a0), context0);
                C.setSwitchThumbTintList(remoteViews0, a00.getMainViewId(), e0.component1(), e0.component2());
            }
            else {
                if(!(a0 instanceof d1.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                C.setSwitchThumbTintList(remoteViews0, a00.getMainViewId(), ((d1.e)a0).getResId());
            }
            a a1 = k0.getColors().getTrack$glance_appwidget_release();
            if(a1 instanceof d1.c) {
                e e1 = d.toDayNightColorStateList(((d1.c)a1), context0);
                C.setSwitchTrackTintList(remoteViews0, a00.getMainViewId(), e1.component1(), e1.component2());
            }
            else {
                if(!(a1 instanceof d1.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                C.setSwitchTrackTintList(remoteViews0, a00.getMainViewId(), ((d1.e)a1).getResId());
            }
            v2 = v1;
        }
        else {
            int v3 = M0.inflateViewStub$default(remoteViews0, j00, h0.switchText, 0, null, 12, null);
            int v4 = M0.inflateViewStub$default(remoteViews0, j00, h0.switchThumb, 0, null, 12, null);
            int v5 = M0.inflateViewStub$default(remoteViews0, j00, h0.switchTrack, 0, null, 12, null);
            M0.setViewEnabled(remoteViews0, v4, k0.getChecked());
            M0.setViewEnabled(remoteViews0, v5, k0.getChecked());
            d.setImageViewColorFilter-mxwnekA(remoteViews0, v4, d.getColor(k0.getColors().getThumb$glance_appwidget_release(), context0, k0.getChecked()));
            d.setImageViewColorFilter-mxwnekA(remoteViews0, v5, d.getColor(k0.getColors().getTrack$glance_appwidget_release(), context0, k0.getChecked()));
            v2 = v3;
        }
        n.setText(remoteViews0, j00, v2, k0.getText(), k0.getStyle(), k0.getMaxLines(), 16);
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, k0.getModifier(), a00);
    }
}

