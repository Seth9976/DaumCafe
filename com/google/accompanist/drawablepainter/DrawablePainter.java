package com.google.accompanist.drawablepainter;

import O.r;
import U7.a;
import W7.d;
import Z7.B;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.p1;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.f;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class DrawablePainter extends Painter implements p1 {
    public static final int $stable = 8;
    public final Drawable g;
    public final D0 h;
    public final D0 i;
    public final l j;

    public DrawablePainter(Drawable drawable0) {
        A.checkNotNullParameter(drawable0, "drawable");
        super();
        this.g = drawable0;
        this.h = S1.mutableStateOf$default(0, null, 2, null);
        this.i = S1.mutableStateOf$default(r.box-impl(c.access$getIntrinsicSize(drawable0)), null, 2, null);
        this.j = n.lazy(new a() {
            {
                DrawablePainter.this = drawablePainter0;
                super(0);
            }

            public final b invoke() {
                return new b(DrawablePainter.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        if(drawable0.getIntrinsicWidth() >= 0 && drawable0.getIntrinsicHeight() >= 0) {
            drawable0.setBounds(0, 0, drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight());
        }
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        int v = B.coerceIn(d.roundToInt(f * 255.0f), 0, 0xFF);
        this.g.setAlpha(v);
        return true;
    }

    public static final int access$getDrawInvalidateTick(DrawablePainter drawablePainter0) {
        return ((Number)drawablePainter0.h.getValue()).intValue();
    }

    public static final void access$setDrawInvalidateTick(DrawablePainter drawablePainter0, int v) {
        drawablePainter0.h.setValue(v);
    }

    public static final void access$setDrawableIntrinsicSize-uvyYCjk(DrawablePainter drawablePainter0, long v) {
        r r0 = r.box-impl(v);
        drawablePainter0.i.setValue(r0);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        ColorFilter colorFilter0 = d00 == null ? null : f.asAndroidColorFilter(d00);
        this.g.setColorFilter(colorFilter0);
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void c(LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(layoutDirection0, "layoutDirection");
        int v = com.google.accompanist.drawablepainter.a.$EnumSwitchMapping$0[layoutDirection0.ordinal()];
        int v1 = 1;
        if(v == 1) {
            v1 = 0;
        }
        else if(v != 2) {
            throw new NoWhenBranchMatchedException();
        }
        this.g.setLayoutDirection(v1);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        A.checkNotNullParameter(drawScope0, "<this>");
        T t0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getCanvas();
        ((Number)this.h.getValue()).intValue();
        int v = d.roundToInt(r.getWidth-impl(drawScope0.getSize-NH-jbRc()));
        int v1 = d.roundToInt(r.getHeight-impl(drawScope0.getSize-NH-jbRc()));
        this.g.setBounds(0, 0, v, v1);
        try {
            t0.save();
            Canvas canvas0 = e.getNativeCanvas(t0);
            this.g.draw(canvas0);
        }
        catch(Throwable throwable0) {
            t0.restore();
            throw throwable0;
        }
        t0.restore();
    }

    public final Drawable getDrawable() {
        return this.g;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        return ((r)this.i.getValue()).unbox-impl();
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        this.onForgotten();
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        Drawable drawable0 = this.g;
        if(drawable0 instanceof Animatable) {
            ((Animatable)drawable0).stop();
        }
        drawable0.setVisible(false, false);
        drawable0.setCallback(null);
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        Drawable.Callback drawable$Callback0 = (Drawable.Callback)this.j.getValue();
        Drawable drawable0 = this.g;
        drawable0.setCallback(drawable$Callback0);
        drawable0.setVisible(true, true);
        if(drawable0 instanceof Animatable) {
            ((Animatable)drawable0).start();
        }
    }
}

