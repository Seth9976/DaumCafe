package va;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myhome.j;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FavoriteFolder;
import ua.b;
import xd.i;

public final class c implements i {
    public final d a;
    public final FavoriteFolder b;

    public c(d d0, FavoriteFolder favoriteFolder0) {
        super();
        this.a = d0;
        this.b = favoriteFolder0;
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
        b b0 = this.a.getListener();
        if(b0 != null) {
            FavoriteState favoriteState0 = this.b.getFavoriteState();
            A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
            ((j)b0).onFavoriteClick(this.b, favoriteState0);
        }
    }

    @Override  // xd.i
    public void onSubscribeClick() {
        this.a.getSwipeLayout().close();
        b b0 = this.a.getListener();
        if(b0 != null) {
            FavoriteState favoriteState0 = this.b.getFavoriteState();
            A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
            ((j)b0).onSubscribeClick(this.b, favoriteState0);
        }
    }
}

