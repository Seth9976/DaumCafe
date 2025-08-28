package Pd;

import android.view.View;
import android.widget.ListAdapter;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.widget.slideexpandablelistview.b;

public final class f extends b {
    public final int j;
    public final int k;

    public f(ListAdapter listAdapter0) {
        this(listAdapter0, T0.expandable_toggle_button, T0.expandable);
    }

    public f(ListAdapter listAdapter0, int v, int v1) {
        super(listAdapter0);
        this.j = v;
        this.k = v1;
    }

    @Override  // net.daum.android.cafe.widget.slideexpandablelistview.b
    public View getExpandToggleButton(View view0) {
        return view0.findViewById(this.j);
    }

    @Override  // net.daum.android.cafe.widget.slideexpandablelistview.b
    public View getExpandableView(View view0) {
        return view0.findViewById(this.k);
    }
}

