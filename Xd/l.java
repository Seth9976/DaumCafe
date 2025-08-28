package xd;

import Ib.K;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.AppCompatCheckBox;

public final class l implements AdapterView.OnItemClickListener {
    public final ListView b;
    public final m c;
    public final q d;
    public final K e;

    public l(ListView listView0, m m0, q q0, K k0) {
        super();
        this.b = listView0;
        this.c = m0;
        this.d = q0;
        this.e = k0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public final void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        boolean z = this.b.isItemChecked(v);
        this.c.c.getCheckedItems()[v] = z;
        n n0 = this.c.c;
        DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0 = n0.getOnMultiChoiceClickListener();
        if(dialogInterface$OnMultiChoiceClickListener0 != null) {
            dialogInterface$OnMultiChoiceClickListener0.onClick(this.d, v, z);
        }
        AppCompatCheckBox appCompatCheckBox0 = this.e.cafeAlertCheckbox;
        boolean[] arr_z = n0.getCheckedItems();
        boolean z1 = false;
        for(int v2 = 0; true; ++v2) {
            if(v2 >= arr_z.length) {
                z1 = true;
                break;
            }
            if(!arr_z[v2]) {
                break;
            }
        }
        appCompatCheckBox0.setChecked(z1);
    }
}

