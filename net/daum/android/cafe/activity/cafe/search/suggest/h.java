package net.daum.android.cafe.activity.cafe.search.suggest;

import H9.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.search.j;

public final class h implements c {
    public final i a;

    public h(i i0) {
        super();
        this.a = i0;
    }

    @Override  // H9.c
    public void onClick(String s) {
        A.checkNotNullParameter(s, "query");
        i i0 = this.a;
        ((j)i.access$getBridge$p(i0)).selectSearchQuery(s);
        b b0 = i.access$getPresenter$p(i0);
        if(b0 == null) {
            A.throwUninitializedPropertyAccessException("presenter");
            b0 = null;
        }
        ((f)b0).addSearchHistory(s);
        i.access$getSearchContentsClickCode$p(i0).clickHistoryItem(s);
    }

    @Override  // H9.c
    public void onClickRemove(String s) {
        A.checkNotNullParameter(s, "query");
        b b0 = i.access$getPresenter$p(this.a);
        if(b0 == null) {
            A.throwUninitializedPropertyAccessException("presenter");
            b0 = null;
        }
        ((f)b0).removeSearchHistory(s);
    }
}

