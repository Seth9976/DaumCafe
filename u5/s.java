package u5;

import androidx.recyclerview.widget.Q0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

public final class s {
    public final TabLayout a;
    public final ViewPager2 b;
    public final boolean c;
    public final boolean d;
    public final p e;
    public Q0 f;
    public boolean g;
    public q h;
    public r i;
    public o j;

    public s(TabLayout tabLayout0, ViewPager2 viewPager20, p p0) {
        this(tabLayout0, viewPager20, true, p0);
    }

    public s(TabLayout tabLayout0, ViewPager2 viewPager20, boolean z, p p0) {
        this(tabLayout0, viewPager20, z, true, p0);
    }

    public s(TabLayout tabLayout0, ViewPager2 viewPager20, boolean z, boolean z1, p p0) {
        super();
        this.a = tabLayout0;
        this.b = viewPager20;
        this.c = z;
        this.d = z1;
        this.e = p0;
    }

    public final void a() {
        TabLayout tabLayout0 = this.a;
        tabLayout0.removeAllTabs();
        Q0 q00 = this.f;
        if(q00 != null) {
            int v = q00.getItemCount();
            for(int v1 = 0; v1 < v; ++v1) {
                j j0 = tabLayout0.newTab();
                this.e.onConfigureTab(j0, v1);
                tabLayout0.addTab(j0, false);
            }
            if(v > 0) {
                int v2 = tabLayout0.getTabCount();
                int v3 = Math.min(this.b.getCurrentItem(), v2 - 1);
                if(v3 != tabLayout0.getSelectedTabPosition()) {
                    tabLayout0.selectTab(tabLayout0.getTabAt(v3));
                }
            }
        }
    }

    public void attach() {
        if(this.g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        ViewPager2 viewPager20 = this.b;
        Q0 q00 = viewPager20.getAdapter();
        this.f = q00;
        if(q00 == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.g = true;
        TabLayout tabLayout0 = this.a;
        q q0 = new q(tabLayout0);
        this.h = q0;
        viewPager20.registerOnPageChangeCallback(q0);
        r r0 = new r(viewPager20, this.d);
        this.i = r0;
        tabLayout0.addOnTabSelectedListener(r0);
        if(this.c) {
            o o0 = new o(this);
            this.j = o0;
            this.f.registerAdapterDataObserver(o0);
        }
        this.a();
        tabLayout0.setScrollPosition(viewPager20.getCurrentItem(), 0.0f, true);
    }

    public void detach() {
        if(this.c) {
            Q0 q00 = this.f;
            if(q00 != null) {
                q00.unregisterAdapterDataObserver(this.j);
                this.j = null;
            }
        }
        this.a.removeOnTabSelectedListener(this.i);
        this.b.unregisterOnPageChangeCallback(this.h);
        this.i = null;
        this.h = null;
        this.f = null;
        this.g = false;
    }

    public boolean isAttached() {
        return this.g;
    }
}

