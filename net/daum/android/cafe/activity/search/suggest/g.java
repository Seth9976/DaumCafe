package net.daum.android.cafe.activity.search.suggest;

import Ra.d;
import androidx.fragment.app.O;

public final class g implements d {
    public final i b;

    public g(i i0) {
        super();
        this.b = i0;
    }

    @Override  // Ra.d
    public final void onKeywordSelect(String s) {
        O o0 = this.b.getActivity();
        if(o0 instanceof d) {
            ((d)o0).onKeywordSelect(s);
        }
    }
}

