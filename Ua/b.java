package ua;

import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FavoriteFolder;
import xa.a;

public interface b extends a {
    void onBoardImageClick(FavoriteFolder arg1);

    void onBoardLayoutClick(FavoriteFolder arg1);

    @Override  // xa.a
    void onEditClick(int arg1);

    void onFavoriteClick(FavoriteFolder arg1, FavoriteState arg2);

    void onOpenSwipeLayout(FavoriteFolder arg1);

    void onSubscribeClick(FavoriteFolder arg1, FavoriteState arg2);
}

