package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import y.c;
import y.d;
import z.a;
import z.b;

public class CardView extends FrameLayout {
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public final Rect f;
    public final Rect g;
    public final a h;
    public static final int[] i;
    public static final b j;

    static {
        CardView.i = new int[]{0x1010031};
        b b0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        CardView.j = b0;
        b0.initStatic();
    }

    public CardView(Context context0) {
        this(context0, null);
    }

    public CardView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, y.a.cardViewStyle);
    }

    public CardView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        ColorStateList colorStateList0;
        Rect rect0 = new Rect();
        this.f = rect0;
        this.g = new Rect();
        a a0 = new a(this);
        this.h = a0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, d.CardView, v, c.CardView);
        if(typedArray0.hasValue(d.CardView_cardBackgroundColor)) {
            colorStateList0 = typedArray0.getColorStateList(d.CardView_cardBackgroundColor);
        }
        else {
            TypedArray typedArray1 = this.getContext().obtainStyledAttributes(CardView.i);
            int v1 = typedArray1.getColor(0, 0);
            typedArray1.recycle();
            float[] arr_f = new float[3];
            Color.colorToHSV(v1, arr_f);
            colorStateList0 = ColorStateList.valueOf((arr_f[2] > 0.5f ? this.getResources().getColor(y.b.cardview_light_background) : this.getResources().getColor(y.b.cardview_dark_background)));
        }
        float f = typedArray0.getDimension(d.CardView_cardCornerRadius, 0.0f);
        float f1 = typedArray0.getDimension(d.CardView_cardElevation, 0.0f);
        float f2 = typedArray0.getDimension(d.CardView_cardMaxElevation, 0.0f);
        this.b = typedArray0.getBoolean(d.CardView_cardUseCompatPadding, false);
        this.c = typedArray0.getBoolean(d.CardView_cardPreventCornerOverlap, true);
        int v2 = typedArray0.getDimensionPixelSize(d.CardView_contentPadding, 0);
        rect0.left = typedArray0.getDimensionPixelSize(d.CardView_contentPaddingLeft, v2);
        rect0.top = typedArray0.getDimensionPixelSize(d.CardView_contentPaddingTop, v2);
        rect0.right = typedArray0.getDimensionPixelSize(d.CardView_contentPaddingRight, v2);
        rect0.bottom = typedArray0.getDimensionPixelSize(d.CardView_contentPaddingBottom, v2);
        this.d = typedArray0.getDimensionPixelSize(d.CardView_android_minWidth, 0);
        this.e = typedArray0.getDimensionPixelSize(d.CardView_android_minHeight, 0);
        typedArray0.recycle();
        CardView.j.initialize(a0, context0, colorStateList0, f, f1, (f1 > f2 ? f1 : f2));
    }

    public ColorStateList getCardBackgroundColor() {
        return CardView.j.getBackgroundColor(this.h);
    }

    public float getCardElevation() {
        return CardView.j.getElevation(this.h);
    }

    public int getContentPaddingBottom() {
        return this.f.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f.left;
    }

    public int getContentPaddingRight() {
        return this.f.right;
    }

    public int getContentPaddingTop() {
        return this.f.top;
    }

    public float getMaxCardElevation() {
        return CardView.j.getMaxElevation(this.h);
    }

    public boolean getPreventCornerOverlap() {
        return this.c;
    }

    public float getRadius() {
        return CardView.j.getRadius(this.h);
    }

    public boolean getUseCompatPadding() {
        return this.b;
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
    }

    public void setCardBackgroundColor(int v) {
        ColorStateList colorStateList0 = ColorStateList.valueOf(v);
        CardView.j.setBackgroundColor(this.h, colorStateList0);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList0) {
        CardView.j.setBackgroundColor(this.h, colorStateList0);
    }

    public void setCardElevation(float f) {
        CardView.j.setElevation(this.h, f);
    }

    public void setContentPadding(int v, int v1, int v2, int v3) {
        this.f.set(v, v1, v2, v3);
        CardView.j.updatePadding(this.h);
    }

    public void setMaxCardElevation(float f) {
        CardView.j.setMaxElevation(this.h, f);
    }

    @Override  // android.view.View
    public void setMinimumHeight(int v) {
        this.e = v;
        super.setMinimumHeight(v);
    }

    @Override  // android.view.View
    public void setMinimumWidth(int v) {
        this.d = v;
        super.setMinimumWidth(v);
    }

    @Override  // android.view.View
    public void setPadding(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public void setPaddingRelative(int v, int v1, int v2, int v3) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if(z != this.c) {
            this.c = z;
            CardView.j.onPreventCornerOverlapChanged(this.h);
        }
    }

    public void setRadius(float f) {
        CardView.j.setRadius(this.h, f);
    }

    public void setUseCompatPadding(boolean z) {
        if(this.b != z) {
            this.b = z;
            CardView.j.onCompatPaddingChanged(this.h);
        }
    }
}

