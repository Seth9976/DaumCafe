package net.daum.android.cafe.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;

public class CircleView extends View {
    public final int b;
    public String c;

    public CircleView(Context context0) {
        super(context0);
        this.b = 0;
        this.c = "";
    }

    public CircleView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0;
        this.c = "";
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.CircleView, 0, 0);
        this.b = typedArray0.getResourceId(b1.CircleView_circle_color, Q0.transparent);
        typedArray0.recycle();
    }

    public CircleView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = 0;
        this.c = "";
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.CircleView, 0, 0);
        this.b = typedArray0.getResourceId(b1.CircleView_circle_color, Q0.transparent);
        typedArray0.recycle();
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        int v;
        super.onDraw(canvas0);
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        if(z.isNotEmpty(this.c)) {
            try {
                v = Color.parseColor(this.c);
            }
            catch(IllegalArgumentException unused_ex) {
                v = Q0.ic_white;
            }
        }
        else {
            v = this.b <= 0 ? 0 : this.getContext().getColor(this.b);
        }
        paint0.setColor(v);
        int v1 = this.getWidth();
        int v2 = this.getHeight();
        float f = ((float)z0.dp2px(1)) * 0.5f;
        RectF rectF0 = new RectF(f, f, ((float)v1) - f, ((float)v2) - f);
        canvas0.drawRoundRect(rectF0, ((float)v1), ((float)v2), paint0);
        paint0.setStyle(Paint.Style.STROKE);
        paint0.setStrokeWidth(f);
        paint0.setAntiAlias(true);
        paint0.setColor(this.getContext().getColor(Q0.line_3));
        canvas0.drawRoundRect(rectF0, ((float)v1), ((float)v2), paint0);
    }

    public void setColor(String s) {
        this.c = s;
        this.requestLayout();
    }
}

