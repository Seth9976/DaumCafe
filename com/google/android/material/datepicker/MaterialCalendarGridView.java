package com.google.android.material.datepicker;

import O4.b;
import O4.f;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.G0;

final class MaterialCalendarGridView extends GridView {
    public final boolean b;

    public MaterialCalendarGridView(Context context0) {
        this(context0, null);
    }

    public MaterialCalendarGridView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public MaterialCalendarGridView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        G.d(null);
        if(s.i(this.getContext(), 0x101020D)) {
            this.setNextFocusLeftId(f.cancel_button);
            this.setNextFocusRightId(f.confirm_button);
        }
        this.b = s.i(this.getContext(), b.nestedScrollable);
        G0.setAccessibilityDelegate(this, new q());  // 初始化器: Landroidx/core/view/b;-><init>()V
    }

    @Override  // android.widget.GridView
    public Adapter getAdapter() {
        return this.getAdapter();
    }

    @Override  // android.widget.GridView
    public ListAdapter getAdapter() {
        return this.getAdapter();
    }

    public x getAdapter() {
        return (x)super.getAdapter();
    }

    @Override  // android.widget.AbsListView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.getAdapter().notifyDataSetChanged();
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        x x0 = this.getAdapter();
        x0.getClass();
        int v = Math.max(x0.a(), this.getFirstVisiblePosition());
        int v1 = Math.min(x0.b(), this.getLastVisiblePosition());
        x0.getItem(v);
        x0.getItem(v1);
        throw null;
    }

    @Override  // android.widget.GridView
    public final void onFocusChanged(boolean z, int v, Rect rect0) {
        if(z) {
            switch(v) {
                case 33: {
                    this.setSelection(this.getAdapter().b());
                    return;
                }
                case 130: {
                    this.setSelection(this.getAdapter().a());
                    return;
                }
                default: {
                    super.onFocusChanged(true, v, rect0);
                    return;
                }
            }
        }
        super.onFocusChanged(false, v, rect0);
    }

    @Override  // android.widget.GridView
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        if(!super.onKeyDown(v, keyEvent0)) {
            return false;
        }
        if(this.getSelectedItemPosition() != -1 && this.getSelectedItemPosition() < this.getAdapter().a()) {
            if(19 == v) {
                this.setSelection(this.getAdapter().a());
                return true;
            }
            return false;
        }
        return true;
    }

    @Override  // android.widget.GridView
    public void onMeasure(int v, int v1) {
        if(this.b) {
            super.onMeasure(v, View.MeasureSpec.makeMeasureSpec(0xFFFFFF, 0x80000000));
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
            viewGroup$LayoutParams0.height = this.getMeasuredHeight();
            return;
        }
        super.onMeasure(v, v1);
    }

    @Override  // android.widget.GridView
    public void setAdapter(Adapter adapter0) {
        this.setAdapter(((ListAdapter)adapter0));
    }

    @Override  // android.widget.GridView
    public final void setAdapter(ListAdapter listAdapter0) {
        if(!(listAdapter0 instanceof x)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), x.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter0);
    }

    @Override  // android.widget.GridView
    public void setSelection(int v) {
        if(v < this.getAdapter().a()) {
            super.setSelection(this.getAdapter().a());
            return;
        }
        super.setSelection(v);
    }
}

