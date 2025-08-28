package r;

import android.database.DataSetObserver;

public final class V0 extends DataSetObserver {
    public final Z0 a;

    public V0(Z0 z00) {
        this.a = z00;
        super();
    }

    @Override  // android.database.DataSetObserver
    public void onChanged() {
        Z0 z00 = this.a;
        if(z00.isShowing()) {
            z00.show();
        }
    }

    @Override  // android.database.DataSetObserver
    public void onInvalidated() {
        this.a.dismiss();
    }
}

