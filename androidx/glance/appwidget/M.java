package androidx.glance.appwidget;

import android.widget.RemoteViews;
import androidx.core.widget.C;
import f1.d;
import f1.e;
import f1.f;
import f1.g;
import f1.h;
import f1.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class m {
    public static final m INSTANCE;

    static {
        m.INSTANCE = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void applyRoundedCorners(RemoteViews remoteViews0, int v, i i0) {
        C.setViewClipToOutline(remoteViews0, v, true);
        if(i0 instanceof d) {
            remoteViews0.setViewOutlinePreferredRadius(v, ((d)i0).getDp-D9Ej5fM(), 1);
            return;
        }
        if(!(i0 instanceof g)) {
            throw new IllegalStateException(("Rounded corners should not be " + i0.getClass().getCanonicalName()).toString());
        }
        remoteViews0.setViewOutlinePreferredRadiusDimen(v, ((g)i0).getRes());
    }

    public final void setViewHeight(RemoteViews remoteViews0, int v, i i0) {
        if(i0 instanceof h) {
            remoteViews0.setViewLayoutHeight(v, -2.0f, 0);
            return;
        }
        if(i0 instanceof e) {
            remoteViews0.setViewLayoutHeight(v, 0.0f, 0);
            return;
        }
        if(i0 instanceof d) {
            remoteViews0.setViewLayoutHeight(v, ((d)i0).getDp-D9Ej5fM(), 1);
            return;
        }
        if(i0 instanceof g) {
            remoteViews0.setViewLayoutHeightDimen(v, ((g)i0).getRes());
            return;
        }
        if(!A.areEqual(i0, f.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        remoteViews0.setViewLayoutHeight(v, -1.0f, 0);
    }

    public final void setViewWidth(RemoteViews remoteViews0, int v, i i0) {
        if(i0 instanceof h) {
            remoteViews0.setViewLayoutWidth(v, -2.0f, 0);
            return;
        }
        if(i0 instanceof e) {
            remoteViews0.setViewLayoutWidth(v, 0.0f, 0);
            return;
        }
        if(i0 instanceof d) {
            remoteViews0.setViewLayoutWidth(v, ((d)i0).getDp-D9Ej5fM(), 1);
            return;
        }
        if(i0 instanceof g) {
            remoteViews0.setViewLayoutWidthDimen(v, ((g)i0).getRes());
            return;
        }
        if(!A.areEqual(i0, f.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        remoteViews0.setViewLayoutWidth(v, -1.0f, 0);
    }
}

