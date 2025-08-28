package L1;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;

public final class m extends DataSetObserver {
    public final ViewPager a;

    public m(ViewPager viewPager0) {
        this.a = viewPager0;
        super();
    }

    @Override  // android.database.DataSetObserver
    public void onChanged() {
        this.a.d();
    }

    @Override  // android.database.DataSetObserver
    public void onInvalidated() {
        this.a.d();
    }
}

