package c1;

import android.content.res.ColorStateList;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.H;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.a0;
import e1.b;
import f1.a;
import f1.k;

public abstract class j {
    public static final void translateEmittableLinearProgressIndicator(RemoteViews remoteViews0, J0 j00, H h0) {
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.LinearProgressIndicator, h0.getModifier());
        remoteViews0.setProgressBar(a00.getMainViewId(), 100, ((int)(h0.getProgress() * 100.0f)), h0.getIndeterminate());
        if(Build.VERSION.SDK_INT >= 0x1F) {
            a a0 = h0.getColor();
            if(a0 instanceof f1.j) {
                C.setProgressBarProgressTintList(remoteViews0, a00.getMainViewId(), ColorStateList.valueOf(e0.toArgb-8_81llA(((f1.j)a0).getColor-0d7_KjU())));
            }
            else if(a0 instanceof k) {
                C.setProgressBarProgressTintList(remoteViews0, a00.getMainViewId(), ((k)a0).getResId());
            }
            else if(a0 instanceof b) {
                C.setProgressBarProgressTintList(remoteViews0, a00.getMainViewId(), ColorStateList.valueOf(e0.toArgb-8_81llA(((b)a0).getDay-0d7_KjU())), ColorStateList.valueOf(e0.toArgb-8_81llA(((b)a0).getNight-0d7_KjU())));
            }
            else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator color: " + a0);
            }
            a a1 = h0.getBackgroundColor();
            if(a1 instanceof f1.j) {
                C.setProgressBarProgressBackgroundTintList(remoteViews0, a00.getMainViewId(), ColorStateList.valueOf(e0.toArgb-8_81llA(((f1.j)a1).getColor-0d7_KjU())));
            }
            else if(a1 instanceof k) {
                C.setProgressBarProgressBackgroundTintList(remoteViews0, a00.getMainViewId(), ((k)a1).getResId());
            }
            else if(a1 instanceof b) {
                C.setProgressBarProgressBackgroundTintList(remoteViews0, a00.getMainViewId(), ColorStateList.valueOf(e0.toArgb-8_81llA(((b)a1).getDay-0d7_KjU())), ColorStateList.valueOf(e0.toArgb-8_81llA(((b)a1).getNight-0d7_KjU())));
            }
            else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator background color: " + a1);
            }
        }
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, h0.getModifier(), a00);
    }
}

