package s7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;

public class b extends ImageView {
    public final RectF b;
    public final RectF c;
    public final Matrix d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public int h;
    public int i;
    public int j;
    public Bitmap k;
    public BitmapShader l;
    public int m;
    public int n;
    public float o;
    public float p;
    public ColorFilter q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public static final ImageView.ScaleType v;
    public static final Bitmap.Config w;

    static {
        b.v = ImageView.ScaleType.CENTER_CROP;
        b.w = Bitmap.Config.ARGB_8888;
    }

    public b(Context context0) {
        super(context0);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Matrix();
        this.e = new Paint();
        this.f = new Paint();
        this.g = new Paint();
        this.h = 0xFF000000;
        this.i = 0;
        this.j = 0;
        this.a();
    }

    public b(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public b(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Matrix();
        this.e = new Paint();
        this.f = new Paint();
        this.g = new Paint();
        this.h = 0xFF000000;
        this.i = 0;
        this.j = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, c.CircleImageView, v, 0);
        this.i = typedArray0.getDimensionPixelSize(c.CircleImageView_civ_border_width, 0);
        this.h = typedArray0.getColor(c.CircleImageView_civ_border_color, 0xFF000000);
        this.t = typedArray0.getBoolean(c.CircleImageView_civ_border_overlay, false);
        this.j = typedArray0.getColor(c.CircleImageView_civ_circle_background_color, 0);
        typedArray0.recycle();
        this.a();
    }

    public final void a() {
        super.setScaleType(b.v);
        this.r = true;
        this.setOutlineProvider(new a(this));
        if(this.s) {
            this.c();
            this.s = false;
        }
    }

