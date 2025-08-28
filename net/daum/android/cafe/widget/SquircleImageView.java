package net.daum.android.cafe.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path.Direction;
import android.graphics.Path.FillType;
import android.graphics.Path;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.common.util.UnitConversionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.b1;
import xd.w;
import xd.x;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u0004\u0010\u000BJ\u0010\u0010\u0018\u001A\u00020\u00192\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007J\u000E\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\nJ\u000E\u0010\u001C\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\nJ(\u0010\u001D\u001A\u00020\u00192\u0006\u0010\u001E\u001A\u00020\n2\u0006\u0010\u001F\u001A\u00020\n2\u0006\u0010 \u001A\u00020\n2\u0006\u0010!\u001A\u00020\nH\u0014J\u0018\u0010\"\u001A\u00020\u00192\u0006\u0010#\u001A\u00020\n2\u0006\u0010$\u001A\u00020\nH\u0002J\u0010\u0010%\u001A\u00020\u00192\u0006\u0010&\u001A\u00020\'H\u0014R\u000E\u0010\f\u001A\u00020\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/widget/SquircleImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "maskPaint", "Landroid/graphics/Paint;", "borderPaint", "maskPath", "Landroid/graphics/Path;", "fillPath", "borderPath", "borderWidth", "", "fillColor", "fillPaint", "borderColor", "init", "", "setBorderColor", "color", "setFillColor", "onSizeChanged", "w", "h", "oldw", "oldh", "updatePath", "width", "height", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SquircleImageView extends AppCompatImageView {
    public static final int $stable;
    public static final w Companion;
    public final Paint b;
    public final Paint c;
    public final Path d;
    public final Path e;
    public final Path f;
    public float g;
    public int h;
    public final Paint i;
    public int j;

    static {
        SquircleImageView.Companion = new w(null);
        SquircleImageView.$stable = 8;
    }

    public SquircleImageView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null);
    }

    public SquircleImageView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0);
    }

    public SquircleImageView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = new Paint();
        this.c = new Paint();
        this.d = new Path();
        this.e = new Path();
        this.f = new Path();
        this.g = UnitConversionKt.dp2px(0.5f);
        this.i = new Paint();
        this.init(attributeSet0);
    }

    public final void init(AttributeSet attributeSet0) {
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.SquircleBorderImageView);
            A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
            this.h = typedArray0.getColor(b1.SquircleBorderImageView_squircle_fillColor, 0);
            this.j = typedArray0.getColor(b1.SquircleBorderImageView_squircle_borderColor, 0);
            this.g = typedArray0.getDimension(b1.SquircleBorderImageView_squircle_borderWidth, this.g);
            typedArray0.recycle();
        }
        if(this.h != 0) {
            this.i.setStyle(Paint.Style.FILL);
            this.i.setAntiAlias(true);
            this.i.setColor(this.h);
        }
        this.b.setAntiAlias(true);
        this.b.setColor(0xFF000000);
        PorterDuffXfermode porterDuffXfermode0 = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.b.setXfermode(porterDuffXfermode0);
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setColor(this.j);
        this.c.setStrokeWidth(this.g);
    }

    @Override  // android.widget.ImageView
    public final void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        int v = this.getWidth();
        int v1 = this.getHeight();
        if(this.h != 0) {
            canvas0.drawPath(this.e, this.i);
        }
        int v2 = canvas0.saveLayer(0.0f, 0.0f, ((float)v), ((float)v1), null);
        super.onDraw(canvas0);
        canvas0.drawPath(this.d, this.b);
        canvas0.restoreToCount(v2);
        canvas0.drawPath(this.f, this.c);
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        if(v != 0 && v1 != 0) {
            Path path0 = x.getSquircleProfilePath(0);
            Path path1 = this.d;
            path1.reset();
            path1.set(path0);
            Path path2 = this.f;
            path2.reset();
            path2.set(path0);
            Path path3 = this.e;
            if(this.h != 0) {
                path3.reset();
                path3.set(path0);
            }
            x.makeScale(path1, ((float)v), ((float)v1), 0.0f);
            if(this.h != 0) {
                x.makeScale(path3, ((float)v), ((float)v1), 0.0f);
            }
            x.makeScale(path2, ((float)v) - this.g, ((float)v1) - this.g, this.g / 2.0f);
            path1.setFillType(Path.FillType.EVEN_ODD);
            path1.addRect(new RectF(-2.0f, -2.0f, ((float)v), ((float)v1)), Path.Direction.CW);
        }
    }

    public final void setBorderColor(int v) {
        this.j = v;
        this.c.setColor(v);
    }

    public final void setFillColor(int v) {
        this.h = v;
        this.i.setColor(v);
    }
}

