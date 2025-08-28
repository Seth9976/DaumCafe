package I1;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.collection.f;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import w0.t;
import y0.c;

public final class w extends n {
    public u c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;
    public static final PorterDuff.Mode k;

    static {
        w.k = PorterDuff.Mode.SRC_IN;
    }

    public w() {
        super();
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.c = new u();
    }

    public w(u u0) {
        super();
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.c = u0;
        this.d = this.a(u0.c, u0.d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0) {
        return colorStateList0 == null || porterDuff$Mode0 == null ? null : new PorterDuffColorFilter(colorStateList0.getColorForState(this.getState(), 0), porterDuff$Mode0);
    }

    @Override  // I1.n
    public void applyTheme(Resources.Theme resources$Theme0) {
        super.applyTheme(resources$Theme0);
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.canApplyTheme(drawable0);
        }
        return false;
    }

    @Override  // I1.n
    public void clearColorFilter() {
        super.clearColorFilter();
    }

    public static w create(Resources resources0, int v, Resources.Theme resources$Theme0) {
        w w0 = new w();
        w0.b = t.getDrawable(resources0, v, resources$Theme0);
        new v(w0.b.getConstantState());
        return w0;
    }

    public static w createFromXmlInner(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        w w0 = new w();
        w0.inflate(resources0, xmlPullParser0, attributeSet0, resources$Theme0);
        return w0;
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.draw(canvas0);
            return;
        }
        Rect rect0 = this.j;
        this.copyBounds(rect0);
        if(rect0.width() > 0 && rect0.height() > 0) {
            ColorFilter colorFilter0 = this.e;
            if(colorFilter0 == null) {
                colorFilter0 = this.d;
            }
            canvas0.getMatrix(this.i);
            this.i.getValues(this.h);
            float f = Math.abs(this.h[0]);
            float f1 = Math.abs(this.h[4]);
            if(Float.compare(Math.abs(this.h[1]), 0.0f) != 0 || Math.abs(this.h[3]) != 0.0f) {
                f = 1.0f;
                f1 = 1.0f;
            }
            int v = Math.min(0x800, ((int)(((float)rect0.width()) * f)));
            int v1 = Math.min(0x800, ((int)(((float)rect0.height()) * f1)));
            if(v > 0 && v1 > 0) {
                int v2 = canvas0.save();
                canvas0.translate(((float)rect0.left), ((float)rect0.top));
                if(this.isAutoMirrored() && c.getLayoutDirection(this) == 1) {
                    canvas0.translate(((float)rect0.width()), 0.0f);
                    canvas0.scale(-1.0f, 1.0f);
                }
                rect0.offsetTo(0, 0);
                this.c.createCachedBitmapIfNeeded(v, v1);
                if(!this.g) {
                    this.c.updateCachedBitmap(v, v1);
                }
                else if(!this.c.canReuseCache()) {
                    this.c.updateCachedBitmap(v, v1);
                    this.c.updateCacheStates();
                }
                this.c.drawCachedBitmapWithRootAlpha(canvas0, colorFilter0, rect0);
                canvas0.restoreToCount(v2);
            }
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b == null ? this.c.b.getRootAlpha() : c.getAlpha(this.b);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? super.getChangingConfigurations() | this.c.getChangingConfigurations() : drawable0.getChangingConfigurations();
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.b == null ? this.e : c.getColorFilter(this.b);
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if(this.b != null) {
            return new v(this.b.getConstantState());
        }
        u u0 = this.c;
        u0.a = this.getChangingConfigurations();
        return this.c;
    }