    public final void b() {
        Bitmap bitmap0 = null;
        if(this.u) {
            this.k = null;
        }
        else {
            Drawable drawable0 = this.getDrawable();
            if(drawable0 != null) {
                if(drawable0 instanceof BitmapDrawable) {
                    bitmap0 = ((BitmapDrawable)drawable0).getBitmap();
                }
                else {
                    try {
                        Bitmap bitmap1 = drawable0 instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, b.w) : Bitmap.createBitmap(drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight(), b.w);
                        Canvas canvas0 = new Canvas(bitmap1);
                        drawable0.setBounds(0, 0, canvas0.getWidth(), canvas0.getHeight());
                        drawable0.draw(canvas0);
                        bitmap0 = bitmap1;
                        goto label_17;
                    }
                    catch(Exception exception0) {
                    }
                    exception0.printStackTrace();
                }
            }
        label_17:
            this.k = bitmap0;
        }
        this.c();
    }

    public final void c() {
        float f6;
        float f5;
        if(!this.r) {
            this.s = true;
            return;
        }
        if(this.getWidth() == 0 && this.getHeight() == 0) {
            return;
        }
        if(this.k == null) {
            this.invalidate();
            return;
        }
        this.l = new BitmapShader(this.k, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        Paint paint0 = this.e;
        paint0.setAntiAlias(true);
        paint0.setDither(true);
        paint0.setFilterBitmap(true);
        paint0.setShader(this.l);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setAntiAlias(true);
        this.f.setColor(this.h);
        this.f.setStrokeWidth(((float)this.i));
        this.g.setStyle(Paint.Style.FILL);
        this.g.setAntiAlias(true);
        this.g.setColor(this.j);
        this.n = this.k.getHeight();
        this.m = this.k.getWidth();
        int v = this.getWidth() - this.getPaddingLeft() - this.getPaddingRight();
        int v1 = this.getHeight() - this.getPaddingTop() - this.getPaddingBottom();
        int v2 = Math.min(v, v1);
        float f = ((float)(v - v2)) / 2.0f + ((float)this.getPaddingLeft());
        float f1 = ((float)(v1 - v2)) / 2.0f + ((float)this.getPaddingTop());
        RectF rectF0 = new RectF(f, f1, f + ((float)v2), ((float)v2) + f1);
        this.c.set(rectF0);
        this.p = Math.min((this.c.height() - ((float)this.i)) / 2.0f, (this.c.width() - ((float)this.i)) / 2.0f);
        RectF rectF1 = this.b;
        rectF1.set(this.c);
        if(!this.t) {
            int v3 = this.i;
            if(v3 > 0) {
                float f2 = ((float)v3) - 1.0f;
                rectF1.inset(f2, f2);
            }
        }
        this.o = Math.min(rectF1.height() / 2.0f, rectF1.width() / 2.0f);
        paint0.setColorFilter(this.q);
        Matrix matrix0 = this.d;
        matrix0.set(null);
        float f3 = (float)this.m;
        float f4 = 0.0f;
        if(Float.compare(rectF1.height() * f3, rectF1.width() * ((float)this.n)) > 0) {
            f5 = rectF1.height() / ((float)this.n);
            f6 = 0.0f;
            f4 = (rectF1.width() - ((float)this.m) * f5) * 0.5f;
        }
        else {
            f5 = rectF1.width() / ((float)this.m);
            f6 = (rectF1.height() - ((float)this.n) * f5) * 0.5f;
        }
        matrix0.setScale(f5, f5);
        matrix0.postTranslate(((float)(((int)(f4 + 0.5f)))) + rectF1.left, ((float)(((int)(f6 + 0.5f)))) + rectF1.top);
        this.l.setLocalMatrix(matrix0);
        this.invalidate();
    }

    public int getBorderColor() {
        return this.h;
    }

    public int getBorderWidth() {
        return this.i;
    }

    public int getCircleBackgroundColor() {
        return this.j;
    }

    @Override  // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.q;
    }

    @Override  // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return b.v;
    }

    public boolean isBorderOverlay() {
        return this.t;
    }

    public boolean isDisableCircularTransformation() {
        return this.u;
    }

    @Override  // android.widget.ImageView
    public final void onDraw(Canvas canvas0) {
        if(this.u) {
            super.onDraw(canvas0);
            return;
        }
        if(this.k == null) {
            return;
        }
        RectF rectF0 = this.b;
        if(this.j != 0) {
            canvas0.drawCircle(rectF0.centerX(), rectF0.centerY(), this.o, this.g);
        }
        canvas0.drawCircle(rectF0.centerX(), rectF0.centerY(), this.o, this.e);
        if(this.i > 0) {
            canvas0.drawCircle(this.c.centerX(), this.c.centerY(), this.p, this.f);
        }
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.c();
    }

    @Override  // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(this.u) {
            return super.onTouchEvent(motionEvent0);
        }
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        RectF rectF0 = this.c;
        if(!rectF0.isEmpty()) {
            double f2 = Math.pow(f - rectF0.centerX(), 2.0);
            return Math.pow(f1 - rectF0.centerY(), 2.0) + f2 <= Math.pow(this.p, 2.0) ? super.onTouchEvent(motionEvent0) : false;
        }
        return super.onTouchEvent(motionEvent0);
    }

    @Override  // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if(z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int v) {
        if(v == this.h) {
            return;
        }
        this.h = v;
        this.f.setColor(v);
        this.invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if(z == this.t) {
            return;
        }
        this.t = z;
        this.c();
    }

    public void setBorderWidth(int v) {
        if(v == this.i) {
            return;
        }
        this.i = v;
        this.c();
    }

    public void setCircleBackgroundColor(int v) {
        if(v == this.j) {
            return;
        }
        this.j = v;
        this.g.setColor(v);
        this.invalidate();
    }

    public void setCircleBackgroundColorResource(int v) {
        this.setCircleBackgroundColor(this.getContext().getResources().getColor(v));
    }

    @Override  // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter0) {
        if(colorFilter0 == this.q) {
            return;
        }
        this.q = colorFilter0;
        Paint paint0 = this.e;
        if(paint0 != null) {
            paint0.setColorFilter(colorFilter0);
        }
        this.invalidate();
    }

    public void setDisableCircularTransformation(boolean z) {
        if(this.u == z) {
            return;
        }
        this.u = z;
        this.b();
    }

    @Override  // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap0) {
        super.setImageBitmap(bitmap0);
        this.b();
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
        super.setImageDrawable(drawable0);
        this.b();
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
        super.setImageResource(v);
        this.b();
    }

    @Override  // android.widget.ImageView
    public void setImageURI(Uri uri0) {
        super.setImageURI(uri0);
        this.b();
    }

    @Override  // android.view.View
    public void setPadding(int v, int v1, int v2, int v3) {
        super.setPadding(v, v1, v2, v3);
        this.c();
    }

    @Override  // android.view.View
    public void setPaddingRelative(int v, int v1, int v2, int v3) {
        super.setPaddingRelative(v, v1, v2, v3);
        this.c();
    }

    @Override  // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
        if(imageView$ScaleType0 != b.v) {
            throw new IllegalArgumentException("ScaleType " + imageView$ScaleType0 + " not supported.");
        }
    }
}

