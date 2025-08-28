package b0;

import A6.a;
import android.text.BoringLayout.Metrics;
import android.text.BoringLayout;
import android.text.Layout.Alignment;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final BoringLayout create(CharSequence charSequence0, TextPaint textPaint0, int v, Layout.Alignment layout$Alignment0, float f, float f1, BoringLayout.Metrics boringLayout$Metrics0, boolean z, boolean z1, TextUtils.TruncateAt textUtils$TruncateAt0, int v1) {
        return a.l(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, z1, textUtils$TruncateAt0, v1);
    }

    public static BoringLayout create$default(CharSequence charSequence0, TextPaint textPaint0, int v, Layout.Alignment layout$Alignment0, float f, float f1, BoringLayout.Metrics boringLayout$Metrics0, boolean z, boolean z1, TextUtils.TruncateAt textUtils$TruncateAt0, int v1, int v2, Object object0) {
        TextUtils.TruncateAt textUtils$TruncateAt1 = (v2 & 0x200) == 0 ? textUtils$TruncateAt0 : null;
        return (v2 & 0x400) == 0 ? c.create(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, z1, textUtils$TruncateAt1, v1) : c.create(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, z1, textUtils$TruncateAt1, v);
    }

    public static final BoringLayout.Metrics isBoring(CharSequence charSequence0, TextPaint textPaint0, TextDirectionHeuristic textDirectionHeuristic0) {
        return a.k(charSequence0, textPaint0, textDirectionHeuristic0);
    }

    public static final boolean isFallbackLineSpacingEnabled(BoringLayout boringLayout0) {
        return a.z(boringLayout0);
    }
}

