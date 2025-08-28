package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.drawable.Icon;
import android.widget.RemoteViews;
import kotlin.jvm.internal.A;

public final class y {
    public static final y INSTANCE;

    static {
        y.INSTANCE = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void setBlendMode(RemoteViews remoteViews0, int v, String s, BlendMode blendMode0) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setBlendMode(v, s, blendMode0);
    }

    public static final void setCharSequence(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setCharSequence(v, s, v1);
    }

    public static final void setCharSequenceAttr(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setCharSequenceAttr(v, s, v1);
    }

    public static final void setColor(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColor(v, s, v1);
    }

    public static final void setColorAttr(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColorAttr(v, s, v1);
    }

    public static final void setColorInt(RemoteViews remoteViews0, int v, String s, int v1, int v2) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColorInt(v, s, v1, v2);
    }

    public static final void setColorStateList(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColorStateList(v, s, v1);
    }

    public static final void setColorStateList(RemoteViews remoteViews0, int v, String s, ColorStateList colorStateList0) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColorStateList(v, s, colorStateList0);
    }

    public static final void setColorStateList(RemoteViews remoteViews0, int v, String s, ColorStateList colorStateList0, ColorStateList colorStateList1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColorStateList(v, s, colorStateList0, colorStateList1);
    }

    public static final void setColorStateListAttr(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setColorStateListAttr(v, s, v1);
    }

    public static final void setFloatDimen(RemoteViews remoteViews0, int v, String s, float f, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setFloatDimen(v, s, f, v1);
    }

    public static final void setFloatDimen(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setFloatDimen(v, s, v1);
    }

    public static final void setFloatDimenAttr(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setFloatDimenAttr(v, s, v1);
    }

    public static final void setIcon(RemoteViews remoteViews0, int v, String s, Icon icon0, Icon icon1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setIcon(v, s, icon0, icon1);
    }

    public static final void setIntDimen(RemoteViews remoteViews0, int v, String s, float f, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setIntDimen(v, s, f, v1);
    }

    public static final void setIntDimen(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setIntDimen(v, s, v1);
    }

    public static final void setIntDimenAttr(RemoteViews remoteViews0, int v, String s, int v1) {
        A.checkNotNullParameter(remoteViews0, "rv");
        A.checkNotNullParameter(s, "method");
        remoteViews0.setIntDimenAttr(v, s, v1);
    }
}

