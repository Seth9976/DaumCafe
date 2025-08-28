package c1;

import android.widget.RemoteViews;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.translators.ImageTranslatorKt;
import e1.b;
import f1.a;
import f1.k;

public final class g {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void applyTintColorFilter(J0 j00, RemoteViews remoteViews0, a a0, int v) {
        if(a0 instanceof b) {
            ImageTranslatorKt.setImageViewColorFilter-0YGnOg8(remoteViews0, v, ((b)a0).getDay-0d7_KjU(), ((b)a0).getNight-0d7_KjU());
            return;
        }
        if(a0 instanceof k) {
            C.setImageViewColorFilterResource(remoteViews0, v, ((k)a0).getResId());
            return;
        }
        C.setImageViewColorFilter(remoteViews0, v, e0.toArgb-8_81llA(a0.getColor-vNxB06k(j00.getContext())));
    }
}

