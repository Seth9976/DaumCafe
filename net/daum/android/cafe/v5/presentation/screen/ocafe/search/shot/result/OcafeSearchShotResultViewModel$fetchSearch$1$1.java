package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.AdaptedFunctionReference;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchResultModel;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPostPage.Companion;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotResultViewModel.fetchSearch.1.1 extends AdaptedFunctionReference implements p {
    public OcafeSearchShotResultViewModel.fetchSearch.1.1(Object object0) {
        super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchResultModel;)Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPostPage;", 4);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OcafeShotSearchResultModel)object0), ((d)object1));
    }

    public final Object invoke(OcafeShotSearchResultModel ocafeShotSearchResultModel0, d d0) {
        return OcafeSearchShotResultViewModel.access$fetchSearch$lambda$5$from(((Companion)this.receiver), ocafeShotSearchResultModel0, d0);
    }
}

