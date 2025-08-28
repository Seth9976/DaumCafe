package u5;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

public final class k implements L1.k {
    public final WeakReference b;
    public int c;
    public int d;

    public k(TabLayout tabLayout0) {
        super();
        this.b = new WeakReference(tabLayout0);
    }

    @Override  // L1.k
    public void onPageScrollStateChanged(int v) {
        this.c = this.d;
        this.d = v;
        TabLayout tabLayout0 = (TabLayout)this.b.get();
        if(tabLayout0 != null) {
            tabLayout0.V = this.d;
        }
    }

    @Override  // L1.k
    public void onPageScrolled(int v, float f, int v1) {
        Object object0 = this.b.get();
        if(((TabLayout)object0) != null) {
            ((TabLayout)object0).j(v, f, this.d != 2 || this.c == 1, this.d != 2 || this.c != 0, false);
        }
    }

    @Override  // L1.k
    public void onPageSelected(int v) {
        TabLayout tabLayout0 = (TabLayout)this.b.get();
        if(tabLayout0 != null && tabLayout0.getSelectedTabPosition() != v && v < tabLayout0.getTabCount()) {
            boolean z = this.d == 0 || this.d == 2 && this.c == 0;
            tabLayout0.selectTab(tabLayout0.getTabAt(v), z);
        }
    }
}

