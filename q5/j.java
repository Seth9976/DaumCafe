package q5;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region.Op;
import android.graphics.Region;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.util.f;
import d5.b;
import java.util.BitSet;
import p5.a;
import y0.l;

public class j extends Drawable implements F, l {
    public static final int SHADOW_COMPAT_MODE_ALWAYS = 2;
    public static final int SHADOW_COMPAT_MODE_DEFAULT = 0;
    public static final int SHADOW_COMPAT_MODE_NEVER = 1;
    public i b;
    public final C[] c;
    public final C[] d;
    public final BitSet e;
    public boolean f;
    public final Matrix g;
    public final Path h;
    public final Path i;
    public final RectF j;
    public final RectF k;
    public final Region l;
    public final Region m;
    public p n;
    public final Paint o;
    public final Paint p;
    public final a q;
    public final g r;
    public final s s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public int v;
    public final RectF w;
    public boolean x;
    public static final Paint y;

    static {
        Paint paint0 = new Paint(1);
        j.y = paint0;
        paint0.setColor(-1);
        paint0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public j() {
        this(new p());
    }

    public j(Context context0, AttributeSet attributeSet0, int v, int v1) {
        this(p.builder(context0, attributeSet0, v, v1).build());
    }

    @Deprecated
    public j(E e0) {
        this(e0);
    }

    public j(i i0) {
        super();
        this.c = new C[4];
        this.d = new C[4];
        this.e = new BitSet(8);
        this.g = new Matrix();
        this.h = new Path();
        this.i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Region();
        this.m = new Region();
        Paint paint0 = new Paint(1);
        this.o = paint0;
        Paint paint1 = new Paint(1);
        this.p = paint1;
        this.q = new a();
        this.s = Looper.getMainLooper().getThread() == Thread.currentThread() ? s.getInstance() : new s();
        this.w = new RectF();
        this.x = true;
        this.b = i0;
        paint1.setStyle(Paint.Style.STROKE);
        paint0.setStyle(Paint.Style.FILL);
        this.j();
        this.i(this.getState());
        this.r = new g(this);
    }

    public j(p p0) {
        this(new i(p0, null));
    }

    public final void a(RectF rectF0, Path path0) {
        this.s.calculatePath(this.b.a, this.b.j, rectF0, this.r, path0);
        if(this.b.i != 1.0f) {
            this.g.reset();
            float f = this.b.i;
            float f1 = rectF0.width();
            float f2 = rectF0.height();
            this.g.setScale(f, f, f1 / 2.0f, f2 / 2.0f);
            path0.transform(this.g);
        }
        path0.computeBounds(this.w, true);
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0, Paint paint0, boolean z) {
        if(colorStateList0 != null && porterDuff$Mode0 != null) {
            int v = colorStateList0.getColorForState(this.getState(), 0);
            if(z) {
                v = this.c(v);
            }
            this.v = v;
            return new PorterDuffColorFilter(v, porterDuff$Mode0);
        }
        if(z) {
            int v1 = paint0.getColor();
            int v2 = this.c(v1);
            this.v = v2;
            return v2 == v1 ? null : new PorterDuffColorFilter(v2, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    public final int c(int v) {
        g5.a a0 = this.b.b;
        return a0 == null ? v : a0.compositeOverlayIfNeeded(v, this.getParentAbsoluteElevation() + this.getZ());
    }

    public static j createWithElevationOverlay(Context context0) {
        return j.createWithElevationOverlay(context0, 0.0f);
    }

    public static j createWithElevationOverlay(Context context0, float f) {
        return j.createWithElevationOverlay(context0, f, null);
    }

    public static j createWithElevationOverlay(Context context0, float f, ColorStateList colorStateList0) {
        if(colorStateList0 == null) {
            colorStateList0 = ColorStateList.valueOf(b.getColor(context0, O4.b.colorSurface, j.class.getSimpleName()));
        }
        j j0 = new j();
        j0.initializeElevationOverlay(context0);
        j0.setFillColor(colorStateList0);
        j0.setElevation(f);
        return j0;
    }

    public final void d(Canvas canvas0) {
        if(this.e.cardinality() > 0) {
            Log.w("j", "Compatibility shadow requested but can\'t be drawn for all operations in this shape.");
        }
        Path path0 = this.h;
        a a0 = this.q;
        if(this.b.r != 0) {
            canvas0.drawPath(path0, a0.getShadowPaint());
        }
        for(int v = 0; v < 4; ++v) {
            this.c[v].draw(a0, this.b.q, canvas0);
            this.d[v].draw(a0, this.b.q, canvas0);
        }
        if(this.x) {
            int v1 = this.getShadowOffsetX();
            int v2 = this.getShadowOffsetY();
            canvas0.translate(((float)(-v1)), ((float)(-v2)));
            canvas0.drawPath(path0, j.y);
            canvas0.translate(((float)v1), ((float)v2));
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        float f = 0.0f;
        Paint paint0 = this.o;
        paint0.setColorFilter(this.t);
        int v = paint0.getAlpha();
        paint0.setAlpha((this.b.l + (this.b.l >>> 7)) * v >>> 8);
        Paint paint1 = this.p;
        paint1.setColorFilter(this.u);
        paint1.setStrokeWidth(this.b.k);
        int v1 = paint1.getAlpha();
        paint1.setAlpha((this.b.l + (this.b.l >>> 7)) * v1 >>> 8);
        Path path0 = this.h;
        if(this.f) {
            p p0 = this.getShapeAppearanceModel().withTransformedCornerSizes(new h(-(this.h() ? paint1.getStrokeWidth() / 2.0f : 0.0f)));
            this.n = p0;
            float f1 = this.b.j;
            RectF rectF0 = this.k;
            rectF0.set(this.g());
            if(this.h()) {
                f = paint1.getStrokeWidth() / 2.0f;
            }
            rectF0.inset(f, f);
            this.s.calculatePath(p0, f1, rectF0, this.i);
            this.a(this.g(), path0);
            this.f = false;
        }
        int v2 = this.b.p;
        if(v2 != 1 && this.b.q > 0 && (v2 == 2 || this.requiresCompatShadow())) {
            canvas0.save();
            canvas0.translate(((float)this.getShadowOffsetX()), ((float)this.getShadowOffsetY()));
            if(this.x) {
                RectF rectF1 = this.w;
                int v3 = (int)(rectF1.width() - ((float)this.getBounds().width()));
                int v4 = (int)(rectF1.height() - ((float)this.getBounds().height()));
                if(v3 < 0 || v4 < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                int v5 = (int)rectF1.width();
                int v6 = this.b.q * 2 + v5 + v3;
                int v7 = (int)rectF1.height();
                Bitmap bitmap0 = Bitmap.createBitmap(v6, this.b.q * 2 + v7 + v4, Bitmap.Config.ARGB_8888);
                Canvas canvas1 = new Canvas(bitmap0);
                float f2 = (float)(this.getBounds().left - this.b.q - v3);
                float f3 = (float)(this.getBounds().top - this.b.q - v4);
                canvas1.translate(-f2, -f3);
                this.d(canvas1);
                canvas0.drawBitmap(bitmap0, f2, f3, null);
                bitmap0.recycle();
            }
            else {
                this.d(canvas0);
            }
            canvas0.restore();
        }
        i i0 = this.b;
        if(i0.u == Paint.Style.FILL_AND_STROKE || i0.u == Paint.Style.FILL) {
            this.e(canvas0, paint0, path0, i0.a, this.g());
        }
        if(this.h()) {
            this.f(canvas0);
        }
        paint0.setAlpha(v);
        paint1.setAlpha(v1);
    }

    public final void e(Canvas canvas0, Paint paint0, Path path0, p p0, RectF rectF0) {
        if(p0.isRoundRect(rectF0)) {
            float f = p0.getTopRightCornerSize().getCornerSize(rectF0) * this.b.j;
            canvas0.drawRoundRect(rectF0, f, f, paint0);
            return;
        }
        canvas0.drawPath(path0, paint0);
    }

    public void f(Canvas canvas0) {
        p p0 = this.n;
        this.k.set(this.g());
        float f = this.h() ? this.p.getStrokeWidth() / 2.0f : 0.0f;
        this.k.inset(f, f);
        this.e(canvas0, this.p, this.i, p0, this.k);
    }

    public final RectF g() {
        Rect rect0 = this.getBounds();
        this.j.set(rect0);
        return this.j;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.l;
    }

    public float getBottomLeftCornerResolvedSize() {
        return this.b.a.getBottomLeftCornerSize().getCornerSize(this.g());
    }

    public float getBottomRightCornerResolvedSize() {
        return this.b.a.getBottomRightCornerSize().getCornerSize(this.g());
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.b;
    }

    public float getElevation() {
        return this.b.n;
    }

    public ColorStateList getFillColor() {
        return this.b.c;
    }

    public float getInterpolation() {
        return this.b.j;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override  // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline0) {
        if(this.b.p == 2) {
            return;
        }
        if(this.isRoundRect()) {
            float f = this.getTopLeftCornerResolvedSize() * this.b.j;
            outline0.setRoundRect(this.getBounds(), f);
            return;
        }
        this.a(this.g(), this.h);
        f5.a.setOutlineToPath(outline0, this.h);
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect0) {
        Rect rect1 = this.b.h;
        if(rect1 != null) {
            rect0.set(rect1);
            return true;
        }
        return super.getPadding(rect0);
    }

    public Paint.Style getPaintStyle() {
        return this.b.u;
    }

    public float getParentAbsoluteElevation() {
        return this.b.m;
    }

    @Deprecated
    public void getPathForSize(int v, int v1, Path path0) {
        RectF rectF0 = new RectF(0.0f, 0.0f, ((float)v), ((float)v1));
        this.s.calculatePath(this.b.a, this.b.j, rectF0, this.r, path0);
    }

    public int getResolvedTintColor() {
        return this.v;
    }

    public float getScale() {
        return this.b.i;
    }

    public int getShadowCompatRotation() {
        return this.b.s;
    }

    public int getShadowCompatibilityMode() {
        return this.b.p;
    }

    @Deprecated
    public int getShadowElevation() {
        return (int)this.getElevation();
    }

    public int getShadowOffsetX() {
        return (int)(Math.sin(Math.toRadians(this.b.s)) * ((double)this.b.r));
    }

    public int getShadowOffsetY() {
        return (int)(Math.cos(Math.toRadians(this.b.s)) * ((double)this.b.r));
    }

    public int getShadowRadius() {
        return this.b.q;
    }

    public int getShadowVerticalOffset() {
        return this.b.r;
    }

    @Override  // q5.F
    public p getShapeAppearanceModel() {
        return this.b.a;
    }

    @Deprecated
    public E getShapedViewModel() {
        p p0 = this.getShapeAppearanceModel();
        return p0 instanceof E ? ((E)p0) : null;
    }

    public ColorStateList getStrokeColor() {
        return this.b.d;
    }

    public ColorStateList getStrokeTintList() {
        return this.b.e;
    }

    public float getStrokeWidth() {
        return this.b.k;
    }

    public ColorStateList getTintList() {
        return this.b.f;
    }

    public float getTopLeftCornerResolvedSize() {
        return this.b.a.getTopLeftCornerSize().getCornerSize(this.g());
    }

    public float getTopRightCornerResolvedSize() {
        return this.b.a.getTopRightCornerSize().getCornerSize(this.g());
    }

    public float getTranslationZ() {
        return this.b.o;
    }

    @Override  // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect rect0 = this.getBounds();
        this.l.set(rect0);
        this.a(this.g(), this.h);
        this.m.setPath(this.h, this.l);
        this.l.op(this.m, Region.Op.DIFFERENCE);
        return this.l;
    }

    public float getZ() {
        return this.getTranslationZ() + this.getElevation();
    }

    public final boolean h() {
        Paint.Style paint$Style0 = this.b.u;
        return (paint$Style0 == Paint.Style.FILL_AND_STROKE || paint$Style0 == Paint.Style.STROKE) && this.p.getStrokeWidth() > 0.0f;
    }

    public final boolean i(int[] arr_v) {
        boolean z;
        if(this.b.c == null) {
            z = false;
        }
        else {
            Paint paint0 = this.o;
            int v = paint0.getColor();
            int v1 = this.b.c.getColorForState(arr_v, v);
            if(v == v1) {
                z = false;
            }
            else {
                paint0.setColor(v1);
                z = true;
            }
        }
        if(this.b.d != null) {
            Paint paint1 = this.p;
            int v2 = paint1.getColor();
            int v3 = this.b.d.getColorForState(arr_v, v2);
            if(v2 != v3) {
                paint1.setColor(v3);
                return true;
            }
        }
        return z;
    }

    public void initializeElevationOverlay(Context context0) {
        i i0 = this.b;
        i0.b = new g5.a(context0);
        this.k();
    }

    @Override  // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f = true;
        super.invalidateSelf();
    }

    public boolean isElevationOverlayEnabled() {
        g5.a a0 = this.b.b;
        return a0 != null && a0.isThemeElevationOverlayEnabled();
    }

    public boolean isElevationOverlayInitialized() {
        return this.b.b != null;
    }

    public boolean isPointInTransparentRegion(int v, int v1) {
        return this.getTransparentRegion().contains(v, v1);
    }

    public boolean isRoundRect() {
        return this.b.a.isRoundRect(this.g());
    }

    @Deprecated
    public boolean isShadowEnabled() {
        return this.b.p == 0 || this.b.p == 2;
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if(!super.isStateful()) {
            ColorStateList colorStateList0 = this.b.f;
            if(colorStateList0 == null || !colorStateList0.isStateful()) {
                ColorStateList colorStateList1 = this.b.e;
                if(colorStateList1 == null || !colorStateList1.isStateful()) {
                    ColorStateList colorStateList2 = this.b.d;
                    if(colorStateList2 == null || !colorStateList2.isStateful()) {
                        ColorStateList colorStateList3 = this.b.c;
                        return colorStateList3 != null && colorStateList3.isStateful();
                    }
                }
            }
        }
        return true;
    }

    public final boolean j() {
        PorterDuffColorFilter porterDuffColorFilter0 = this.t;
        PorterDuffColorFilter porterDuffColorFilter1 = this.u;
        this.t = this.b(this.b.f, this.b.g, this.o, true);
        this.u = this.b(this.b.e, this.b.g, this.p, false);
        i i0 = this.b;
        if(i0.t) {
            int v = i0.f.getColorForState(this.getState(), 0);
            this.q.setShadowColor(v);
        }
        return !f.equals(porterDuffColorFilter0, this.t) || !f.equals(porterDuffColorFilter1, this.u);
    }

    public final void k() {
        float f = this.getZ();
        this.b.q = (int)Math.ceil(0.75f * f);
        this.b.r = (int)Math.ceil(f * 0.25f);
        this.j();
        super.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.b = new i(this.b);
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect0) {
        this.f = true;
        super.onBoundsChange(rect0);
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] arr_v) {
        boolean z = this.i(arr_v) || this.j();
        if(z) {
            this.invalidateSelf();
        }
        return z;
    }

    public boolean requiresCompatShadow() {
        int v = Build.VERSION.SDK_INT;
        return !this.isRoundRect() && !this.h.isConvex() && v < 29;
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        i i0 = this.b;
        if(i0.l != v) {
            i0.l = v;
            super.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.b.getClass();
        super.invalidateSelf();
    }

    public void setCornerSize(float f) {
        this.setShapeAppearanceModel(this.b.a.withCornerSize(f));
    }

    public void setCornerSize(c c0) {
        this.setShapeAppearanceModel(this.b.a.withCornerSize(c0));
    }

    public void setEdgeIntersectionCheckEnable(boolean z) {
        this.s.l = z;
    }

    public void setElevation(float f) {
        i i0 = this.b;
        if(i0.n != f) {
            i0.n = f;
            this.k();
        }
    }

    public void setFillColor(ColorStateList colorStateList0) {
        i i0 = this.b;
        if(i0.c != colorStateList0) {
            i0.c = colorStateList0;
            this.onStateChange(this.getState());
        }
    }

    public void setInterpolation(float f) {
        i i0 = this.b;
        if(i0.j != f) {
            i0.j = f;
            this.f = true;
            this.invalidateSelf();
        }
    }

    public void setPadding(int v, int v1, int v2, int v3) {
        i i0 = this.b;
        if(i0.h == null) {
            i0.h = new Rect();
        }
        this.b.h.set(v, v1, v2, v3);
        this.invalidateSelf();
    }

    public void setPaintStyle(Paint.Style paint$Style0) {
        this.b.u = paint$Style0;
        super.invalidateSelf();
    }

    public void setParentAbsoluteElevation(float f) {
        i i0 = this.b;
        if(i0.m != f) {
            i0.m = f;
            this.k();
        }
    }

    public void setScale(float f) {
        i i0 = this.b;
        if(i0.i != f) {
            i0.i = f;
            this.invalidateSelf();
        }
    }

    public void setShadowBitmapDrawingEnable(boolean z) {
        this.x = z;
    }

    public void setShadowColor(int v) {
        this.q.setShadowColor(v);
        this.b.t = false;
        super.invalidateSelf();
    }

    public void setShadowCompatRotation(int v) {
        i i0 = this.b;
        if(i0.s != v) {
            i0.s = v;
            super.invalidateSelf();
        }
    }

    public void setShadowCompatibilityMode(int v) {
        i i0 = this.b;
        if(i0.p != v) {
            i0.p = v;
            super.invalidateSelf();
        }
    }

    @Deprecated
    public void setShadowElevation(int v) {
        this.setElevation(((float)v));
    }

    @Deprecated
    public void setShadowEnabled(boolean z) {
        this.setShadowCompatibilityMode(!z);
    }

    @Deprecated
    public void setShadowRadius(int v) {
        this.b.q = v;
    }

    public void setShadowVerticalOffset(int v) {
        i i0 = this.b;
        if(i0.r != v) {
            i0.r = v;
            super.invalidateSelf();
        }
    }

    @Override  // q5.F
    public void setShapeAppearanceModel(p p0) {
        this.b.a = p0;
        this.invalidateSelf();
    }

    @Deprecated
    public void setShapedViewModel(E e0) {
        this.setShapeAppearanceModel(e0);
    }

    public void setStroke(float f, int v) {
        this.setStrokeWidth(f);
        this.setStrokeColor(ColorStateList.valueOf(v));
    }

    public void setStroke(float f, ColorStateList colorStateList0) {
        this.setStrokeWidth(f);
        this.setStrokeColor(colorStateList0);
    }

    public void setStrokeColor(ColorStateList colorStateList0) {
        i i0 = this.b;
        if(i0.d != colorStateList0) {
            i0.d = colorStateList0;
            this.onStateChange(this.getState());
        }
    }

    public void setStrokeTint(int v) {
        this.setStrokeTint(ColorStateList.valueOf(v));
    }

    public void setStrokeTint(ColorStateList colorStateList0) {
        this.b.e = colorStateList0;
        this.j();
        super.invalidateSelf();
    }

    public void setStrokeWidth(float f) {
        this.b.k = f;
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTint(int v) {
        this.setTintList(ColorStateList.valueOf(v));
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTintList(ColorStateList colorStateList0) {
        this.b.f = colorStateList0;
        this.j();
        super.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
        i i0 = this.b;
        if(i0.g != porterDuff$Mode0) {
            i0.g = porterDuff$Mode0;
            this.j();
            super.invalidateSelf();
        }
    }

    public void setTranslationZ(float f) {
        i i0 = this.b;
        if(i0.o != f) {
            i0.o = f;
            this.k();
        }
    }

    public void setUseTintColorForShadow(boolean z) {
        i i0 = this.b;
        if(i0.t != z) {
            i0.t = z;
            this.invalidateSelf();
        }
    }

    public void setZ(float f) {
        this.setTranslationZ(f - this.getElevation());
    }
}

