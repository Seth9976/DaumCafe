package E9;

import O1.n;
import kotlin.jvm.internal.A;

public final class m extends n {
    public final o a;

    public m(o o0) {
        this.a = o0;
        super();
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        o o0 = this.a;
        if(o.access$hasResultInCurrentView(o0, v)) {
            return;
        }
        d d0 = o.access$getPresenter$p(o0);
        d d1 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("presenter");
            d0 = null;
        }
        ((l)d0).initDefaultParams();
        d d2 = o.access$getPresenter$p(o0);
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("presenter");
        }
        else {
            d1 = d2;
        }
        ((l)d1).requestInnerSearch();
    }
}

