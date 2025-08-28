package b0;

import android.text.Layout.Alignment;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;

public final class z {
    public static final int $stable;
    public static final z INSTANCE;
    public static final v a;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.a = new v();
        z.$stable = 8;
    }

    public final StaticLayout create(CharSequence charSequence0, TextPaint textPaint0, int v, int v1, int v2, TextDirectionHeuristic textDirectionHeuristic0, Layout.Alignment layout$Alignment0, int v3, TextUtils.TruncateAt textUtils$TruncateAt0, int v4, float f, float f1, int v5, boolean z, boolean z1, int v6, int v7, int v8, int v9, int[] arr_v, int[] arr_v1) {
        B b0 = new B(charSequence0, v1, v2, textPaint0, v, textDirectionHeuristic0, layout$Alignment0, v3, textUtils$TruncateAt0, v4, f, f1, v5, z, z1, v6, v7, v8, v9, arr_v, arr_v1);
        return z.a.create(b0);
    }

    public static StaticLayout create$default(z z0, CharSequence charSequence0, TextPaint textPaint0, int v, int v1, int v2, TextDirectionHeuristic textDirectionHeuristic0, Layout.Alignment layout$Alignment0, int v3, TextUtils.TruncateAt textUtils$TruncateAt0, int v4, float f, float f1, int v5, boolean z1, boolean z2, int v6, int v7, int v8, int v9, int[] arr_v, int[] arr_v1, int v10, Object object0) {
        int v11 = (v10 & 8) == 0 ? v1 : 0;
        int v12 = (v10 & 16) == 0 ? v2 : charSequence0.length();
        TextDirectionHeuristic textDirectionHeuristic1 = (v10 & 0x20) == 0 ? textDirectionHeuristic0 : m.INSTANCE.getDEFAULT_TEXT_DIRECTION_HEURISTIC$ui_text_release();
        Layout.Alignment layout$Alignment1 = (v10 & 0x40) == 0 ? layout$Alignment0 : m.INSTANCE.getDEFAULT_LAYOUT_ALIGNMENT$ui_text_release();
        int v13 = (v10 & 0x80) == 0 ? v3 : 0x7FFFFFFF;
        TextUtils.TruncateAt textUtils$TruncateAt1 = (v10 & 0x100) == 0 ? textUtils$TruncateAt0 : null;
        int v14 = (v10 & 0x200) == 0 ? v4 : v;
        float f2 = (v10 & 0x400) == 0 ? f : 1.0f;
        float f3 = (v10 & 0x800) == 0 ? f1 : 0.0f;
        int v15 = (v10 & 0x1000) == 0 ? v5 : 0;
        boolean z3 = (v10 & 0x2000) == 0 ? z1 : false;
        boolean z4 = (v10 & 0x4000) == 0 ? z2 : true;
        int v16 = (0x8000 & v10) == 0 ? v6 : 0;
        int v17 = (0x10000 & v10) == 0 ? v7 : 0;
        int v18 = (0x20000 & v10) == 0 ? v8 : 0;
        int v19 = (0x40000 & v10) == 0 ? v9 : 0;
        int[] arr_v2 = (0x80000 & v10) == 0 ? arr_v : null;
        return (v10 & 0x100000) == 0 ? z0.create(charSequence0, textPaint0, v, v11, v12, textDirectionHeuristic1, layout$Alignment1, v13, textUtils$TruncateAt1, v14, f2, f3, v15, z3, z4, v16, v17, v18, v19, arr_v2, arr_v1) : z0.create(charSequence0, textPaint0, v, v11, v12, textDirectionHeuristic1, layout$Alignment1, v13, textUtils$TruncateAt1, v14, f2, f3, v15, z3, z4, v16, v17, v18, v19, arr_v2, null);
    }

    public final boolean isFallbackLineSpacingEnabled(StaticLayout staticLayout0, boolean z) {
        return z.a.isFallbackLineSpacingEnabled(staticLayout0, z);
    }
}

