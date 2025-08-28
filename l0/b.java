package L0;

import android.database.DataSetObserver;

public final class b extends DataSetObserver {
    public final c a;

    public b(c c0) {
        this.a = c0;
        super();
    }

    @Override  // android.database.DataSetObserver
    public void onChanged() {
        this.a.b = true;
        this.a.notifyDataSetChanged();
    }

    @Override  // android.database.DataSetObserver
    public void onInvalidated() {
        this.a.b = false;
        this.a.notifyDataSetInvalidated();
    }
}

