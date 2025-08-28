package l;

import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;

public final class l implements AdapterView.OnItemClickListener {
    public final r b;
    public final o c;

    public l(o o0, r r0) {
        super();
        this.c = o0;
        this.b = r0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        r r0 = this.b;
        this.c.mOnClickListener.onClick(r0.b, v);
        if(!this.c.mIsSingleChoice) {
            r0.b.dismiss();
        }
    }
}

