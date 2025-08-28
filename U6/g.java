package U6;

import B6.c;
import L1.k;
import S6.b;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import java.util.Objects;

public final class g implements k {
    public final ViewPager b;
    public final e c;
    public final RecyclerView d;
    public final V6.e e;

    public g(Context context0, b b0, ViewPager viewPager0, RecyclerView recyclerView0, V6.e e0) {
        super();
        this.b = viewPager0;
        e e1 = new e(context0);
        this.c = e1;
        e1.setEmoticonClickListener(b0);
        viewPager0.setOffscreenPageLimit(1);
        viewPager0.setAdapter(e1);
        viewPager0.addOnPageChangeListener(this);
        this.d = recyclerView0;
        this.e = e0;
        e0.setOnTabListener(new f(this, viewPager0));
    }

    public void onConfigurationChanged() {
        e e0 = this.c;
        if(e0 != null) {
            this.b.setAdapter(e0);
            e0.notifyDataSetChanged();
            this.b.setCurrentItem(this.b.getCurrentItem());
        }
    }

    @Override  // L1.k
    public void onPageScrollStateChanged(int v) {
    }

    @Override  // L1.k
    public void onPageScrolled(int v, float f, int v1) {
    }

    @Override  // L1.k
    public void onPageSelected(int v) {
        V6.e e0 = this.e;
        if(e0 != null) {
            RecyclerView recyclerView0 = this.d;
            if(recyclerView0 != null) {
                int v1 = 3;
                f1 f10 = recyclerView0.getLayoutManager();
                Objects.requireNonNull(f10);
                if(v < ((LinearLayoutManager)f10).findLastCompletelyVisibleItemPosition()) {
                    recyclerView0.getLayoutManager().scrollToPosition(v);
                }
                else {
                    if(v != e0.getItemCount() - 3) {
                        v1 = 2;
                    }
                    ((LinearLayoutManager)recyclerView0.getLayoutManager()).scrollToPositionWithOffset(v, recyclerView0.getWidth() - recyclerView0.getContext().getResources().getDimensionPixelSize(c.emoticon_tab_width) * v1);
                }
            }
            e0.getItem(v).actionTrack();
            e0.updateSelectedPosition(v);
            V6.f f0 = this.e.getItem(v);
            if(f0 != null) {
                f0.onSelected();
            }
        }
    }

    public void setCurrentItem(int v) {
        this.b.setCurrentItem(v, false);
    }

    public void setItems(List list0) {
        this.c.setItems(list0);
    }
}

