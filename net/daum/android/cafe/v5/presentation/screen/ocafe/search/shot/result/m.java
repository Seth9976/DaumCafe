package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.a;
import U7.l;
import kotlin.L;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;
import net.daum.android.cafe.v5.presentation.model.OcafeRelateShot;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPostPage;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class m implements a {
    public final int b;
    public final Object c;
    public final Object d;

    public m(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            ((l)this.c).invoke(((OcafeRelateShot)this.d));
            return L.INSTANCE;
        }
        h h0 = ((OcafeSearchShotResultViewModel)this.c).r.invoke(((ShotSearchRequestModel)this.d));
        h h1 = ((OcafeSearchShotResultViewModel)this.c).ignoreCommonError(h0);
        h h2 = ((OcafeSearchShotResultViewModel)this.c).showLoading(h1);
        OcafeSearchShotResultViewModel.fetchSearch.1.1 ocafeSearchShotResultViewModel$fetchSearch$1$10 = new OcafeSearchShotResultViewModel.fetchSearch.1.1(OcafeShotSearchPostPage.Companion);
        h h3 = ((OcafeSearchShotResultViewModel)this.c).mapData(h2, ocafeSearchShotResultViewModel$fetchSearch$1$10);
        i i0 = new i(25);
        OcafeSearchShotResultViewModel.fetchSearch.1.3 ocafeSearchShotResultViewModel$fetchSearch$1$30 = new OcafeSearchShotResultViewModel.fetchSearch.1.3(null);
        return ((OcafeSearchShotResultViewModel)this.c).mapToErrorIfSuccess(h3, i0, ocafeSearchShotResultViewModel$fetchSearch$1$30);
    }
}

