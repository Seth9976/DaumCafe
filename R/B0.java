package r;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.d;

public final class b0 extends Z0 implements c0 {
    public CharSequence J;
    public ListAdapter K;
    public final Rect L;
    public int M;
    public final d N;

    public b0(d d0, Context context0, AttributeSet attributeSet0, int v) {
        this.N = d0;
        super(context0, attributeSet0, v);
        this.L = new Rect();
        this.setAnchorView(d0);
        this.setModal(true);
        this.setPromptPosition(0);
        this.setOnItemClickListener(new Y(this));
    }

    public static void b(b0 b00) {
        b00.super.show();
    }

    public final void c() {
        int v;
        Drawable drawable0 = this.getBackground();
        d d0 = this.N;
        if(drawable0 == null) {
            d0.i.right = 0;
            d0.i.left = 0;
            v = 0;
        }
        else {
            drawable0.getPadding(d0.i);
            boolean z = l2.isLayoutRtl(d0);
            Rect rect0 = d0.i;
            v = z ? rect0.right : -rect0.left;
        }
        int v1 = d0.getPaddingLeft();
        int v2 = d0.getPaddingRight();
        int v3 = d0.getWidth();
        int v4 = d0.h;
        if(v4 == -2) {
            int v5 = d0.a(((SpinnerAdapter)this.K), this.getBackground());
            int v6 = d0.getContext().getResources().getDisplayMetrics().widthPixels - d0.i.left - d0.i.right;
            if(v5 > v6) {
                v5 = v6;
            }
            this.setContentWidth(Math.max(v5, v3 - v1 - v2));
        }
        else if(v4 == -1) {
            this.setContentWidth(v3 - v1 - v2);
        }
        else {
            this.setContentWidth(v4);
        }
        this.setHorizontalOffset((l2.isLayoutRtl(d0) ? v3 - v2 - this.getWidth() - this.getHorizontalOriginalOffset() + v : this.getHorizontalOriginalOffset() + v1 + v));
    }

    @Override  // r.c0
    public CharSequence getHintText() {
        return this.J;
    }

    @Override  // r.c0
    public int getHorizontalOriginalOffset() {
        return this.M;
    }

    @Override  // r.Z0, r.c0
    public void setAdapter(ListAdapter listAdapter0) {
        super.setAdapter(listAdapter0);
        this.K = listAdapter0;
    }

    @Override  // r.c0
    public void setHorizontalOriginalOffset(int v) {
        this.M = v;
    }

    @Override  // r.c0
    public void setPromptText(CharSequence charSequence0) {
        this.J = charSequence0;
    }

    @Override  // r.c0
    public void show(int v, int v1) {
        boolean z = this.isShowing();
        this.c();
        this.setInputMethodMode(2);
        super.show();
        ListView listView0 = this.getListView();
        listView0.setChoiceMode(1);
        listView0.setTextDirection(v);
        listView0.setTextAlignment(v1);
        d d0 = this.N;
        this.setSelection(d0.getSelectedItemPosition());
        if(z) {
            return;
        }
        ViewTreeObserver viewTreeObserver0 = d0.getViewTreeObserver();
        if(viewTreeObserver0 != null) {
            Z z1 = new Z(this);
            viewTreeObserver0.addOnGlobalLayoutListener(z1);
            this.setOnDismissListener(new a0(this, z1));
        }
    }
}

