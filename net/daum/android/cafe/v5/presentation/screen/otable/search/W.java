package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.p;
import android.os.Bundle;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class w implements p {
    public final OtableSearchFragment b;

    public w(OtableSearchFragment otableSearchFragment0) {
        super();
        this.b = otableSearchFragment0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((String)object0), "<unused var>");
        A.checkNotNullParameter(((Bundle)object1), "bundle");
        String s = ((Bundle)object1).getString("EXTRA_KEY_KEYWORD");
        if(s != null) {
            this.b.m().viewSearchBar.setKeyword(s);
            this.b.n().fetchHistories();
        }
        return L.INSTANCE;
    }
}

