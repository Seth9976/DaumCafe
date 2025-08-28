package xd;

import android.content.DialogInterface.OnClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;

public final class k implements AdapterView.OnItemClickListener {
    public final m b;
    public final q c;

    public k(m m0, q q0) {
        super();
        this.b = m0;
        this.c = q0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public final void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        this.b.c.setCheckedItem(v);
        DialogInterface.OnClickListener dialogInterface$OnClickListener0 = this.b.c.getListListener();
        if(dialogInterface$OnClickListener0 != null) {
            dialogInterface$OnClickListener0.onClick(this.c, v);
        }
    }
}

