package f4;

import Ab.k;
import X4.b;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import com.kakao.adfit.n.A;
import j4.Y;
import j4.a;
import java.util.Collections;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

public final class c extends View implements t {
    public int A;
    public long B;
    public int C;
    public Rect D;
    public static final int DEFAULT_AD_MARKER_COLOR = 0xB2FFFF00;
    public static final int DEFAULT_AD_MARKER_WIDTH_DP = 4;
    public static final int DEFAULT_BAR_HEIGHT_DP = 4;
    public static final int DEFAULT_BUFFERED_COLOR = 0xCCFFFFFF;
    public static final int DEFAULT_PLAYED_AD_MARKER_COLOR = 0x33FFFF00;
    public static final int DEFAULT_PLAYED_COLOR = -1;
    public static final int DEFAULT_SCRUBBER_COLOR = -1;
    public static final int DEFAULT_SCRUBBER_DISABLED_SIZE_DP = 0;
    public static final int DEFAULT_SCRUBBER_DRAGGED_SIZE_DP = 16;
    public static final int DEFAULT_SCRUBBER_ENABLED_SIZE_DP = 12;
    public static final int DEFAULT_TOUCH_TARGET_HEIGHT_DP = 26;
    public static final int DEFAULT_UNPLAYED_COLOR = 0x33FFFFFF;
    public final ValueAnimator E;
    public float F;
    public boolean G;
    public long H;
    public long I;
    public long J;
    public long K;
    public int L;
    public long[] M;
    public boolean[] N;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Drawable l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final StringBuilder u;
    public final Formatter v;
    public final k w;
    public final CopyOnWriteArraySet x;
    public final Point y;
    public final float z;

    public c(Context context0) {
        this(context0, null);
    }

    public c(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public c(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, attributeSet0);
    }

