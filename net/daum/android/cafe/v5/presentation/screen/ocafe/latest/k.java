package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.domain.model.request.PostPagingInfoRequestModel;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems;

public final class k implements a {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                ((OcafeLatestPostFragment)object0).p().fetchMoreLatestItems();
                return L.INSTANCE;
            }
            case 1: {
                ((OcafeLatestPostFragment)object0).p().fetchInitLatestItems();
                return L.INSTANCE;
            }
            case 2: {
                ((OcafeLatestPostFragment)object0).p().fetchInitLatestItems();
                return L.INSTANCE;
            }
            default: {
                ((OcafeLatestPostListViewModel)object0).getClass();
                PostPagingInfoRequestModel postPagingInfoRequestModel0 = new PostPagingInfoRequestModel(null);
                return ((OcafeLatestPostListViewModel)object0).onSuccess(((OcafeLatestPostListViewModel)object0).mapToErrorIfSuccess(((OcafeLatestPostListViewModel)object0).ignoreCommonError(((OcafeLatestPostListViewModel)object0).mapData(((OcafeLatestPostListViewModel)object0).r.invoke(postPagingInfoRequestModel0), new OcafeLatestPostListViewModel.fetchLatestItems.1(LatestPostItems.Companion))), new t(2), new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.2(null)), new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.3(((OcafeLatestPostListViewModel)object0), null));
            }
        }
    }
}

