package vd;

import android.text.TextUtils;
import android.widget.Filter.FilterResults;
import android.widget.Filter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class c extends Filter {
    public final d a;

    public c(d d0) {
        this.a = d0;
        super();
    }

    @Override  // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence0) {
        String s = charSequence0.toString().toLowerCase();
        Filter.FilterResults filter$FilterResults0 = new Filter.FilterResults();
        ArrayList arrayList0 = new ArrayList();
        List list0 = this.a.getAllItems();
        if(s != null && s.toString().length() > 0) {
            __monitor_enter("lock");
            try {
                ArrayList arrayList1 = new ArrayList(list0);
                Collections.copy(arrayList1, list0);
            }
            catch(Throwable throwable0) {
                __monitor_exit("lock");
                throw throwable0;
            }
            __monitor_exit("lock");
            for(Object object0: arrayList1) {
                e e0 = (e)object0;
                ArrayList arrayList2 = e0.getFilterList();
                d d0 = this.a;
                boolean z = false;
                if(d0.i < arrayList2.size() + 1) {
                    String s1 = TextUtils.join("_", arrayList2.subList(0, d0.i));
                    if(s1 != null) {
                        z = s1.toLowerCase().equals(s);
                    }
                }
                if(z) {
                    arrayList0.add(e0);
                }
            }
            filter$FilterResults0.values = arrayList0;
            filter$FilterResults0.count = arrayList0.size();
            return filter$FilterResults0;
        }
        __monitor_enter("lock");
        try {
            filter$FilterResults0.values = new ArrayList(list0);
            filter$FilterResults0.count = list0.size();
        }
        catch(Throwable throwable1) {
            __monitor_exit("lock");
            throw throwable1;
        }
        __monitor_exit("lock");
        try {
            return filter$FilterResults0;
        }
        catch(Throwable throwable1) {
            __monitor_exit("lock");
            throw throwable1;
        }
    }

    @Override  // android.widget.Filter
    public final void publishResults(CharSequence charSequence0, Filter.FilterResults filter$FilterResults0) {
        this.a.h = (ArrayList)filter$FilterResults0.values;
        this.a.notifyDataSetChanged();
    }
}

