package net.daum.android.cafe.activity.cafe.search.suggest;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.setting.SettingManager;

public final class f implements b {
    public static final int $stable;
    public final c a;
    public final a b;

    public f(c c0, a a0) {
        A.checkNotNullParameter(c0, "view");
        A.checkNotNullParameter(a0, "interactor");
        super();
        this.a = c0;
        this.b = a0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.b
    public void addSearchHistory(String s) {
        A.checkNotNullParameter(s, "query");
        if(SettingManager.isUsingSearchHistory()) {
            e e0 = new e(this, 1);
            ((SearchContentsHistoryInteractorImpl)this.b).addRecentSearchHistory(s, e0);
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.b
    public void getSearchHistory() {
        e e0 = new e(this, 0);
        ((SearchContentsHistoryInteractorImpl)this.b).getRecentSearchHistory(e0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.b
    public void init() {
        boolean z = SettingManager.isUsingSearchHistory();
        c c0 = this.a;
        ((i)c0).initHistoryView(z);
        if(z) {
            this.getSearchHistory();
            return;
        }
        ((i)c0).showSearchHistoryOff();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.b
    public void removeAllHistory() {
        net.daum.android.cafe.activity.cafe.menu.view.a a0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 2);
        ((SearchContentsHistoryInteractorImpl)this.b).removeAllSearchHistory(a0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.b
    public void removeSearchHistory(String s) {
        A.checkNotNullParameter(s, "query");
        Aa.b b0 = new Aa.b(26, this, s);
        ((SearchContentsHistoryInteractorImpl)this.b).removeSearchHistory(s, b0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.b
    public void setUseSearchHistory(boolean z) {
        SettingManager.setUsingSearchHistory(z);
    }
}

