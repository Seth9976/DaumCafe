package ua;

import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FollowingUser;

public interface k {
    void onOpenSwipeLayout(FollowingUser arg1);

    void onToggleAlim(FollowingUser arg1, FavoriteState arg2);

    void onToggleFavorite(FollowingUser arg1, FavoriteState arg2);

    void onUserIconClick(FollowingUser arg1);

    void onUserLayoutClick(FollowingUser arg1);
}

