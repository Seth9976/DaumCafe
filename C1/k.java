package c1;

import android.content.Context;
import android.os.Build.VERSION;
import android.widget.RemoteViews;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.I;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.M0;
import androidx.glance.appwidget.a0;
import androidx.glance.appwidget.h0;
import d1.a;

public abstract class k {
    public static final void translateEmittableRadioButton(RemoteViews remoteViews0, J0 j00, I i0) {
        int v1;
        int v = Build.VERSION.SDK_INT;
        Context context0 = j00.getContext();
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, (v < 0x1F ? LayoutType.RadioButtonBackport : LayoutType.RadioButton), i0.getModifier());
        if(v >= 0x1F) {
            v1 = a00.getMainViewId();
            c.INSTANCE.setCompoundButtonChecked(remoteViews0, a00.getMainViewId(), i0.getChecked());
            a a0 = i0.getColors().getRadio$glance_appwidget_release();
            if(a0 instanceof d1.c) {
                e e0 = d.toDayNightColorStateList(((d1.c)a0), context0);
                C.setCompoundButtonTintList(remoteViews0, a00.getMainViewId(), e0.component1(), e0.component2());
            }
            else if(a0 instanceof d1.e) {
                C.setCompoundButtonTintList(remoteViews0, a00.getMainViewId(), ((d1.e)a0).getResId());
            }
        }
        else {
            v1 = M0.inflateViewStub$default(remoteViews0, j00, h0.radioText, 0, null, 12, null);
            int v2 = M0.inflateViewStub$default(remoteViews0, j00, h0.radioIcon, 0, null, 12, null);
            M0.setViewEnabled(remoteViews0, v2, i0.getChecked());
            d.setImageViewColorFilter-mxwnekA(remoteViews0, v2, d.getColor(i0.getColors().getRadio$glance_appwidget_release(), context0, i0.getChecked()));
        }
        n.setText(remoteViews0, j00, v1, i0.getText(), i0.getStyle(), i0.getMaxLines(), 16);
        remoteViews0.setBoolean(a00.getMainViewId(), "setEnabled", i0.getEnabled());
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, i0.getModifier(), a00);
    }
}

