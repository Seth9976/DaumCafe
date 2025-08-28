package com.google.android.material.button;

import G0.q;
import G0.u;
import O4.b;
import O4.k;
import O4.l;
import V4.d;
import V4.e;
import V4.f;
import V4.g;
import V4.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.G0;
import androidx.core.view.G;
import com.google.android.material.internal.K;
import com.google.android.material.timepicker.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import q5.n;
import q5.p;
import x5.a;

public class MaterialButtonToggleGroup extends LinearLayout {
    public final ArrayList b;
    public final h c;
    public final LinkedHashSet d;
    public final d e;
    public Integer[] f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final int j;
    public HashSet k;
    public static final int l;

    static {
        MaterialButtonToggleGroup.l = k.Widget_MaterialComponents_MaterialButtonToggleGroup;
    }

    public MaterialButtonToggleGroup(Context context0) {
        this(context0, null);
    }

    public MaterialButtonToggleGroup(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context0, AttributeSet attributeSet0, int v) {
        super(a.wrap(context0, attributeSet0, v, MaterialButtonToggleGroup.l), attributeSet0, v);
        this.b = new ArrayList();
        this.c = new h(this);
        this.d = new LinkedHashSet();
        this.e = new d(this);
        this.g = false;
        this.k = new HashSet();
        TypedArray typedArray0 = K.obtainStyledAttributes(this.getContext(), attributeSet0, l.MaterialButtonToggleGroup, v, MaterialButtonToggleGroup.l, new int[0]);
        this.setSingleSelection(typedArray0.getBoolean(l.MaterialButtonToggleGroup_singleSelection, false));
        this.j = typedArray0.getResourceId(l.MaterialButtonToggleGroup_checkedButton, -1);
        this.i = typedArray0.getBoolean(l.MaterialButtonToggleGroup_selectionRequired, false);
        this.setChildrenDrawingOrderEnabled(true);
        this.setEnabled(typedArray0.getBoolean(l.MaterialButtonToggleGroup_android_enabled, true));
        typedArray0.recycle();
        G0.setImportantForAccessibility(this, 1);
    }

