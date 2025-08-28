package net.daum.android.cafe.widget.slideexpandablelistview;

import Pd.c;
import Pd.d;
import Pd.e;
import Pd.g;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ListAdapter;
import java.util.BitSet;

public abstract class b extends g {
    public final SparseIntArray c;
    public View d;
    public int e;
    public int f;
    public BitSet g;
    public ViewGroup h;
    public static final int i;

    public b(ListAdapter listAdapter0) {
        super(listAdapter0);
        this.c = new SparseIntArray(10);
        this.d = null;
        this.e = -1;
        this.f = 330;
        this.g = new BitSet();
    }

    public final void a(int v, View view0) {
        e e0 = new e(view0, v);
        e0.setDuration(((long)this.getAnimationDuration()));
        e0.setAnimationListener(new c(v, view0, this));
        view0.startAnimation(e0);
    }

    public final void b(int v, View view0) {
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)view0.getLayoutParams();
        if(this.g.get(v)) {
            view0.setVisibility(0);
            linearLayout$LayoutParams0.bottomMargin = 0;
            this.selectedExpandToggleButton(view0, true);
            return;
        }
        view0.setVisibility(8);
        linearLayout$LayoutParams0.bottomMargin = -this.c.get(v);
        this.selectedExpandToggleButton(view0, false);
    }

    public boolean collapseLastOpen() {
        if(this.isAnyItemExpanded()) {
            View view0 = this.d;
            if(view0 != null) {
                this.a(1, view0);
                this.selectedExpandToggleButton(this.d, false);
            }
            this.g.set(this.e, false);
            this.e = -1;
            return true;
        }
        return false;
    }

    public void enableFor(View view0, int v) {
        View view1 = this.getExpandToggleButton(view0);
        View view2 = this.getExpandableView(view0);
        if(view2 != null) {
            view2.measure(view0.getWidth(), view0.getHeight());
            if(view2 == this.d && v != this.e) {
                this.d = null;
            }
            if(v == this.e) {
                this.d = view2;
            }
            SparseIntArray sparseIntArray0 = this.c;
            if(sparseIntArray0.get(v, -1) == -1) {
                sparseIntArray0.put(v, view2.getMeasuredHeight());
            }
            this.b(v, view2);
            view1.setOnClickListener(new Pd.b(v, view2, this));
            view2.requestLayout();
        }
    }

    public int getAnimationDuration() {
        return this.f;
    }

    public abstract View getExpandToggleButton(View arg1);

    public abstract View getExpandableView(View arg1);

    @Override  // Pd.g
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        this.h = viewGroup0;
        View view1 = this.b.getView(v, view0, viewGroup0);
        this.enableFor(view1, v);
        return view1;
    }

    public boolean isAnyItemExpanded() {
        return this.e != -1;
    }

    public void onRestoreInstanceState(AbstractSlideExpandableListAdapter.SavedState abstractSlideExpandableListAdapter$SavedState0) {
        if(abstractSlideExpandableListAdapter$SavedState0 != null) {
            this.e = abstractSlideExpandableListAdapter$SavedState0.lastOpenPosition;
            this.g = abstractSlideExpandableListAdapter$SavedState0.openItems;
        }
    }

    public Parcelable onSaveInstanceState(Parcelable parcelable0) {
        Parcelable parcelable1 = new AbstractSlideExpandableListAdapter.SavedState(parcelable0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable1.lastOpenPosition = this.e;
        parcelable1.openItems = this.g;
        return parcelable1;
    }

    public void removeItemExpandCollapseListener() {
    }

    public void selectedExpandToggleButton(View view0, boolean z) {
        View view1 = this.getExpandToggleButton(((View)view0.getParent()));
        if(view1 != null) {
            view1.setSelected(z);
        }
    }

    public void setAnimationDuration(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("Duration is less than zero");
        }
        this.f = v;
    }

    public void setItemExpandCollapseListener(d d0) {
    }
}