    public c(Context context0, AttributeSet attributeSet0, int v, AttributeSet attributeSet1) {
        super(context0, attributeSet0, v);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        this.e = new Rect();
        Paint paint0 = new Paint();
        this.f = paint0;
        Paint paint1 = new Paint();
        this.g = paint1;
        Paint paint2 = new Paint();
        this.h = paint2;
        Paint paint3 = new Paint();
        this.i = paint3;
        Paint paint4 = new Paint();
        this.j = paint4;
        Paint paint5 = new Paint();
        this.k = paint5;
        paint5.setAntiAlias(true);
        this.x = new CopyOnWriteArraySet();
        this.y = new Point();
        DisplayMetrics displayMetrics0 = context0.getResources().getDisplayMetrics();
        this.z = displayMetrics0.density;
        this.t = (int)(-50.0f * displayMetrics0.density + 0.5f);
        int v1 = (int)(4.0f * displayMetrics0.density + 0.5f);
        int v2 = (int)(26.0f * displayMetrics0.density + 0.5f);
        int v3 = (int)(4.0f * displayMetrics0.density + 0.5f);
        int v4 = (int)(12.0f * displayMetrics0.density + 0.5f);
        int v5 = (int)(0.0f * displayMetrics0.density + 0.5f);
        int v6 = (int)(16.0f * displayMetrics0.density + 0.5f);
        if(attributeSet1 == null) {
            this.m = v1;
            this.n = v2;
            this.o = v3;
            this.p = v4;
            this.q = v5;
            this.r = v6;
            paint0.setColor(-1);
            paint5.setColor(-1);
            paint1.setColor(0xCCFFFFFF);
            paint2.setColor(0x33FFFFFF);
            paint3.setColor(0xB2FFFF00);
            paint4.setColor(0x33FFFF00);
            this.l = null;
        }
        else {
            TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet1, q.DefaultTimeBar, 0, 0);
            try {
                Drawable drawable0 = typedArray0.getDrawable(q.DefaultTimeBar_scrubber_drawable);
                this.l = drawable0;
                if(drawable0 != null) {
                    if(Y.SDK_INT >= 23) {
                        drawable0.setLayoutDirection(this.getLayoutDirection());
                    }
                    v2 = Math.max(drawable0.getMinimumHeight(), v2);
                }
                this.m = typedArray0.getDimensionPixelSize(q.DefaultTimeBar_bar_height, v1);
                this.n = typedArray0.getDimensionPixelSize(q.DefaultTimeBar_touch_target_height, v2);
                this.o = typedArray0.getDimensionPixelSize(q.DefaultTimeBar_ad_marker_width, v3);
                this.p = typedArray0.getDimensionPixelSize(q.DefaultTimeBar_scrubber_enabled_size, v4);
                this.q = typedArray0.getDimensionPixelSize(q.DefaultTimeBar_scrubber_disabled_size, v5);
                this.r = typedArray0.getDimensionPixelSize(q.DefaultTimeBar_scrubber_dragged_size, v6);
                int v7 = typedArray0.getInt(q.DefaultTimeBar_played_color, -1);
                int v8 = typedArray0.getInt(q.DefaultTimeBar_scrubber_color, -1);
                int v9 = typedArray0.getInt(q.DefaultTimeBar_buffered_color, 0xCCFFFFFF);
                int v10 = typedArray0.getInt(q.DefaultTimeBar_unplayed_color, 0x33FFFFFF);
                int v11 = typedArray0.getInt(q.DefaultTimeBar_ad_marker_color, 0xB2FFFF00);
                int v12 = typedArray0.getInt(q.DefaultTimeBar_played_ad_marker_color, 0x33FFFF00);
                paint0.setColor(v7);
                paint5.setColor(v8);
                paint1.setColor(v9);
                paint2.setColor(v10);
                paint3.setColor(v11);
                paint4.setColor(v12);
            }
            catch(Throwable throwable0) {
                typedArray0.recycle();
                throw throwable0;
            }
            typedArray0.recycle();
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        this.u = stringBuilder0;
        this.v = new Formatter(stringBuilder0, Locale.getDefault());
        this.w = new k(this, 28);
        Drawable drawable1 = this.l;
        this.s = drawable1 == null ? (Math.max(this.q, Math.max(this.p, this.r)) + 1) / 2 : (drawable1.getMinimumWidth() + 1) / 2;
        this.F = 1.0f;
        ValueAnimator valueAnimator0 = new ValueAnimator();
        this.E = valueAnimator0;
        valueAnimator0.addUpdateListener(new b(this, 3));
        this.I = 0x8000000000000001L;
        this.B = 0x8000000000000001L;
        this.A = 20;
        this.setFocusable(true);
        if(this.getImportantForAccessibility() == 0) {
            this.setImportantForAccessibility(1);
        }
    }

    public static int a(float f, int v) [...] // Inlined contents

    @Override  // f4.t
    public void addListener(s s0) {
        this.x.add(s0);
    }

    public final boolean b(long v) {
        long v1 = this.I;
        if(Long.compare(v1, 0L) <= 0) {
            return false;
        }
        long v2 = this.G ? this.H : this.J;
        long v3 = Y.constrainValue(v2 + v, 0L, v1);
        if(v3 == v2) {
            return false;
        }
        if(this.G) {
            this.f(v3);
        }
        else {
            this.c(v3);
        }
        this.e();
        return true;
    }

    public final void c(long v) {
        this.H = v;
        this.G = true;
        this.setPressed(true);
        ViewParent viewParent0 = this.getParent();
        if(viewParent0 != null) {
            viewParent0.requestDisallowInterceptTouchEvent(true);
        }
        for(Object object0: this.x) {
            ((f)(((s)object0))).onScrubStart(this, v);
        }
    }

    public final void d(boolean z) {
        this.removeCallbacks(this.w);
        this.G = false;
        this.setPressed(false);
        ViewParent viewParent0 = this.getParent();
        if(viewParent0 != null) {
            viewParent0.requestDisallowInterceptTouchEvent(false);
        }
        this.invalidate();
        for(Object object0: this.x) {
            ((f)(((s)object0))).onScrubStop(this, this.H, z);
        }
    }

