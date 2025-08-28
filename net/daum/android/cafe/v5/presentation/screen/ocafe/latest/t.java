package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems;

public final class t implements l {
    public final int b;

    public t(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.invokeSuspend$lambda$1(((h)object0));
            }
            case 1: {
                A.checkNotNullParameter(((h)object0), "$this$launchInScopeWithState");
                return ((h)object0).getLatestPostItems();
            }
            default: {
                A.checkNotNullParameter(((LatestPostItems)object0), "it");
                return Boolean.valueOf(((LatestPostItems)object0).getPostList().isEmpty());
            }
        }
    }
}

