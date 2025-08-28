package v5;

import O4.b;
import O4.d;
import O4.h;
import O4.k;
import O4.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ListAdapter;
import com.google.android.material.internal.K;
import com.google.android.material.internal.s;
import com.google.android.material.textfield.TextInputLayout;
import q5.j;
import r.Z0;
import r.z;
import x5.a;

public final class x extends z {
    public final Z0 f;
    public final AccessibilityManager g;
    public final Rect h;
    public final int i;
    public final float j;
    public ColorStateList k;
    public int l;
    public ColorStateList m;

    public x(Context context0) {
        this(context0, null);
    }

    public x(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.autoCompleteTextViewStyle);
    }

    public x(Context context0, AttributeSet attributeSet0, int v) {
        super(a.wrap(context0, attributeSet0, v, 0), attributeSet0, v);
        this.h = new Rect();
        Context context1 = this.getContext();
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.MaterialAutoCompleteTextView, v, k.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if(typedArray0.hasValue(l.MaterialAutoCompleteTextView_android_inputType) && typedArray0.getInt(l.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            this.setKeyListener(null);
        }
        this.i = typedArray0.getResourceId(l.MaterialAutoCompleteTextView_simpleItemLayout, h.mtrl_auto_complete_simple_item);
        this.j = (float)typedArray0.getDimensionPixelOffset(l.MaterialAutoCompleteTextView_android_popupElevation, d.mtrl_exposed_dropdown_menu_popup_elevation);
        if(typedArray0.hasValue(l.MaterialAutoCompleteTextView_dropDownBackgroundTint)) {
            this.k = ColorStateList.valueOf(typedArray0.getColor(l.MaterialAutoCompleteTextView_dropDownBackgroundTint, 0));
        }
        this.l = typedArray0.getColor(l.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.m = m5.d.getColorStateList(context1, typedArray0, l.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.g = (AccessibilityManager)context1.getSystemService("accessibility");
        Z0 z00 = new Z0(context1);
        this.f = z00;
        z00.setModal(true);
        z00.setAnchorView(this);
        z00.setInputMethodMode(2);
        z00.setAdapter(this.getAdapter());
        z00.setOnItemClickListener(new v(this));
        if(typedArray0.hasValue(l.MaterialAutoCompleteTextView_simpleItems)) {
            this.setSimpleItems(typedArray0.getResourceId(l.MaterialAutoCompleteTextView_simpleItems, 0));
        }
        typedArray0.recycle();
    }

    public static void a(x x0, Object object0) {
        x0.setText(x0.convertSelectionToString(object0), false);
    }

    public final TextInputLayout b() {
        for(ViewParent viewParent0 = this.getParent(); viewParent0 != null; viewParent0 = viewParent0.getParent()) {
            if(viewParent0 instanceof TextInputLayout) {
                return (TextInputLayout)viewParent0;
            }
        }
        return null;
    }

    @Override  // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if(this.g != null && this.g.isTouchExplorationEnabled()) {
            this.f.dismiss();
            return;
        }
        super.dismissDropDown();
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.k;
    }

    @Override  // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout0 = this.b();
        return textInputLayout0 == null || !textInputLayout0.isProvidingHint() ? super.getHint() : textInputLayout0.getHint();
    }

    public float getPopupElevation() {
        return this.j;
    }

    public int getSimpleItemSelectedColor() {
        return this.l;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.m;
    }

    @Override  // android.widget.AutoCompleteTextView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout0 = this.b();
        if(textInputLayout0 != null && textInputLayout0.isProvidingHint() && super.getHint() == null && s.isMeizuDevice()) {
            this.setHint("");
        }
    }

    @Override  // android.widget.AutoCompleteTextView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.dismiss();
    }

    @Override  // android.widget.TextView
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(View.MeasureSpec.getMode(v) == 0x80000000) {
            int v2 = this.getMeasuredWidth();
            ListAdapter listAdapter0 = this.getAdapter();
            TextInputLayout textInputLayout0 = this.b();
            int v3 = 0;
            if(listAdapter0 != null && textInputLayout0 != null) {
                int v4 = View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0);
                int v5 = View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 0);
                Z0 z00 = this.f;
                int v6 = Math.max(0, z00.getSelectedItemPosition());
                int v7 = Math.min(listAdapter0.getCount(), v6 + 15);
                int v8 = Math.max(0, v7 - 15);
                View view0 = null;
                int v9 = 0;
                while(v8 < v7) {
                    int v10 = listAdapter0.getItemViewType(v8);
                    if(v10 != v3) {
                        view0 = null;
                        v3 = v10;
                    }
                    view0 = listAdapter0.getView(v8, view0, textInputLayout0);
                    if(view0.getLayoutParams() == null) {
                        view0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view0.measure(v4, v5);
                    v9 = Math.max(v9, view0.getMeasuredWidth());
                    ++v8;
                }
                Drawable drawable0 = z00.getBackground();
                if(drawable0 != null) {
                    drawable0.getPadding(this.h);
                    v9 += this.h.left + this.h.right;
                }
                v3 = textInputLayout0.getEndIconView().getMeasuredWidth() + v9;
            }
            this.setMeasuredDimension(Math.min(Math.max(v2, v3), View.MeasureSpec.getSize(v)), this.getMeasuredHeight());
        }
    }

    @Override  // android.widget.AutoCompleteTextView
    public void onWindowFocusChanged(boolean z) {
        if(this.g != null && this.g.isTouchExplorationEnabled()) {
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override  // android.widget.AutoCompleteTextView
    public void setAdapter(ListAdapter listAdapter0) {
        super.setAdapter(listAdapter0);
        ListAdapter listAdapter1 = this.getAdapter();
        this.f.setAdapter(listAdapter1);
    }

    @Override  // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable0) {
        super.setDropDownBackgroundDrawable(drawable0);
        Z0 z00 = this.f;
        if(z00 != null) {
            z00.setBackgroundDrawable(drawable0);
        }
    }

    public void setDropDownBackgroundTint(int v) {
        this.setDropDownBackgroundTintList(ColorStateList.valueOf(v));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList0) {
        this.k = colorStateList0;
        Drawable drawable0 = this.getDropDownBackground();
        if(drawable0 instanceof j) {
            ((j)drawable0).setFillColor(this.k);
        }
    }

    @Override  // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        super.setOnItemSelectedListener(adapterView$OnItemSelectedListener0);
        AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener1 = this.getOnItemSelectedListener();
        this.f.setOnItemSelectedListener(adapterView$OnItemSelectedListener1);
    }

    @Override  // android.widget.TextView
    public void setRawInputType(int v) {
        super.setRawInputType(v);
        TextInputLayout textInputLayout0 = this.b();
        if(textInputLayout0 != null) {
            textInputLayout0.s();
        }
    }

    public void setSimpleItemSelectedColor(int v) {
        this.l = v;
        if(this.getAdapter() instanceof w) {
            ((w)this.getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList0) {
        this.m = colorStateList0;
        if(this.getAdapter() instanceof w) {
            ((w)this.getAdapter()).a();
        }
    }

    public void setSimpleItems(int v) {
        this.setSimpleItems(this.getResources().getStringArray(v));
    }

    public void setSimpleItems(String[] arr_s) {
        this.setAdapter(new w(this, this.getContext(), this.i, arr_s));
    }

    @Override  // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if(this.g != null && this.g.isTouchExplorationEnabled()) {
            this.f.show();
            return;
        }
        super.showDropDown();
    }
}

