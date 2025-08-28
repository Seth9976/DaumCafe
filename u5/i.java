package u5;

import a6.d;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View.MeasureSpec;
import android.view.View;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import androidx.core.view.G0;
import com.google.android.material.internal.V;
import com.google.android.material.tabs.TabLayout;

public final class i extends LinearLayout {
    public ValueAnimator b;
    public final TabLayout c;
    public static final int d;

    public i(TabLayout tabLayout0, Context context0) {
        this.c = tabLayout0;
        super(context0);
        this.setWillNotDraw(false);
    }

    public final void a(int v) {
        TabLayout tabLayout0 = this.c;
        if(tabLayout0.V != 0 && (tabLayout0.getTabSelectedIndicator().getBounds().left != -1 || tabLayout0.getTabSelectedIndicator().getBounds().right != -1)) {
            return;
        }
        View view0 = this.getChildAt(v);
        Drawable drawable0 = tabLayout0.p;
        tabLayout0.J.getClass();
        RectF rectF0 = d.a(tabLayout0, view0);
        drawable0.setBounds(((int)rectF0.left), drawable0.getBounds().top, ((int)rectF0.right), drawable0.getBounds().bottom);
        tabLayout0.b = v;
    }

    public final void b(int v) {
        Rect rect0 = this.c.p.getBounds();
        this.c.p.setBounds(rect0.left, 0, rect0.right, v);
        this.requestLayout();
    }

    public final void c(View view0, float f, View view1) {
        TabLayout tabLayout0 = this.c;
        if(view0 == null || view0.getWidth() <= 0) {
            tabLayout0.p.setBounds(-1, tabLayout0.p.getBounds().top, -1, tabLayout0.p.getBounds().bottom);
        }
        else {
            tabLayout0.J.b(tabLayout0, view0, view1, f, tabLayout0.p);
        }
        G0.postInvalidateOnAnimation(this);
    }

    public final void d(int v, int v1, boolean z) {
        TabLayout tabLayout0 = this.c;
        if(tabLayout0.b == v) {
            return;
        }
        View view0 = this.getChildAt(tabLayout0.getSelectedTabPosition());
        View view1 = this.getChildAt(v);
        if(view1 == null) {
            this.a(tabLayout0.getSelectedTabPosition());
            return;
        }
        tabLayout0.b = v;
        h h0 = new h(this, view0, view1);
        if(z) {
            ValueAnimator valueAnimator0 = new ValueAnimator();
            this.b = valueAnimator0;
            valueAnimator0.setInterpolator(tabLayout0.K);
            valueAnimator0.setDuration(((long)v1));
            valueAnimator0.setFloatValues(new float[]{0.0f, 1.0f});
            valueAnimator0.addUpdateListener(h0);
            valueAnimator0.start();
            return;
        }
        this.b.removeAllUpdateListeners();
        this.b.addUpdateListener(h0);
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        TabLayout tabLayout0 = this.c;
        int v = tabLayout0.p.getBounds().height();
        if(v < 0) {
            v = tabLayout0.p.getIntrinsicHeight();
        }
        int v1 = 0;
        int v2 = tabLayout0.C;
        if(v2 == 0) {
            v1 = this.getHeight() - v;
            v = this.getHeight();
        }
        else {
            switch(v2) {
                case 1: {
                    v1 = (this.getHeight() - v) / 2;
                    v = (this.getHeight() + v) / 2;
                    break;
                }
                case 2: {
                    break;
                }
                case 3: {
                    v = this.getHeight();
                    break;
                }
                default: {
                    v = 0;
                }
            }
        }
        if(tabLayout0.p.getBounds().width() > 0) {
            Rect rect0 = tabLayout0.p.getBounds();
            tabLayout0.p.setBounds(rect0.left, v1, rect0.right, v);
            tabLayout0.p.draw(canvas0);
        }
        super.draw(canvas0);
    }

    @Override  // android.widget.LinearLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        TabLayout tabLayout0 = this.c;
        if(this.b != null && this.b.isRunning()) {
            this.d(tabLayout0.getSelectedTabPosition(), -1, false);
            return;
        }
        if(tabLayout0.b == -1) {
            tabLayout0.b = tabLayout0.getSelectedTabPosition();
        }
        this.a(tabLayout0.b);
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(View.MeasureSpec.getMode(v) != 0x40000000) {
            return;
        }
        TabLayout tabLayout0 = this.c;
        int v2 = 1;
        if(tabLayout0.A == 1 || tabLayout0.D == 2) {
            int v3 = this.getChildCount();
            int v6 = 0;
            for(int v5 = 0; v5 < v3; ++v5) {
                View view0 = this.getChildAt(v5);
                if(view0.getVisibility() == 0) {
                    v6 = Math.max(v6, view0.getMeasuredWidth());
                }
            }
            if(v6 <= 0) {
                return;
            }
            int v7 = (int)V.dpToPx(this.getContext(), 16);
            if(v6 * v3 <= this.getMeasuredWidth() - v7 * 2) {
                int v8 = 0;
                for(int v4 = 0; v4 < v3; ++v4) {
                    LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)this.getChildAt(v4).getLayoutParams();
                    if(linearLayout$LayoutParams0.width != v6 || linearLayout$LayoutParams0.weight != 0.0f) {
                        linearLayout$LayoutParams0.width = v6;
                        linearLayout$LayoutParams0.weight = 0.0f;
                        v8 = 1;
                    }
                }
                v2 = v8;
            }
            else {
                tabLayout0.A = 0;
                tabLayout0.l(false);
            }
            if(v2 != 0) {
                super.onMeasure(v, v1);
            }
        }
    }

    @Override  // android.widget.LinearLayout
    public void onRtlPropertiesChanged(int v) {
        super.onRtlPropertiesChanged(v);
    }
}

