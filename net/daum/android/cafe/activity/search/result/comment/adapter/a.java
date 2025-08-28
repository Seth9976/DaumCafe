package net.daum.android.cafe.activity.search.result.comment.adapter;

import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final SearchCommentResultAdapter.Type getType(int v) {
        SearchCommentResultAdapter.Type[] arr_searchCommentResultAdapter$Type = SearchCommentResultAdapter.Type.values();
        for(int v1 = 0; v1 < arr_searchCommentResultAdapter$Type.length; ++v1) {
            SearchCommentResultAdapter.Type searchCommentResultAdapter$Type0 = arr_searchCommentResultAdapter$Type[v1];
            if(searchCommentResultAdapter$Type0.ordinal() == v) {
                return searchCommentResultAdapter$Type0;
            }
        }
        return SearchCommentResultAdapter.Type.Loading;
    }
}

