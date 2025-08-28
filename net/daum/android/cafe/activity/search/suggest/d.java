package net.daum.android.cafe.activity.search.suggest;

import android.view.View;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.external.tiara.SearchType;
import net.daum.android.cafe.model.RecentKeyword;
import wd.f;

public final class d implements f {
    public final e a;

    public d(e e0) {
        super();
        this.a = e0;
    }

    @Override  // wd.f
    public void onItemClick(View view0, int v) {
        e e0 = this.a;
        RecentKeyword recentKeyword0 = (RecentKeyword)e0.k.get(v);
        if(recentKeyword0 == null) {
            return;
        }
        if(view0.getId() == T0.item_search_history_button_clear) {
            ((SearchActivity)e0.getContext()).removeRecentKeywords(recentKeyword0.getQuery());
            return;
        }
        String s = ((RecentKeyword)e0.k.get(v)).getQuery();
        ((SearchActivity)e0.getContext()).requestSearch(s, SearchType.recent);
    }
}

