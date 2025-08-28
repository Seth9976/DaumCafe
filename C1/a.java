package c1;

import android.os.Build.VERSION;
import android.widget.RemoteViews;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.E;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.M0;
import androidx.glance.appwidget.a0;
import androidx.glance.appwidget.h0;
import kotlin.NoWhenBranchMatchedException;

public abstract class a {
    public static final void translateEmittableCheckBox(RemoteViews remoteViews0, J0 j00, E e0) {
        int v2;
        int v1;
        int v = Build.VERSION.SDK_INT;
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, (v < 0x1F ? LayoutType.CheckBoxBackport : LayoutType.CheckBox), e0.getModifier());
        if(v >= 0x1F) {
            v1 = M0.inflateViewStub$default(remoteViews0, j00, h0.checkBox, 0, null, 12, null);
            c.INSTANCE.setCompoundButtonChecked(remoteViews0, v1, e0.getChecked());
            d1.a a0 = e0.getColors().getCheckBox$glance_appwidget_release();
            if(a0 instanceof d1.c) {
                e e1 = d.toDayNightColorStateList(((d1.c)a0), j00.getContext());
                C.setCompoundButtonTintList(remoteViews0, v1, e1.component1(), e1.component2());
            }
            else {
                if(!(a0 instanceof d1.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                C.setCompoundButtonTintList(remoteViews0, v1, ((d1.e)a0).getResId());
            }
            v2 = v1;
        }
        else {
            int v3 = M0.inflateViewStub$default(remoteViews0, j00, h0.checkBoxIcon, 0, null, 12, null);
            int v4 = M0.inflateViewStub$default(remoteViews0, j00, h0.checkBoxText, 0, null, 12, null);
            M0.setViewEnabled(remoteViews0, v3, e0.getChecked());
            d.setImageViewColorFilter-mxwnekA(remoteViews0, v3, d.getColor(e0.getColors().getCheckBox$glance_appwidget_release(), j00.getContext(), e0.getChecked()));
            v2 = v4;
            v1 = a00.getMainViewId();
        }
        n.setText(remoteViews0, j00, v2, e0.getText(), e0.getStyle(), e0.getMaxLines(), 16);
        ApplyModifiersKt.applyModifiers(j00.forActionTargetId(v1), remoteViews0, e0.getModifier(), a00);
    }
}

