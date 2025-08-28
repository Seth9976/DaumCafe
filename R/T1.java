package r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import k.a;
import l.d;

public final class t1 extends LinearLayout {
    public d b;
    public AppCompatTextView c;
    public AppCompatImageView d;
    public View e;
    public final v1 f;

    public t1(v1 v10, Context context0, d d0, boolean z) {
        this.f = v10;
        super(context0, null, a.actionBarTabStyle);
        this.b = d0;
        T1 t10 = T1.obtainStyledAttributes(context0, null, new int[]{0x10100D4}, a.actionBarTabStyle, 0);
        if(t10.hasValue(0)) {
            this.setBackgroundDrawable(t10.getDrawable(0));
        }
        t10.recycle();
        if(z) {
            this.setGravity(0x800013);
        }
        this.update();
    }

    public void bindTab(d d0) {
        this.b = d0;
        this.update();
    }

    public d getTab() {
        return this.b;
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    @Override  // android.widget.LinearLayout
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        v1 v10 = this.f;
        if(v10.g > 0) {
            int v2 = this.getMeasuredWidth();
            int v3 = v10.g;
            if(v2 > v3) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(v3, 0x40000000), v1);
            }
        }
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
        boolean z1 = this.isSelected() != z;
        super.setSelected(z);
        if(z1 && z) {
            this.sendAccessibilityEvent(4);
        }
    }

    public void update() {
        d d0 = this.b;
        View view0 = d0.getCustomView();
        CharSequence charSequence0 = null;
        if(view0 == null) {
            View view1 = this.e;
            if(view1 != null) {
                this.removeView(view1);
                this.e = null;
            }
            Drawable drawable0 = d0.getIcon();
            CharSequence charSequence1 = d0.getText();
            if(drawable0 == null) {
                AppCompatImageView appCompatImageView2 = this.d;
                if(appCompatImageView2 != null) {
                    appCompatImageView2.setVisibility(8);
                    this.d.setImageDrawable(null);
                }
            }
            else {
                if(this.d == null) {
                    AppCompatImageView appCompatImageView1 = new AppCompatImageView(this.getContext());
                    LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, -2);
                    linearLayout$LayoutParams0.gravity = 16;
                    appCompatImageView1.setLayoutParams(linearLayout$LayoutParams0);
                    this.addView(appCompatImageView1, 0);
                    this.d = appCompatImageView1;
                }
                this.d.setImageDrawable(drawable0);
                this.d.setVisibility(0);
            }
            boolean z = TextUtils.isEmpty(charSequence1);
            if(z) {
                AppCompatTextView appCompatTextView2 = this.c;
                if(appCompatTextView2 != null) {
                    appCompatTextView2.setVisibility(8);
                    this.c.setText(null);
                }
            }
            else {
                if(this.c == null) {
                    AppCompatTextView appCompatTextView1 = new AppCompatTextView(this.getContext(), null, a.actionBarTabTextStyle);
                    appCompatTextView1.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams linearLayout$LayoutParams1 = new LinearLayout.LayoutParams(-2, -2);
                    linearLayout$LayoutParams1.gravity = 16;
                    appCompatTextView1.setLayoutParams(linearLayout$LayoutParams1);
                    this.addView(appCompatTextView1);
                    this.c = appCompatTextView1;
                }
                this.c.setText(charSequence1);
                this.c.setVisibility(0);
            }
            AppCompatImageView appCompatImageView3 = this.d;
            if(appCompatImageView3 != null) {
                appCompatImageView3.setContentDescription(d0.getContentDescription());
            }
            if(z) {
                charSequence0 = d0.getContentDescription();
            }
            h2.setTooltipText(this, charSequence0);
        }
        else {
            ViewParent viewParent0 = view0.getParent();
            if(viewParent0 != this) {
                if(viewParent0 != null) {
                    ((ViewGroup)viewParent0).removeView(view0);
                }
                this.addView(view0);
            }
            this.e = view0;
            AppCompatTextView appCompatTextView0 = this.c;
            if(appCompatTextView0 != null) {
                appCompatTextView0.setVisibility(8);
            }
            AppCompatImageView appCompatImageView0 = this.d;
            if(appCompatImageView0 != null) {
                appCompatImageView0.setVisibility(8);
                this.d.setImageDrawable(null);
            }
        }
    }
}

