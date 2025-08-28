package net.daum.android.cafe.activity.search;

import Ra.b;
import U7.l;
import Yb.g;
import android.content.Intent;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V;
import net.daum.android.cafe.activity.search.event.SearchErrorEvent.ErrorEventType;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam.Post;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.util.setting.SettingManager;

public final class c implements l {
    public final int b;
    public final SearchActivity c;

    public c(SearchActivity searchActivity0, int v) {
        this.b = v;
        this.c = searchActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        SearchActivity searchActivity0 = this.c;
        switch(this.b) {
            case 0: {
                boolean z = ((Boolean)object0).booleanValue();
                searchActivity0.getClass();
                SettingManager.setSearchRecentKeywordOn(z);
                searchActivity0.refreshBtnClearRecentQueryVisibility();
                searchActivity0.i().setRecentKeywordVisible(z);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((h)object0), "factory");
                Intent intent0 = searchActivity0.getIntent();
                A.checkNotNullExpressionValue(intent0, "getIntent(...)");
                SearchTargetInitParam searchTargetInitParam0 = (SearchTargetInitParam)y.getParcelableExtraCompat(intent0, "SEARCH_TARGET", SearchTargetInitParam.class);
                if(searchTargetInitParam0 == null) {
                    searchTargetInitParam0 = new Post(null, null, 3, null);
                }
                String s = searchActivity0.getIntent().getStringExtra("SEARCH_QUERY");
                if(s == null) {
                    s = "";
                }
                return ((V)(((h)object0))).create(searchTargetInitParam0, s, searchActivity0.getIntent().getBooleanExtra("SKIP_CLICK_LOG", false));
            }
            case 2: {
                List list0 = (List)object0;
                searchActivity0.refreshBtnClearRecentQueryVisibility();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((g)object0), "it");
                searchActivity0.i().setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.LoginSuccess));
                return L.INSTANCE;
            }
        }
    }
}

