package u5;

import android.database.DataSetObserver;
import com.google.android.material.tabs.TabLayout;

public final class g extends DataSetObserver {
    public final TabLayout a;

    public g(TabLayout tabLayout0) {
        this.a = tabLayout0;
        super();
    }

    @Override  // android.database.DataSetObserver
    public void onChanged() {
        this.a.g();
    }

    @Override  // android.database.DataSetObserver
    public void onInvalidated() {
        this.a.g();
    }
}

