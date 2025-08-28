package F9;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.cafe.search.content.list.SearchType;

public final class u {
    public u(s s0) {
        super();
    }

    public final SearchType getType(int v) {
        SearchType[] arr_searchType = SearchType.values();
        for(int v1 = 0; v1 < arr_searchType.length; ++v1) {
            SearchType searchType0 = arr_searchType[v1];
            if(searchType0.ordinal() == v) {
                return searchType0;
            }
        }
        return SearchType.BOARD_ARTICLE;
    }
}