    public final void a() {
        int v = this.getFirstVisibleChildIndex();
        if(v == -1) {
            return;
        }
        for(int v1 = v + 1; v1 < this.getChildCount(); ++v1) {
            MaterialButton materialButton0 = (MaterialButton)this.getChildAt(v1);
            int v2 = Math.min(materialButton0.getStrokeWidth(), ((MaterialButton)this.getChildAt(v1 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = materialButton0.getLayoutParams();
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = viewGroup$LayoutParams0 instanceof LinearLayout.LayoutParams ? ((LinearLayout.LayoutParams)viewGroup$LayoutParams0) : new LinearLayout.LayoutParams(viewGroup$LayoutParams0.width, viewGroup$LayoutParams0.height);
            if(this.getOrientation() == 0) {
                G.setMarginEnd(linearLayout$LayoutParams0, 0);
                G.setMarginStart(linearLayout$LayoutParams0, -v2);
                linearLayout$LayoutParams0.topMargin = 0;
            }
            else {
                linearLayout$LayoutParams0.bottomMargin = 0;
                linearLayout$LayoutParams0.topMargin = -v2;
                G.setMarginStart(linearLayout$LayoutParams0, 0);
            }
            materialButton0.setLayoutParams(linearLayout$LayoutParams0);
        }
        if(this.getChildCount() != 0 && v != -1) {
            LinearLayout.LayoutParams linearLayout$LayoutParams1 = (LinearLayout.LayoutParams)((MaterialButton)this.getChildAt(v)).getLayoutParams();
            if(this.getOrientation() == 1) {
                linearLayout$LayoutParams1.topMargin = 0;
                linearLayout$LayoutParams1.bottomMargin = 0;
                return;
            }
            G.setMarginEnd(linearLayout$LayoutParams1, 0);
            G.setMarginStart(linearLayout$LayoutParams1, 0);
            linearLayout$LayoutParams1.leftMargin = 0;
            linearLayout$LayoutParams1.rightMargin = 0;
        }
    }

    public void addOnButtonCheckedListener(g g0) {
        this.d.add(g0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(!(view0 instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
        this.setGeneratedIdIfNeeded(((MaterialButton)view0));
        this.setupButtonChild(((MaterialButton)view0));
        this.b(((MaterialButton)view0).getId(), ((MaterialButton)view0).isChecked());
        p p0 = ((MaterialButton)view0).getShapeAppearanceModel();
        f f0 = new f(p0.getTopLeftCornerSize(), p0.getBottomLeftCornerSize(), p0.getTopRightCornerSize(), p0.getBottomRightCornerSize());
        this.b.add(f0);
        ((MaterialButton)view0).setEnabled(this.isEnabled());
        G0.setAccessibilityDelegate(((MaterialButton)view0), new e(this));
    }

    public final void b(int v, boolean z) {
        if(v == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + -1);
            return;
        }
        HashSet hashSet0 = new HashSet(this.k);
        if(z && !hashSet0.contains(v)) {
            if(this.h && !hashSet0.isEmpty()) {
                hashSet0.clear();
            }
            hashSet0.add(v);
            this.d(hashSet0);
            return;
        }
        if(!z && hashSet0.contains(v)) {
            if(!this.i || hashSet0.size() > 1) {
                hashSet0.remove(v);
            }
            this.d(hashSet0);
        }
    }

    public final boolean c(int v) {
        return this.getChildAt(v).getVisibility() != 8;
    }

    public void check(int v) {
        this.b(v, true);
    }

    public void clearChecked() {
        this.d(new HashSet());
    }

    public void clearOnButtonCheckedListeners() {
        this.d.clear();
    }

    public final void d(Set set0) {
        HashSet hashSet0 = this.k;
        this.k = new HashSet(set0);
        for(int v = 0; v < this.getChildCount(); ++v) {
            int v1 = ((MaterialButton)this.getChildAt(v)).getId();
            boolean z = set0.contains(v1);
            View view0 = this.findViewById(v1);
            if(view0 instanceof MaterialButton) {
                this.g = true;
                ((MaterialButton)view0).setChecked(z);
                this.g = false;
            }
            if(hashSet0.contains(v1) != set0.contains(v1)) {
                boolean z1 = set0.contains(v1);
                for(Object object0: this.d) {
                    ((m)(((g)object0))).onButtonChecked(this, v1, z1);
                }
            }
        }
        this.invalidate();
    }

    @Override  // android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas0) {
        TreeMap treeMap0 = new TreeMap(this.e);
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            treeMap0.put(((MaterialButton)this.getChildAt(v1)), v1);
        }
        this.f = (Integer[])treeMap0.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas0);
    }

    public final void e() {
        int v = this.getChildCount();
        int v1 = this.getFirstVisibleChildIndex();
        int v2 = this.getLastVisibleChildIndex();
        for(int v3 = 0; v3 < v; ++v3) {
            MaterialButton materialButton0 = (MaterialButton)this.getChildAt(v3);
            if(materialButton0.getVisibility() != 8) {
                n n0 = materialButton0.getShapeAppearanceModel().toBuilder();
                f f0 = (f)this.b.get(v3);
                if(v1 != v2) {
                    boolean z = this.getOrientation() == 0;
                    if(v3 == v1) {
                        f0 = z ? f.start(f0, this) : f.top(f0);
                    }
                    else if(v3 != v2) {
                        f0 = null;
                    }
                    else if(z) {
                        f0 = f.end(f0, this);
                    }
                    else {
                        f0 = f.bottom(f0);
                    }
                }
                if(f0 == null) {
                    n0.setAllCornerSizes(0.0f);
                }
                else {
                    n0.setTopLeftCornerSize(f0.a).setBottomLeftCornerSize(f0.d).setTopRightCornerSize(f0.b).setBottomRightCornerSize(f0.c);
                }
                materialButton0.setShapeAppearanceModel(n0.build());
            }
        }
    }

    public int getCheckedButtonId() {
        return this.h && !this.k.isEmpty() ? this.k.iterator().next() : -1;
    }

    public List getCheckedButtonIds() {
        List list0 = new ArrayList();
        for(int v = 0; v < this.getChildCount(); ++v) {
            int v1 = ((MaterialButton)this.getChildAt(v)).getId();
            if(this.k.contains(v1)) {
                ((ArrayList)list0).add(v1);
            }
        }
        return list0;
    }

    @Override  // android.view.ViewGroup
    public final int getChildDrawingOrder(int v, int v1) {
        Integer[] arr_integer = this.f;
        if(arr_integer != null && v1 < arr_integer.length) {
            return (int)arr_integer[v1];
        }
        Log.w("MButtonToggleGroup", "Child order wasn\'t updated");
        return v1;
    }

    private int getFirstVisibleChildIndex() {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.c(v1)) {
                return v1;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for(int v = this.getChildCount() - 1; v >= 0; --v) {
            if(this.c(v)) {
                return v;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int v1 = 0;
        for(int v = 0; v < this.getChildCount(); ++v) {
            if(this.getChildAt(v) instanceof MaterialButton && this.c(v)) {
                ++v1;
            }
        }
        return v1;
    }

    public boolean isSelectionRequired() {
        return this.i;
    }

    public boolean isSingleSelection() {
        return this.h;
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int v = this.j;
        if(v != -1) {
            this.d(Collections.singleton(v));
        }
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        u.wrap(accessibilityNodeInfo0).setCollectionInfo(q.obtain(1, this.getVisibleButtonCount(), false, (this.isSingleSelection() ? 1 : 2)));
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        this.e();
        this.a();
        super.onMeasure(v, v1);
    }

    @Override  // android.view.ViewGroup
    public void onViewRemoved(View view0) {
        super.onViewRemoved(view0);
        if(view0 instanceof MaterialButton) {
            ((MaterialButton)view0).setOnPressedChangeListenerInternal(null);
        }
        int v = this.indexOfChild(view0);
        if(v >= 0) {
            this.b.remove(v);
        }
        this.e();
        this.a();
    }

    public void removeOnButtonCheckedListener(g g0) {
        this.d.remove(g0);
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for(int v = 0; v < this.getChildCount(); ++v) {
            ((MaterialButton)this.getChildAt(v)).setEnabled(z);
        }
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton0) {
        if(materialButton0.getId() == -1) {
            materialButton0.setId(G0.generateViewId());
        }
    }

    public void setSelectionRequired(boolean z) {
        this.i = z;
    }

    public void setSingleSelection(int v) {
        this.setSingleSelection(this.getResources().getBoolean(v));
    }

    public void setSingleSelection(boolean z) {
        if(this.h != z) {
            this.h = z;
            this.clearChecked();
        }
        for(int v = 0; v < this.getChildCount(); ++v) {
            Class class0 = this.h ? RadioButton.class : ToggleButton.class;
            ((MaterialButton)this.getChildAt(v)).setA11yClassName(class0.getName());
        }
    }

    private void setupButtonChild(MaterialButton materialButton0) {
        materialButton0.setMaxLines(1);
        materialButton0.setEllipsize(TextUtils.TruncateAt.END);
        materialButton0.setCheckable(true);
        materialButton0.setOnPressedChangeListenerInternal(this.c);
        materialButton0.setShouldDrawSurfaceColorStroke(true);
    }

    public void uncheck(int v) {
        this.b(v, false);
    }
}

