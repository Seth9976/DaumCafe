package u5;

import O1.n;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

public final class q extends n {
    public final WeakReference a;
    public int b;
    public int c;

    public q(TabLayout tabLayout0) {
        super();
        this.a = new WeakReference(tabLayout0);
        this.c = 0;
        this.b = 0;
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        this.b = this.c;
        this.c = v;
        TabLayout tabLayout0 = (TabLayout)this.a.get();
        if(tabLayout0 != null) {
            tabLayout0.V = this.c;
        }
    }

    @Override  // O1.n
    public void onPageScrolled(int v, float f, int v1) {
        Object object0 = this.a.get();
        if(((TabLayout)object0) != null) {
            ((TabLayout)object0).j(v, f, this.c != 2 || this.b == 1, this.c != 2 || this.b != 0, false);
        }
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        TabLayout tabLayout0 = (TabLayout)this.a.get();
        if(tabLayout0 != null && tabLayout0.getSelectedTabPosition() != v && v < tabLayout0.getTabCount()) {
            boolean z = this.c == 0 || this.c == 2 && this.b == 0;
            tabLayout0.selectTab(tabLayout0.getTabAt(v), z);
        }
    }
}