    @Override  // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if(this.l != null && this.l.isStateful() && this.l.setState(this.getDrawableState())) {
            this.invalidate();
        }
    }

    public final void e() {
        Rect rect0 = this.d;
        Rect rect1 = this.c;
        rect0.set(rect1);
        Rect rect2 = this.e;
        rect2.set(rect1);
        long v = this.G ? this.H : this.J;
        if(this.I > 0L) {
            long v1 = (long)rect1.width();
            rect0.right = Math.min(rect1.left + ((int)(v1 * this.K / this.I)), rect1.right);
            long v2 = ((long)rect1.width()) * v;
            rect2.right = Math.min(rect1.left + ((int)(v2 / this.I)), rect1.right);
        }
        else {
            rect0.right = rect1.left;
            rect2.right = rect1.left;
        }
        this.invalidate(this.b);
    }

    public final void f(long v) {
        if(this.H == v) {
            return;
        }
        this.H = v;
        for(Object object0: this.x) {
            ((f)(((s)object0))).onScrubMove(this, v);
        }
    }

    private long getPositionIncrement() {
        long v = this.B;
        if(v == 0x8000000000000001L) {
            return this.I == 0x8000000000000001L ? 0L : this.I / ((long)this.A);
        }
        return v;
    }

    @Override  // f4.t
    public long getPreferredUpdateDelay() {
        int v = (int)(((float)this.c.width()) / this.z);
        if(v != 0) {
            return this.I == 0L || this.I == 0x8000000000000001L ? 0x7FFFFFFFFFFFFFFFL : this.I / ((long)v);
        }
        return 0x7FFFFFFFFFFFFFFFL;
    }

    private String getProgressText() {
        return Y.getStringForTime(this.u, this.v, this.J);
    }

    private long getScrubberPosition() {
        return this.c.width() <= 0 || this.I == 0x8000000000000001L ? 0L : ((long)this.e.width()) * this.I / ((long)this.c.width());
    }

    public void hideScrubber() {
        this.hideScrubber(0L);
    }

    public void hideScrubber(long v) {
        ValueAnimator valueAnimator0 = this.E;
        if(valueAnimator0.isStarted()) {
            valueAnimator0.cancel();
        }
        valueAnimator0.setFloatValues(new float[]{this.F, 0.0f});
        valueAnimator0.setDuration(v);
        valueAnimator0.start();
    }

    @Override  // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        int v16;
        canvas0.save();
        Rect rect0 = this.c;
        int v = rect0.height();
        int v1 = rect0.centerY() - v / 2;
        int v2 = v1 + v;
        Paint paint0 = this.h;
        Rect rect1 = this.e;
        if(Long.compare(this.I, 0L) <= 0) {
            canvas0.drawRect(((float)rect0.left), ((float)v1), ((float)rect0.right), ((float)v2), paint0);
        }
        else {
            int v3 = this.d.left;
            int v4 = this.d.right;
            int v5 = Math.max(Math.max(rect0.left, v4), rect1.right);
            int v6 = rect0.right;
            if(v5 < v6) {
                canvas0.drawRect(((float)v5), ((float)v1), ((float)v6), ((float)v2), paint0);
            }
            int v7 = Math.max(v3, rect1.right);
            if(v4 > v7) {
                canvas0.drawRect(((float)v7), ((float)v1), ((float)v4), ((float)v2), this.g);
            }
            if(rect1.width() > 0) {
                canvas0.drawRect(((float)rect1.left), ((float)v1), ((float)rect1.right), ((float)v2), this.f);
            }
            if(this.L != 0) {
                Object object0 = a.checkNotNull(this.M);
                Object object1 = a.checkNotNull(this.N);
                int v8 = this.o;
                for(int v9 = 0; v9 < this.L; ++v9) {
                    long v10 = Y.constrainValue(((long[])object0)[v9], 0L, this.I);
                    int v11 = ((int)(((long)rect0.width()) * v10 / this.I)) - v8 / 2;
                    int v12 = rect0.left;
                    int v13 = Math.min(rect0.width() - v8, Math.max(0, v11)) + v12;
                    canvas0.drawRect(((float)v13), ((float)v1), ((float)(v13 + v8)), ((float)v2), (((boolean[])object1)[v9] ? this.j : this.i));
                }
            }
        }
        if(this.I > 0L) {
            int v14 = Y.constrainValue(rect1.right, rect1.left, rect0.right);
            int v15 = rect1.centerY();
            Drawable drawable0 = this.l;
            if(drawable0 == null) {
                if(this.G || this.isFocused()) {
                    v16 = this.r;
                }
                else if(this.isEnabled()) {
                    v16 = this.p;
                }
                else {
                    v16 = this.q;
                }
                canvas0.drawCircle(((float)v14), ((float)v15), ((float)(((int)(((float)v16) * this.F / 2.0f)))), this.k);
            }
            else {
                int v17 = (int)(((float)drawable0.getIntrinsicWidth()) * this.F);
                int v18 = ((int)(((float)drawable0.getIntrinsicHeight()) * this.F)) / 2;
                drawable0.setBounds(v14 - v17 / 2, v15 - v18, v14 + v17 / 2, v15 + v18);
                drawable0.draw(canvas0);
            }
        }
        canvas0.restore();
    }

    @Override  // android.view.View
    public final void onFocusChanged(boolean z, int v, Rect rect0) {
        super.onFocusChanged(z, v, rect0);
        if(this.G && !z) {
            this.d(false);
        }
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        if(accessibilityEvent0.getEventType() == 4) {
            accessibilityEvent0.getText().add(this.getProgressText());
        }
        accessibilityEvent0.setClassName("android.widget.SeekBar");
    }

    @Override  // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo0.setContentDescription(this.getProgressText());
        if(this.I <= 0L) {
            return;
        }
        if(Y.SDK_INT >= 21) {
            accessibilityNodeInfo0.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo0.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            return;
        }
        accessibilityNodeInfo0.addAction(0x1000);
        accessibilityNodeInfo0.addAction(0x2000);
    }

    @Override  // android.view.View
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        if(this.isEnabled()) {
            long v1 = this.getPositionIncrement();
            if(v == 66) {
            label_10:
                if(this.G) {
                    this.d(false);
                    return true;
                }
            }
            else {
                switch(v) {
                    case 21: {
                        v1 = -v1;
                        goto label_6;
                    }
                    case 22: {
                    label_6:
                        if(this.b(v1)) {
                            this.removeCallbacks(this.w);
                            this.postDelayed(this.w, 1000L);
                            return true;
                        }
                        break;
                    }
                    case 23: {
                        goto label_10;
                    }
                    default: {
                        return super.onKeyDown(v, keyEvent0);
                    }
                }
            }
        }
        return super.onKeyDown(v, keyEvent0);
    }

    @Override  // android.view.View
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = v2 - v;
        int v5 = v3 - v1;
        int v6 = (v5 - this.n) / 2;
        int v7 = this.getPaddingLeft();
        int v8 = this.getPaddingRight();
        int v9 = (this.n - this.m) / 2 + v6;
        this.b.set(v7, v6, v4 - v8, this.n + v6);
        this.c.set(this.b.left + this.s, v9, this.b.right - this.s, this.m + v9);
        if(Y.SDK_INT >= 29 && (this.D == null || this.D.width() != v4 || this.D.height() != v5)) {
            Rect rect0 = new Rect(0, 0, v4, v5);
            this.D = rect0;
            A.s(this, Collections.singletonList(rect0));
        }
        this.e();
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v1);
        int v3 = View.MeasureSpec.getSize(v1);
        int v4 = this.n;
        if(v2 == 0) {
            v3 = v4;
        }
        else if(v2 != 0x40000000) {
            v3 = Math.min(v4, v3);
        }
        this.setMeasuredDimension(View.MeasureSpec.getSize(v), v3);
        if(this.l != null && this.l.isStateful() && this.l.setState(this.getDrawableState())) {
            this.invalidate();
        }
    }

    @Override  // android.view.View
    public void onRtlPropertiesChanged(int v) {
        if(this.l != null && Y.SDK_INT >= 23 && this.l.setLayoutDirection(v)) {
            this.invalidate();
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z = false;
        if(this.isEnabled() && this.I > 0L) {
            int v = (int)motionEvent0.getX();
            int v1 = (int)motionEvent0.getY();
            this.y.set(v, v1);
            int v2 = this.y.x;
            int v3 = this.y.y;
            int v4 = motionEvent0.getAction();
            Rect rect0 = this.e;
            Rect rect1 = this.c;
            switch(v4) {
                case 0: {
                    if(this.b.contains(((int)(((float)v2))), ((int)(((float)v3))))) {
                        rect0.right = Y.constrainValue(((int)(((float)v2))), rect1.left, rect1.right);
                        this.c(this.getScrubberPosition());
                        this.e();
                        this.invalidate();
                        return true;
                    }
                    break;
                }
                case 2: {
                    if(this.G) {
                        if(v3 < this.t) {
                            rect0.right = Y.constrainValue(((int)(((float)((v2 - this.C) / 3 + this.C)))), rect1.left, rect1.right);
                        }
                        else {
                            this.C = v2;
                            rect0.right = Y.constrainValue(((int)(((float)v2))), rect1.left, rect1.right);
                        }
                        this.f(this.getScrubberPosition());
                        this.e();
                        this.invalidate();
                        return true;
                    }
                    break;
                }
                case 1: 
                case 3: {
                    if(this.G) {
                        if(motionEvent0.getAction() == 3) {
                            z = true;
                        }
                        this.d(z);
                        return true;
                    }
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    @Override  // android.view.View
    public boolean performAccessibilityAction(int v, Bundle bundle0) {
        if(super.performAccessibilityAction(v, bundle0)) {
            return true;
        }
        if(Long.compare(this.I, 0L) <= 0) {
            return false;
        }
        switch(v) {
            case 0x1000: {
                if(this.b(this.getPositionIncrement())) {
                    this.d(false);
                }
                break;
            }
            case 0x2000: {
                if(this.b(-this.getPositionIncrement())) {
                    this.d(false);
                }
                break;
            }
            default: {
                return false;
            }
        }
        this.sendAccessibilityEvent(4);
        return true;
    }

    @Override  // f4.t
    public void removeListener(s s0) {
        this.x.remove(s0);
    }

    @Override  // f4.t
    public void setAdGroupTimesMs(long[] arr_v, boolean[] arr_z, int v) {
        a.checkArgument(v == 0 || arr_v != null && arr_z != null);
        this.L = v;
        this.M = arr_v;
        this.N = arr_z;
        this.e();
    }

    public void setAdMarkerColor(int v) {
        this.i.setColor(v);
        this.invalidate(this.b);
    }

    public void setBufferedColor(int v) {
        this.g.setColor(v);
        this.invalidate(this.b);
    }

    @Override  // f4.t
    public void setBufferedPosition(long v) {
        this.K = v;
        this.e();
    }

    @Override  // f4.t
    public void setDuration(long v) {
        this.I = v;
        if(this.G && v == 0x8000000000000001L) {
            this.d(true);
        }
        this.e();
    }

    @Override  // android.view.View, f4.t
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if(this.G && !z) {
            this.d(true);
        }
    }

    @Override  // f4.t
    public void setKeyCountIncrement(int v) {
        a.checkArgument(v > 0);
        this.A = v;
        this.B = 0x8000000000000001L;
    }

    @Override  // f4.t
    public void setKeyTimeIncrement(long v) {
        a.checkArgument(v > 0L);
        this.A = -1;
        this.B = v;
    }

    public void setPlayedAdMarkerColor(int v) {
        this.j.setColor(v);
        this.invalidate(this.b);
    }

    public void setPlayedColor(int v) {
        this.f.setColor(v);
        this.invalidate(this.b);
    }

    @Override  // f4.t
    public void setPosition(long v) {
        this.J = v;
        this.setContentDescription(this.getProgressText());
        this.e();
    }

    public void setScrubberColor(int v) {
        this.k.setColor(v);
        this.invalidate(this.b);
    }

    public void setUnplayedColor(int v) {
        this.h.setColor(v);
        this.invalidate(this.b);
    }

    public void showScrubber() {
        this.showScrubber(0L);
    }

    public void showScrubber(long v) {
        ValueAnimator valueAnimator0 = this.E;
        if(valueAnimator0.isStarted()) {
            valueAnimator0.cancel();
        }
        valueAnimator0.setFloatValues(new float[]{this.F, 1.0f});
        valueAnimator0.setDuration(v);
        valueAnimator0.start();
    }
}

