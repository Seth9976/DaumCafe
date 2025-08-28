package r;

import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;

public final class Y implements AdapterView.OnItemClickListener {
    public final b0 b;

    public Y(b0 b00) {
        super();
        this.b = b00;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        b0 b00 = this.b;
        b00.N.setSelection(v);
        if(b00.N.getOnItemClickListener() != null) {
            long v2 = b00.K.getItemId(v);
            b00.N.performItemClick(view0, v, v2);
        }
        b00.dismiss();
    }
}

