package l;

import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController.RecycleListView;

public final class m implements AdapterView.OnItemClickListener {
    public final AlertController.RecycleListView b;
    public final r c;
    public final o d;

    public m(o o0, AlertController.RecycleListView alertController$RecycleListView0, r r0) {
        super();
        this.d = o0;
        this.b = alertController$RecycleListView0;
        this.c = r0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        o o0 = this.d;
        boolean[] arr_z = o0.mCheckedItems;
        AlertController.RecycleListView alertController$RecycleListView0 = this.b;
        if(arr_z != null) {
            arr_z[v] = alertController$RecycleListView0.isItemChecked(v);
        }
        DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0 = o0.mOnCheckboxClickListener;
        boolean z = alertController$RecycleListView0.isItemChecked(v);
        dialogInterface$OnMultiChoiceClickListener0.onClick(this.c.b, v, z);
    }
}

