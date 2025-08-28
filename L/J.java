package l;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController.RecycleListView;

public final class j extends ArrayAdapter {
    public final AlertController.RecycleListView b;
    public final o c;

    public j(o o0, Context context0, int v, CharSequence[] arr_charSequence, AlertController.RecycleListView alertController$RecycleListView0) {
        this.c = o0;
        this.b = alertController$RecycleListView0;
        super(context0, v, 0x1020014, arr_charSequence);
    }

    @Override  // android.widget.ArrayAdapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        View view1 = super.getView(v, view0, viewGroup0);
        boolean[] arr_z = this.c.mCheckedItems;
        if(arr_z != null && arr_z[v]) {
            this.b.setItemChecked(v, true);
        }
        return view1;
    }
}

