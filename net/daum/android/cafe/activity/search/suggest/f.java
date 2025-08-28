package net.daum.android.cafe.activity.search.suggest;

import A7.g;
import io.reactivex.disposables.b;
import net.daum.android.cafe.model.cafesearch.SuggestResult;

public final class f implements g {
    public final int b;
    public final i c;

    public f(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        i i0 = this.c;
        switch(this.b) {
            case 0: {
                b b0 = (b)object0;
                i0.getClass();
                return;
            }
            case 1: {
                SuggestResult suggestResult0 = (SuggestResult)object0;
                i0.getClass();
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                i0.getClass();
            }
        }
    }
}

