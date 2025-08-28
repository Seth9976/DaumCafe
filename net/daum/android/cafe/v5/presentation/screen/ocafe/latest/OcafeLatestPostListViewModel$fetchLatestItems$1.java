package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.AdaptedFunctionReference;
import net.daum.android.cafe.v5.domain.model.LatestPostItemsModel;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems.Companion;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeLatestPostListViewModel.fetchLatestItems.1 extends AdaptedFunctionReference implements p {
    public OcafeLatestPostListViewModel.fetchLatestItems.1(Object object0) {
        super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/LatestPostItemsModel;Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;)Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;", 4);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((LatestPostItemsModel)object0), ((d)object1));
    }

    public final Object invoke(LatestPostItemsModel latestPostItemsModel0, d d0) {
        return OcafeLatestPostListViewModel.access$fetchLatestItems$from(((Companion)this.receiver), latestPostItemsModel0, d0);
    }
}

