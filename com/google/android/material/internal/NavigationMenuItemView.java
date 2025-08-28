package com.google.android.material.internal;

import O4.d;
import O4.e;
import O4.f;
import O4.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.core.view.G0;
import androidx.core.widget.K;
import k.a;
import q.E;
import q.t;
import r.O0;
import r.h2;
import y0.c;

public class NavigationMenuItemView extends r implements E {
    public final CheckedTextView A;
    public FrameLayout B;
    public t C;
    public ColorStateList D;
    public boolean E;
    public Drawable F;
    public final x G;
    public static final int[] H;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        NavigationMenuItemView.H = new int[]{0x10100A0};
    }

    public NavigationMenuItemView(Context context0) {
        this(context0, null);
    }

    public NavigationMenuItemView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public NavigationMenuItemView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.z = true;
        x x0 = new x(this);
        this.G = x0;
        this.setOrientation(0);
        LayoutInflater.from(context0).inflate(h.design_navigation_menu_item, this, true);
        this.setIconSize(context0.getResources().getDimensionPixelSize(d.design_navigation_icon_size));
        CheckedTextView checkedTextView0 = (CheckedTextView)this.findViewById(f.design_menu_item_text);
        this.A = checkedTextView0;
        checkedTextView0.setDuplicateParentStateEnabled(true);
        G0.setAccessibilityDelegate(checkedTextView0, x0);
    }

    @Override  // q.E
    public t getItemData() {
        return this.C;
    }

    @Override  // q.E
    public void initialize(t t0, int v) {
        StateListDrawable stateListDrawable0;
        this.C = t0;
        if(t0.getItemId() > 0) {
            this.setId(t0.getItemId());
        }
        this.setVisibility((t0.isVisible() ? 0 : 8));
        if(this.getBackground() == null) {
            TypedValue typedValue0 = new TypedValue();
            if(this.getContext().getTheme().resolveAttribute(a.colorControlHighlight, typedValue0, true)) {
                stateListDrawable0 = new StateListDrawable();
                ColorDrawable colorDrawable0 = new ColorDrawable(typedValue0.data);
                stateListDrawable0.addState(NavigationMenuItemView.H, colorDrawable0);
                stateListDrawable0.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            }
            else {
                stateListDrawable0 = null;
            }
            G0.setBackground(this, stateListDrawable0);
        }
        this.setCheckable(t0.isCheckable());
        this.setChecked(t0.isChecked());
        this.setEnabled(t0.isEnabled());
        this.setTitle(t0.getTitle());
        this.setIcon(t0.getIcon());
        this.setActionView(t0.getActionView());
        this.setContentDescription(t0.getContentDescription());
        h2.setTooltipText(this, t0.getTooltipText());
        CheckedTextView checkedTextView0 = this.A;
        if(this.C.getTitle() != null || this.C.getIcon() != null || this.C.getActionView() == null) {
            checkedTextView0.setVisibility(0);
            FrameLayout frameLayout1 = this.B;
            if(frameLayout1 != null) {
                O0 o01 = (O0)frameLayout1.getLayoutParams();
                o01.width = -2;
                this.B.setLayoutParams(o01);
            }
        }
        else {
            checkedTextView0.setVisibility(8);
            FrameLayout frameLayout0 = this.B;
            if(frameLayout0 != null) {
                O0 o00 = (O0)frameLayout0.getLayoutParams();
                o00.width = -1;
                this.B.setLayoutParams(o00);
            }
        }
    }

    public void initialize(t t0, boolean z) {
        this.z = z;
        this.initialize(t0, 0);
    }

    @Override  // android.view.ViewGroup
    public final int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 1);
        if(this.C != null && this.C.isCheckable() && this.C.isChecked()) {
            View.mergeDrawableStates(arr_v, NavigationMenuItemView.H);
        }
        return arr_v;
    }

    @Override  // q.E
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void recycle() {
        FrameLayout frameLayout0 = this.B;
        if(frameLayout0 != null) {
            frameLayout0.removeAllViews();
        }
        this.A.setCompoundDrawables(null, null, null, null);
    }

    private void setActionView(View view0) {
        if(view0 != null) {
            if(this.B == null) {
                this.B = (FrameLayout)((ViewStub)this.findViewById(f.design_menu_item_action_area_stub)).inflate();
            }
            this.B.removeAllViews();
            this.B.addView(view0);
        }
    }

    @Override  // q.E
    public void setCheckable(boolean z) {
        this.refreshDrawableState();
        if(this.y != z) {
            this.y = z;
            this.G.sendAccessibilityEvent(this.A, 0x800);
        }
    }

    @Override  // q.E
    public void setChecked(boolean z) {
        this.refreshDrawableState();
        this.A.setChecked(z);
        Typeface typeface0 = this.A.getTypeface();
        this.A.setTypeface(typeface0, (!z || !this.z ? 0 : 1));
    }

    public void setHorizontalPadding(int v) {
        this.setPadding(v, this.getPaddingTop(), v, this.getPaddingBottom());
    }

    @Override  // q.E
    public void setIcon(Drawable drawable0) {
        if(drawable0 != null) {
            if(this.E) {
                Drawable.ConstantState drawable$ConstantState0 = drawable0.getConstantState();
                if(drawable$ConstantState0 != null) {
                    drawable0 = drawable$ConstantState0.newDrawable();
                }
                drawable0 = drawable0.mutate();
                c.setTintList(drawable0, this.D);
            }
            drawable0.setBounds(0, 0, this.w, this.w);
        }
        else if(this.x) {
            if(this.F == null) {
                Drawable drawable1 = w0.t.getDrawable(this.getResources(), e.navigation_empty_icon, this.getContext().getTheme());
                this.F = drawable1;
                if(drawable1 != null) {
                    drawable1.setBounds(0, 0, this.w, this.w);
                }
            }
            drawable0 = this.F;
        }
        K.setCompoundDrawablesRelative(this.A, drawable0, null, null, null);
    }

    public void setIconPadding(int v) {
        this.A.setCompoundDrawablePadding(v);
    }

    public void setIconSize(int v) {
        this.w = v;
    }

    public void setIconTintList(ColorStateList colorStateList0) {
        this.D = colorStateList0;
        this.E = colorStateList0 != null;
        t t0 = this.C;
        if(t0 != null) {
            this.setIcon(t0.getIcon());
        }
    }

    public void setMaxLines(int v) {
        this.A.setMaxLines(v);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.x = z;
    }

    @Override  // q.E
    public void setShortcut(boolean z, char c) {
    }

    public void setTextAppearance(int v) {
        K.setTextAppearance(this.A, v);
    }

    public void setTextColor(ColorStateList colorStateList0) {
        this.A.setTextColor(colorStateList0);
    }

    @Override  // q.E
    public void setTitle(CharSequence charSequence0) {
        this.A.setText(charSequence0);
    }

    @Override  // q.E
    public boolean showsIcon() {
        return true;
    }
}