    @Override  // I1.n
    public Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.b == null ? ((int)this.c.b.i) : this.b.getIntrinsicHeight();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.b == null ? ((int)this.c.b.h) : this.b.getIntrinsicWidth();
    }

    @Override  // I1.n
    public int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override  // I1.n
    public int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.b == null ? -3 : this.b.getOpacity();
    }

    @Override  // I1.n
    public boolean getPadding(Rect rect0) {
        return super.getPadding(rect0);
    }

    public float getPixelSize() {
        u u0 = this.c;
        if(u0 != null) {
            I1.t t0 = u0.b;
            if(t0 != null) {
                float f = t0.h;
                if(f != 0.0f) {
                    float f1 = t0.i;
                    if(f1 != 0.0f) {
                        float f2 = t0.k;
                        if(f2 != 0.0f) {
                            return t0.j == 0.0f ? 1.0f : Math.min(t0.j / f, f2 / f1);
                        }
                    }
                }
            }
        }
        return 1.0f;
    }

    @Override  // I1.n
    public int[] getState() {
        return super.getState();
    }

    @Override  // I1.n
    public Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.inflate(resources0, xmlPullParser0, attributeSet0);
            return;
        }
        this.inflate(resources0, xmlPullParser0, attributeSet0, null);
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.inflate(drawable0, resources0, xmlPullParser0, attributeSet0, resources$Theme0);
            return;
        }
        u u0 = this.c;
        u0.b = new I1.t();
        TypedArray typedArray0 = w0.w.obtainAttributes(resources0, resources$Theme0, attributeSet0, a.a);
        u u1 = this.c;
        I1.t t0 = u1.b;
        int v = w0.w.getNamedInt(typedArray0, xmlPullParser0, "tintMode", 6, -1);
        PorterDuff.Mode porterDuff$Mode0 = PorterDuff.Mode.SRC_IN;
        switch(v) {
            case 3: {
                porterDuff$Mode0 = PorterDuff.Mode.SRC_OVER;
                break;
            }
            case 9: {
                porterDuff$Mode0 = PorterDuff.Mode.SRC_ATOP;
                break;
            }
            case 14: {
                porterDuff$Mode0 = PorterDuff.Mode.MULTIPLY;
                break;
            }
            case 15: {
                porterDuff$Mode0 = PorterDuff.Mode.SCREEN;
                break;
            }
            case 16: {
                porterDuff$Mode0 = PorterDuff.Mode.ADD;
            }
        }
        u1.d = porterDuff$Mode0;
        ColorStateList colorStateList0 = w0.w.getNamedColorStateList(typedArray0, xmlPullParser0, resources$Theme0, "tint", 1);
        if(colorStateList0 != null) {
            u1.c = colorStateList0;
        }
        u1.e = w0.w.getNamedBoolean(typedArray0, xmlPullParser0, "autoMirrored", 5, u1.e);
        t0.j = w0.w.getNamedFloat(typedArray0, xmlPullParser0, "viewportWidth", 7, t0.j);
        float f = w0.w.getNamedFloat(typedArray0, xmlPullParser0, "viewportHeight", 8, t0.k);
        t0.k = f;
        if(t0.j <= 0.0f) {
            throw new XmlPullParserException(typedArray0.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if(f <= 0.0f) {
            throw new XmlPullParserException(typedArray0.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        t0.h = typedArray0.getDimension(3, t0.h);
        float f1 = typedArray0.getDimension(2, t0.i);
        t0.i = f1;
        if(t0.h <= 0.0f) {
            throw new XmlPullParserException(typedArray0.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if(f1 <= 0.0f) {
            throw new XmlPullParserException(typedArray0.getPositionDescription() + "<vector> tag requires height > 0");
        }
        t0.setAlpha(w0.w.getNamedFloat(typedArray0, xmlPullParser0, "alpha", 4, t0.getAlpha()));
        String s = typedArray0.getString(0);
        if(s != null) {
            t0.m = s;
            t0.o.put(s, t0);
        }
        typedArray0.recycle();
        u0.a = this.getChangingConfigurations();
        u0.k = true;
        u u2 = this.c;
        I1.t t1 = u2.b;
        ArrayDeque arrayDeque0 = new ArrayDeque();
        arrayDeque0.push(t1.g);
        int v1 = xmlPullParser0.getEventType();
        int v2 = xmlPullParser0.getDepth();
        boolean z = true;
        while(v1 != 1 && (xmlPullParser0.getDepth() >= v2 + 1 || v1 != 3)) {
            switch(v1) {
                case 2: {
                    String s1 = xmlPullParser0.getName();
                    q q0 = (q)arrayDeque0.peek();
                    f f2 = t1.o;
                    if("path".equals(s1)) {
                        p p0 = new p();  // 初始化器: LI1/s;-><init>()V
                        p0.e = 0.0f;
                        p0.g = 1.0f;
                        p0.h = 1.0f;
                        p0.i = 0.0f;
                        p0.j = 1.0f;
                        p0.k = 0.0f;
                        p0.l = Paint.Cap.BUTT;
                        p0.m = Paint.Join.MITER;
                        p0.n = 4.0f;
                        p0.inflate(resources0, attributeSet0, resources$Theme0, xmlPullParser0);
                        q0.b.add(p0);
                        if(p0.getPathName() != null) {
                            f2.put(p0.getPathName(), p0);
                        }
                        u2.a = u2.a;
                        z = false;
                    }
                    else if("clip-path".equals(s1)) {
                        o o0 = new o();  // 初始化器: LI1/s;-><init>()V
                        o0.inflate(resources0, attributeSet0, resources$Theme0, xmlPullParser0);
                        q0.b.add(o0);
                        if(o0.getPathName() != null) {
                            f2.put(o0.getPathName(), o0);
                        }
                        u2.a = u2.a;
                    }
                    else if("group".equals(s1)) {
                        q q1 = new q();
                        q1.inflate(resources0, attributeSet0, resources$Theme0, xmlPullParser0);
                        q0.b.add(q1);
                        arrayDeque0.push(q1);
                        if(q1.getGroupName() != null) {
                            f2.put(q1.getGroupName(), q1);
                        }
                        u2.a = u2.a;
                    }
                    break;
                }
                case 3: {
                    if("group".equals(xmlPullParser0.getName())) {
                        arrayDeque0.pop();
                    }
                }
            }
            v1 = xmlPullParser0.next();
        }
        if(z) {
            throw new XmlPullParserException("no path defined");
        }
        this.d = this.a(u0.c, u0.d);
    }

    @Override  // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.invalidateSelf();
            return;
        }
        super.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.b == null ? this.c.e : c.isAutoMirrored(this.b);
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            return drawable0.isStateful();
        }
        if(!super.isStateful()) {
            u u0 = this.c;
            if(u0 == null) {
                return false;
            }
            if(!u0.isStateful()) {
                ColorStateList colorStateList0 = this.c.c;
                return colorStateList0 != null && colorStateList0.isStateful();
            }
        }
        return true;
    }

    @Override  // I1.n
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.mutate();
            return this;
        }
        if(!this.f && super.mutate() == this) {
            this.c = new u(this.c);
            this.f = true;
        }
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.setBounds(rect0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] arr_v) {
        boolean z;
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            return drawable0.setState(arr_v);
        }
        u u0 = this.c;
        ColorStateList colorStateList0 = u0.c;
        if(colorStateList0 == null) {
            z = false;
        }
        else {
            PorterDuff.Mode porterDuff$Mode0 = u0.d;
            if(porterDuff$Mode0 == null) {
                z = false;
            }
            else {
                this.d = this.a(colorStateList0, porterDuff$Mode0);
                this.invalidateSelf();
                z = true;
            }
        }
        if(u0.isStateful() && u0.onStateChanged(arr_v)) {
            this.invalidateSelf();
            return true;
        }
        return z;
    }

    @Override  // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable0, long v) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.scheduleSelf(runnable0, v);
            return;
        }
        super.scheduleSelf(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.setAlpha(v);
            return;
        }
        if(this.c.b.getRootAlpha() != v) {
            this.c.b.setRootAlpha(v);
            this.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setAutoMirrored(drawable0, z);
            return;
        }
        this.c.e = z;
    }

    @Override  // I1.n
    public void setChangingConfigurations(int v) {
        super.setChangingConfigurations(v);
    }

    @Override  // I1.n
    public void setColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
        super.setColorFilter(v, porterDuff$Mode0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.setColorFilter(colorFilter0);
            return;
        }
        this.e = colorFilter0;
        this.invalidateSelf();
    }

    @Override  // I1.n
    public void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override  // I1.n
    public void setHotspot(float f, float f1) {
        super.setHotspot(f, f1);
    }

    @Override  // I1.n
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
        super.setHotspotBounds(v, v1, v2, v3);
    }

    @Override  // I1.n
    public boolean setState(int[] arr_v) {
        return super.setState(arr_v);
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTint(int v) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setTint(drawable0, v);
            return;
        }
        this.setTintList(ColorStateList.valueOf(v));
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTintList(ColorStateList colorStateList0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setTintList(drawable0, colorStateList0);
            return;
        }
        u u0 = this.c;
        if(u0.c != colorStateList0) {
            u0.c = colorStateList0;
            this.d = this.a(colorStateList0, u0.d);
            this.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setTintMode(drawable0, porterDuff$Mode0);
            return;
        }
        u u0 = this.c;
        if(u0.d != porterDuff$Mode0) {
            u0.d = porterDuff$Mode0;
            this.d = this.a(u0.c, porterDuff$Mode0);
            this.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
        Drawable drawable0 = this.b;
        return drawable0 == null ? super.setVisible(z, z1) : drawable0.setVisible(z, z1);
    }

    @Override  // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.unscheduleSelf(runnable0);
            return;
        }
        super.unscheduleSelf(runnable0);
    }
}

