package va;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myhome.B;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FollowingUser;
import ua.k;
import xd.i;

public final class l implements i {
    public final m a;
    public final FollowingUser b;

    public l(m m0, FollowingUser followingUser0) {
        super();
        this.a = m0;
        this.b = followingUser0;
    }

    // 去混淆评级： 低(20)
    @Override  // xd.i
    public int getFavoriteDescription() {
        return this.a.getFavorite().getState().isFavorite() ? Z0.acc_toggle_favorite_unset : Z0.acc_toggle_favorite_set;
    }

    // 去混淆评级： 低(20)
    @Override  // xd.i
    public int getSubscribeDescription() {
        return this.a.getFavorite().getState().isSubscribed() ? Z0.acc_toggle_subscribe_unset : Z0.acc_toggle_subscribe_set;
    }

    @Override  // xd.i
    public void onFavoriteClick() {
        this.a.getSwipeLayout().close();
        k k0 = this.a.getListener();
        FavoriteState favoriteState0 = this.b.getFavoriteState();
        A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
        ((B)k0).onToggleFavorite(this.b, favoriteState0);
    }

    @Override  // xd.i
    public void onSubscribeClick() {
        this.a.getSwipeLayout().close();
        FavoriteState favoriteState0 = this.b.getFavoriteState();
        A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
        ((B)this.a.getListener()).onToggleAlim(this.b, favoriteState0);
    }
}

