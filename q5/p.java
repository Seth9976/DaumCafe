package q5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

public class p {
    public static final c PILL;
    public d a;
    public d b;
    public d c;
    public d d;
    public c e;
    public c f;
    public c g;
    public c h;
    public f i;
    public f j;
    public f k;
    public f l;

    static {
        p.PILL = new l(0.5f);
    }

    public p() {
        super();
        this.a = new m();
        this.b = new m();
        this.c = new m();
        this.d = new m();
        this.e = new a(0.0f);
        this.f = new a(0.0f);
        this.g = new a(0.0f);
        this.h = new a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
    }

    public static n a(Context context0, int v, int v1, c c0) {
        n n0;
        ContextThemeWrapper contextThemeWrapper0 = new ContextThemeWrapper(context0, v);
        if(v1 != 0) {
            contextThemeWrapper0 = new ContextThemeWrapper(contextThemeWrapper0, v1);
        }
        TypedArray typedArray0 = contextThemeWrapper0.obtainStyledAttributes(O4.l.ShapeAppearance);
        try {
            int v2 = typedArray0.getInt(O4.l.ShapeAppearance_cornerFamily, 0);
            int v3 = typedArray0.getInt(O4.l.ShapeAppearance_cornerFamilyTopLeft, v2);
            int v4 = typedArray0.getInt(O4.l.ShapeAppearance_cornerFamilyTopRight, v2);
            int v5 = typedArray0.getInt(O4.l.ShapeAppearance_cornerFamilyBottomRight, v2);
            int v6 = typedArray0.getInt(O4.l.ShapeAppearance_cornerFamilyBottomLeft, v2);
            c c1 = p.b(typedArray0, O4.l.ShapeAppearance_cornerSize, c0);
            c c2 = p.b(typedArray0, O4.l.ShapeAppearance_cornerSizeTopLeft, c1);
            c c3 = p.b(typedArray0, O4.l.ShapeAppearance_cornerSizeTopRight, c1);
            c c4 = p.b(typedArray0, O4.l.ShapeAppearance_cornerSizeBottomRight, c1);
            c c5 = p.b(typedArray0, O4.l.ShapeAppearance_cornerSizeBottomLeft, c1);
            n0 = new n().setTopLeftCorner(v3, c2).setTopRightCorner(v4, c3).setBottomRightCorner(v5, c4).setBottomLeftCorner(v6, c5);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        return n0;
    }

    public static c b(TypedArray typedArray0, int v, c c0) {
        TypedValue typedValue0 = typedArray0.peekValue(v);
        if(typedValue0 == null) {
            return c0;
        }
        int v1 = typedValue0.type;
        if(v1 == 5) {
            return new a(((float)TypedValue.complexToDimensionPixelSize(typedValue0.data, typedArray0.getResources().getDisplayMetrics())));
        }
        return v1 == 6 ? new l(typedValue0.getFraction(1.0f, 1.0f)) : c0;
    }

    public static n builder() {
        return new n();
    }

    public static n builder(Context context0, int v, int v1) {
        return p.a(context0, v, v1, new a(0.0f));
    }

    public static n builder(Context context0, AttributeSet attributeSet0, int v, int v1) {
        return p.builder(context0, attributeSet0, v, v1, 0);
    }

    public static n builder(Context context0, AttributeSet attributeSet0, int v, int v1, int v2) {
        return p.builder(context0, attributeSet0, v, v1, new a(((float)v2)));
    }

    public static n builder(Context context0, AttributeSet attributeSet0, int v, int v1, c c0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, O4.l.MaterialShape, v, v1);
        int v2 = typedArray0.getResourceId(O4.l.MaterialShape_shapeAppearance, 0);
        int v3 = typedArray0.getResourceId(O4.l.MaterialShape_shapeAppearanceOverlay, 0);
        typedArray0.recycle();
        return p.a(context0, v2, v3, c0);
    }

    public f getBottomEdge() {
        return this.k;
    }

    public d getBottomLeftCorner() {
        return this.d;
    }

    public c getBottomLeftCornerSize() {
        return this.h;
    }

    public d getBottomRightCorner() {
        return this.c;
    }

    public c getBottomRightCornerSize() {
        return this.g;
    }

    public f getLeftEdge() {
        return this.l;
    }

    public f getRightEdge() {
        return this.j;
    }

    public f getTopEdge() {
        return this.i;
    }

    public d getTopLeftCorner() {
        return this.a;
    }

    public c getTopLeftCornerSize() {
        return this.e;
    }

    public d getTopRightCorner() {
        return this.b;
    }

    public c getTopRightCornerSize() {
        return this.f;
    }

    // 去混淆评级： 低(36)
    public boolean isRoundRect(RectF rectF0) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float f = this.e.getCornerSize(rectF0);
        return z && (this.f.getCornerSize(rectF0) == f && this.h.getCornerSize(rectF0) == f && this.g.getCornerSize(rectF0) == f) && (this.b instanceof m && this.a instanceof m && this.c instanceof m && this.d instanceof m);
    }

    public n toBuilder() {
        return new n(this);
    }

    public p withCornerSize(float f) {
        return this.toBuilder().setAllCornerSizes(f).build();
    }

    public p withCornerSize(c c0) {
        return this.toBuilder().setAllCornerSizes(c0).build();
    }

    public p withTransformedCornerSizes(o o0) {
        return this.toBuilder().setTopLeftCornerSize(((h)o0).apply(this.getTopLeftCornerSize())).setTopRightCornerSize(((h)o0).apply(this.getTopRightCornerSize())).setBottomLeftCornerSize(((h)o0).apply(this.getBottomLeftCornerSize())).setBottomRightCornerSize(((h)o0).apply(this.getBottomRightCornerSize())).build();
    }
}

