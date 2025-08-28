package net.daum.android.cafe.util;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import u0.h;

public final class e {
    public static final int $stable = 8;
    public Context a;
    public final SpannableStringBuilder b;
    public int c;
    public final ArrayList d;

    public e(Context context0) {
        super();
        this.a = context0;
        this.b = new SpannableStringBuilder();
        this.d = new ArrayList();
    }

    public final e addSpace() {
        this.b.append(" ");
        ++this.c;
        return this;
    }

    public final e addTextIcon(int v, int v1, int v2) {
        Object object0;
        Context context0 = this.a;
        if(context0 == null) {
            return this;
        }
        String s = context0.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        int v3 = context0.getColor(v2);
        Context context1 = this.a;
        if(context1 == null) {
            object0 = null;
        }
        else {
            Paint paint0 = new Paint();
            paint0.setAntiAlias(true);
            paint0.setColor(v3);
            paint0.setTextSize(((float)z0.sp2px(10.0f)));
            Paint.FontMetrics paint$FontMetrics0 = paint0.getFontMetrics();
            float f = paint0.measureText(s, 0, s.length());
            float f1 = paint$FontMetrics0.descent - paint$FontMetrics0.ascent;
            float f2 = (float)z0.dp2px(4.5f);
            int v4 = (int)(f + f2 + f2);
            int v5 = (int)(((float)z0.dp2px(4.0f)) + f1 + ((float)z0.dp2px(4.0f)));
            float f3 = ((float)v5) - (((float)v5) - f1) / 2.0f - paint$FontMetrics0.descent;
            Bitmap bitmap0 = Bitmap.createBitmap(v4, v5, Bitmap.Config.ARGB_8888);
            A.checkNotNullExpressionValue(bitmap0, "createBitmap(...)");
            Canvas canvas0 = new Canvas(bitmap0);
            Drawable drawable0 = h.getDrawable(context1, v1);
            if(drawable0 != null) {
                drawable0.setBounds(0, 1, v4, v5);
            }
            if(drawable0 != null) {
                drawable0.draw(canvas0);
            }
            canvas0.drawText(s, f2, f3, paint0);
            object0 = new ImageSpan(context1, bitmap0);
        }
        if(object0 == null) {
            return this;
        }
        this.b.append("i");
        this.b.setSpan(object0, this.c, this.c + 1, 33);
        ++this.c;
        this.d.add(s);
        return this;
    }

    public final SpannableStringBuilder build() {
        this.a = null;
        return this.b;
    }

    public final Pair buildWithContentDescription() {
        this.a = null;
        String s = s0.joinToString$default(this.d, ",", null, null, 0, null, null, 62, null);
        return new Pair(this.b, s);
    }
}

