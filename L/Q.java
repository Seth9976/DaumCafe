package l;

import android.content.Context;
import android.widget.ArrayAdapter;

public final class q extends ArrayAdapter {
    public q(Context context0, int v, int v1, CharSequence[] arr_charSequence) {
        super(context0, v, v1, arr_charSequence);
    }

    @Override  // android.widget.ArrayAdapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}

