package net.daum.android.cafe.favorite;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class f {
    public static final int $stable = 8;
    public final FavoriteState b;
    public final FavoriteToggleType c;

    public f(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, s s0) {
        super();
        this.b = favoriteState0;
        this.c = favoriteToggleType0;
    }

    public final boolean canSuggestSubscribe() {
        return A.areEqual(this.getBeforeState(), None.INSTANCE) && this.getToggleType() == FavoriteToggleType.Favorite;
    }

    public final FavoriteState getAfterState() {
        return this.getBeforeState().afterToggle(this.getToggleType());
    }

    public FavoriteState getBeforeState() {
        return this.b;
    }

    public FavoriteToggleType getToggleType() {
        return this.c;
    }

    public final boolean isToggleSubscribeOn() {
        return this.getAfterState().isSubscribed();
    }
}

