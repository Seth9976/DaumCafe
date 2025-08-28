package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.l;
import com.kakao.tiara.data.Search.Builder;
import com.kakao.tiara.data.Search;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.util.x0;

public final class x implements l {
    public final int b;
    public final OtableSearchFragment c;

    public x(OtableSearchFragment otableSearchFragment0, int v) {
        this.b = v;
        this.c = otableSearchFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((String)object0), "keyword");
            OtableSearchFragment otableSearchFragment0 = this.c;
            otableSearchFragment0.getClass();
            if(((String)object0).length() > 0) {
                otableSearchFragment0.hideKeyboard();
                otableSearchFragment0.n().requestSearch(((String)object0));
            }
            else {
                x0.showToast(otableSearchFragment0.getContext(), Z0.SearchContent_toast_empty_search_query);
            }
            Search search0 = new Builder().searchTerm(((String)object0)).searchType("btn").build();
            A.checkNotNullExpressionValue(search0, "build(...)");
            CafeBaseFragment.clickCode$default(otableSearchFragment0, Layer.search_btn_3, search0, null, null, 12, null);
            return L.INSTANCE;
        }
        boolean z = ((Boolean)object0).booleanValue();
        OtableSearchFragment otableSearchFragment1 = this.c;
        otableSearchFragment1.n().setUseSearchHistory(z);
        if(z) {
            otableSearchFragment1.n().getSearchHistory();
            return L.INSTANCE;
        }
        ViewKt.setVisibleOrGone(otableSearchFragment1.m().tvSearchHistoryReset, false);
        otableSearchFragment1.q();
        return L.INSTANCE;
    }
}

