package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListView;
import q.F;
import q.o;
import q.p;
import q.t;
import r.T1;

public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, F, o {
    public p b;
    public static final int[] c;

    static {
        ExpandedMenuView.c = new int[]{0x10100D4, 0x1010129};
    }

    public ExpandedMenuView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0x1010074);
    }

    public ExpandedMenuView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0);
        this.setOnItemClickListener(this);
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, ExpandedMenuView.c, v, 0);
        if(t10.hasValue(0)) {
            this.setBackgroundDrawable(t10.getDrawable(0));
        }
        if(t10.hasValue(1)) {
            this.setDivider(t10.getDrawable(1));
        }
        t10.recycle();
    }

    @Override  // q.F
    public int getWindowAnimations() {
        return 0;
    }

    @Override  // q.F
    public void initialize(p p0) {
        this.b = p0;
    }

    @Override  // q.o
    public boolean invokeItem(t t0) {
        return this.b.performItemAction(t0, 0);
    }

    @Override  // android.widget.ListView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.setChildrenDrawingCacheEnabled(false);
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        this.invokeItem(((t)this.getAdapter().getItem(v)));
    }
}

