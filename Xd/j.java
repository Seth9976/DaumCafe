package xd;

import U7.l;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.collections.s0;

public final class j implements l {
    public final int b;
    public final m c;
    public final ListView d;

    public j(m m0, ListView listView0, int v) {
        this.b = v;
        this.c = m0;
        this.d = listView0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            int v = (int)(((Integer)object0));
            this.d.setItemChecked(v, this.c.c.getCheckedItems()[v]);
            return L.INSTANCE;
        }
        ((Boolean)object0).booleanValue();
        m m0 = this.c;
        l l0 = m0.c.getCheckBoxClickListener();
        if(l0 != null) {
            l0.invoke(((Boolean)object0));
        }
        n n0 = m0.c;
        Iterable iterable0 = n0.getItems();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            CharSequence charSequence0 = (CharSequence)object1;
            arrayList0.add(((Boolean)object0));
        }
        n0.setCheckedItems(s0.toBooleanArray(arrayList0));
        ListAdapter listAdapter0 = this.d.getAdapter();
        BaseAdapter baseAdapter0 = listAdapter0 instanceof BaseAdapter ? ((BaseAdapter)listAdapter0) : null;
        if(baseAdapter0 != null) {
            baseAdapter0.notifyDataSetChanged();
        }
        return L.INSTANCE;
    }
}

