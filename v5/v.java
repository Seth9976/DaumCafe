package v5;

import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;

public final class v implements AdapterView.OnItemClickListener {
    public final x b;

    public v(x x0) {
        super();
        this.b = x0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        x x0 = this.b;
        x.a(x0, (v >= 0 ? x0.getAdapter().getItem(v) : x0.f.getSelectedItem()));
        AdapterView.OnItemClickListener adapterView$OnItemClickListener0 = x0.getOnItemClickListener();
        if(adapterView$OnItemClickListener0 != null) {
            if(view0 == null || v < 0) {
                view0 = x0.f.getSelectedView();
                v = x0.f.getSelectedItemPosition();
                v1 = x0.f.getSelectedItemId();
            }
            adapterView$OnItemClickListener0.onItemClick(x0.f.getListView(), view0, v, v1);
        }
        x0.f.dismiss();
    }
}

