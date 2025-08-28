package net.daum.android.cafe.activity.search.result.name;

import Ra.c;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;

public final class r implements c {
    public final SearchNameResultFragment b;

    public r(SearchNameResultFragment searchNameResultFragment0) {
        super();
        this.b = searchNameResultFragment0;
    }

    @Override  // Ra.c
    public void onSelectCafe(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpName");
        O o0 = this.b.requireActivity();
        c c0 = o0 instanceof c ? ((c)o0) : null;
        if(c0 != null) {
            c0.onSelectCafe(s, s1);
        }
    }
}

