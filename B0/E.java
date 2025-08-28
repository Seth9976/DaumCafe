package b0;

import android.text.BoringLayout.Metrics;
import android.text.BoringLayout;
import android.text.Layout.Alignment;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;

public final class e {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final BoringLayout create(CharSequence charSequence0, TextPaint textPaint0, int v, Layout.Alignment layout$Alignment0, float f, float f1, BoringLayout.Metrics boringLayout$Metrics0, boolean z, TextUtils.TruncateAt textUtils$TruncateAt0, int v1) {
        return new BoringLayout(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, textUtils$TruncateAt0, v1);
    }

    public static BoringLayout create$default(CharSequence charSequence0, TextPaint textPaint0, int v, Layout.Alignment layout$Alignment0, float f, float f1, BoringLayout.Metrics boringLayout$Metrics0, boolean z, TextUtils.TruncateAt textUtils$TruncateAt0, int v1, int v2, Object object0) {
        TextUtils.TruncateAt textUtils$TruncateAt1 = (v2 & 0x100) == 0 ? textUtils$TruncateAt0 : null;
        return (v2 & 0x200) == 0 ? e.create(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, textUtils$TruncateAt1, v1) : e.create(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, textUtils$TruncateAt1, v);
    }

    public static final BoringLayout.Metrics isBoring(CharSequence charSequence0, TextPaint textPaint0, TextDirectionHeuristic textDirectionHeuristic0) {
        return textDirectionHeuristic0.isRtl(charSequence0, 0, charSequence0.length()) ? null : BoringLayout.isBoring(charSequence0, textPaint0, null);
    }
}

