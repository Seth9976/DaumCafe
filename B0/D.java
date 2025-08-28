package b0;

import android.os.Build.VERSION;
import android.text.BoringLayout.Metrics;
import android.text.BoringLayout;
import android.text.Layout.Alignment;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;

public final class d {
    public static final int $stable;
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final BoringLayout create(CharSequence charSequence0, TextPaint textPaint0, int v, BoringLayout.Metrics boringLayout$Metrics0, Layout.Alignment layout$Alignment0, boolean z, boolean z1, TextUtils.TruncateAt textUtils$TruncateAt0, int v1) {
        if(v < 0) {
            throw new IllegalArgumentException("negative width");
        }
        if(v1 < 0) {
            throw new IllegalArgumentException("negative ellipsized width");
        }
        return Build.VERSION.SDK_INT < 33 ? e.create(charSequence0, textPaint0, v, layout$Alignment0, 1.0f, 0.0f, boringLayout$Metrics0, z, textUtils$TruncateAt0, v1) : c.create(charSequence0, textPaint0, v, layout$Alignment0, 1.0f, 0.0f, boringLayout$Metrics0, z, z1, textUtils$TruncateAt0, v1);
    }

    public static BoringLayout create$default(d d0, CharSequence charSequence0, TextPaint textPaint0, int v, BoringLayout.Metrics boringLayout$Metrics0, Layout.Alignment layout$Alignment0, boolean z, boolean z1, TextUtils.TruncateAt textUtils$TruncateAt0, int v1, int v2, Object object0) {
        Layout.Alignment layout$Alignment1 = (v2 & 16) == 0 ? layout$Alignment0 : Layout.Alignment.ALIGN_NORMAL;
        boolean z2 = (v2 & 0x20) == 0 ? z : false;
        boolean z3 = (v2 & 0x40) == 0 ? z1 : true;
        TextUtils.TruncateAt textUtils$TruncateAt1 = (v2 & 0x80) == 0 ? textUtils$TruncateAt0 : null;
        return (v2 & 0x100) == 0 ? d0.create(charSequence0, textPaint0, v, boringLayout$Metrics0, layout$Alignment1, z2, z3, textUtils$TruncateAt1, v1) : d0.create(charSequence0, textPaint0, v, boringLayout$Metrics0, layout$Alignment1, z2, z3, textUtils$TruncateAt1, v);
    }

    public final boolean isFallbackLineSpacingEnabled(BoringLayout boringLayout0) {
        return Build.VERSION.SDK_INT < 33 ? false : c.isFallbackLineSpacingEnabled(boringLayout0);
    }

    public final BoringLayout.Metrics measure(CharSequence charSequence0, TextPaint textPaint0, TextDirectionHeuristic textDirectionHeuristic0) {
        return Build.VERSION.SDK_INT < 33 ? e.isBoring(charSequence0, textPaint0, textDirectionHeuristic0) : c.isBoring(charSequence0, textPaint0, textDirectionHeuristic0);
    }
}

