package c1;

import android.content.res.ColorStateList;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.F;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.a0;
import f1.a;
import f1.j;
import f1.k;

public abstract class b {
    public static final void translateEmittableCircularProgressIndicator(RemoteViews remoteViews0, J0 j00, F f0) {
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.CircularProgressIndicator, f0.getModifier());
        remoteViews0.setProgressBar(a00.getMainViewId(), 0, 0, true);
        if(Build.VERSION.SDK_INT >= 0x1F) {
            a a0 = f0.getColor();
            if(a0 instanceof j) {
                C.setProgressBarIndeterminateTintList(remoteViews0, a00.getMainViewId(), ColorStateList.valueOf(e0.toArgb-8_81llA(((j)a0).getColor-0d7_KjU())));
            }
            else if(a0 instanceof k) {
                C.setProgressBarIndeterminateTintList(remoteViews0, a00.getMainViewId(), ((k)a0).getResId());
            }
            else if(a0 instanceof e1.b) {
                C.setProgressBarIndeterminateTintList(remoteViews0, a00.getMainViewId(), ColorStateList.valueOf(e0.toArgb-8_81llA(((e1.b)a0).getDay-0d7_KjU())), ColorStateList.valueOf(e0.toArgb-8_81llA(((e1.b)a0).getNight-0d7_KjU())));
            }
            else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator color: " + a0);
            }
        }
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, f0.getModifier(), a00);
    }
}

