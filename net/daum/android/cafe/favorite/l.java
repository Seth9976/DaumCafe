package net.daum.android.cafe.favorite;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public l(s s0) {
        super();
    }

    public final FavoriteActionResultMessageType from(f f0) {
        A.checkNotNullParameter(f0, "actionInfo");
        FavoriteState favoriteState0 = f0.getAfterState();
        Subscribed favoriteState$Favorite$Subscribed0 = Subscribed.INSTANCE;
        if(A.areEqual(favoriteState0, favoriteState$Favorite$Subscribed0)) {
            return FavoriteActionResultMessageType.SUBSCRIBED;
        }
        FavoriteState favoriteState1 = f0.getAfterState();
        None favoriteState$None0 = None.INSTANCE;
        if(A.areEqual(favoriteState1, favoriteState$None0)) {
            return FavoriteActionResultMessageType.FAVORITE_REMOVED;
        }
        if(A.areEqual(f0.getBeforeState(), favoriteState$None0) && A.areEqual(f0.getAfterState(), UnSubscribed.INSTANCE)) {
            return FavoriteActionResultMessageType.FAVORITE_ADDED;
        }
        return !A.areEqual(f0.getBeforeState(), favoriteState$Favorite$Subscribed0) || !A.areEqual(f0.getAfterState(), UnSubscribed.INSTANCE) ? FavoriteActionResultMessageType.NONE : FavoriteActionResultMessageType.UNSUBSCRIBED;
    }
}

