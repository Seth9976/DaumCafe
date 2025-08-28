package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import k.j;
import q.E;
import q.b;
import q.c;
import q.o;
import q.t;
import r.h2;
import r.u;

public class ActionMenuItemView extends AppCompatTextView implements View.OnClickListener, E, u {
    public t b;
    public CharSequence c;
    public Drawable d;
    public o e;
    public b f;
    public c g;
    public boolean h;
    public boolean i;
    public final int j;
    public int k;
    public final int l;

    public ActionMenuItemView(Context context0) {
        this(context0, null);
    }

    public ActionMenuItemView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ActionMenuItemView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        Resources resources0 = context0.getResources();
        this.h = this.b();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, j.ActionMenuItemView, v, 0);
        this.j = typedArray0.getDimensionPixelSize(j.ActionMenuItemView_android_minWidth, 0);
        typedArray0.recycle();
        this.l = (int)(resources0.getDisplayMetrics().density * 32.0f + 0.5f);
        this.setOnClickListener(this);
        this.k = -1;
        this.setSaveEnabled(false);
    }

    public final boolean b() {
        Configuration configuration0 = this.getContext().getResources().getConfiguration();
        return configuration0.screenWidthDp >= 480 || configuration0.screenWidthDp >= 640 && configuration0.screenHeightDp >= 480 || configuration0.orientation == 2;
    }

    public final void c() {
        int v = !TextUtils.isEmpty(this.c) & (this.d == null || this.b.showsTextAsAction() && (this.h || this.i) ? 1 : 0);
        CharSequence charSequence0 = null;
        this.setText((v == 0 ? null : this.c));
        CharSequence charSequence1 = this.b.getContentDescription();
        if(TextUtils.isEmpty(charSequence1)) {
            this.setContentDescription((v == 0 ? this.b.getTitle() : null));
        }
        else {
            this.setContentDescription(charSequence1);
        }
        CharSequence charSequence2 = this.b.getTooltipText();
        if(TextUtils.isEmpty(charSequence2)) {
            if(v == 0) {
                charSequence0 = this.b.getTitle();
            }
            h2.setTooltipText(this, charSequence0);
            return;
        }
        h2.setTooltipText(this, charSequence2);
    }

    @Override  // android.widget.TextView
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override  // q.E
    public t getItemData() {
        return this.b;
    }

    public boolean hasText() {
        return !TextUtils.isEmpty(this.getText());
    }

    @Override  // q.E
    public void initialize(t t0, int v) {
        this.b = t0;
        this.setIcon(t0.getIcon());
        this.setTitle((this.prefersCondensedTitle() ? t0.getTitleCondensed() : t0.getTitle()));
        this.setId(t0.getItemId());
        this.setVisibility((t0.isVisible() ? 0 : 8));
        this.setEnabled(t0.isEnabled());
        if(t0.hasSubMenu() && this.f == null) {
            this.f = new b(this);
        }
    }

    @Override  // r.u
    public boolean needsDividerAfter() {
        return this.hasText();
    }

    @Override  // r.u
    public boolean needsDividerBefore() {
        return this.hasText() && this.b.getIcon() == null;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        o o0 = this.e;
        if(o0 != null) {
            o0.invokeItem(this.b);
        }
    }

    @Override  // android.widget.TextView
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.h = this.b();
        this.c();
    }

    @Override  // androidx.appcompat.widget.AppCompatTextView
    public final void onMeasure(int v, int v1) {
        boolean z = this.hasText();
        if(z) {
            int v2 = this.k;
            if(v2 >= 0) {
                super.setPadding(v2, this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom());
            }
        }
        super.onMeasure(v, v1);
        int v3 = View.MeasureSpec.getMode(v);
        int v4 = View.MeasureSpec.getSize(v);
        int v5 = this.getMeasuredWidth();
        int v6 = v3 == 0x80000000 ? Math.min(v4, this.j) : this.j;
        if(v3 != 0x40000000 && this.j > 0 && v5 < v6) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(v6, 0x40000000), v1);
        }
        if(!z && this.d != null) {
            super.setPadding((this.getMeasuredWidth() - this.d.getBounds().width()) / 2, this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom());
        }
    }

    @Override  // android.widget.TextView
    public void onRestoreInstanceState(Parcelable parcelable0) {
        super.onRestoreInstanceState(null);
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.TextView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return !this.b.hasSubMenu() || (this.f == null || !this.f.onTouch(this, motionEvent0)) ? super.onTouchEvent(motionEvent0) : true;
    }

    @Override  // q.E
    public boolean prefersCondensedTitle() {
        return true;
    }

    @Override  // q.E
    public void setCheckable(boolean z) {
    }

    @Override  // q.E
    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if(this.i != z) {
            this.i = z;
            t t0 = this.b;
            if(t0 != null) {
                t0.actionFormatChanged();
            }
        }
    }

    @Override  // q.E
    public void setIcon(Drawable drawable0) {
        this.d = drawable0;
        if(drawable0 != null) {
            int v = drawable0.getIntrinsicWidth();
            int v1 = drawable0.getIntrinsicHeight();
            int v2 = this.l;
            if(v > v2) {
                v1 = (int)(((float)v1) * (((float)v2) / ((float)v)));
                v = v2;
            }
            if(v1 > v2) {
                v = (int)(((float)v) * (((float)v2) / ((float)v1)));
            }
            else {
                v2 = v1;
            }
            drawable0.setBounds(0, 0, v, v2);
        }
        this.setCompoundDrawables(drawable0, null, null, null);
        this.c();
    }

    public void setItemInvoker(o o0) {
        this.e = o0;
    }

    @Override  // android.widget.TextView
    public void setPadding(int v, int v1, int v2, int v3) {
        this.k = v;
        super.setPadding(v, v1, v2, v3);
    }

    public void setPopupCallback(c c0) {
        this.g = c0;
    }

    @Override  // q.E
    public void setShortcut(boolean z, char c) {
    }

    @Override  // q.E
    public void setTitle(CharSequence charSequence0) {
        this.c = charSequence0;
        this.c();
    }

    @Override  // q.E
    public boolean showsIcon() {
        return true;
    }
}

