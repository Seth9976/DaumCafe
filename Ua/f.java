package ua;

import net.daum.android.cafe.model.Cafe;
import xa.a;

public interface f extends a {
    void onClickCafeImage(Cafe arg1);

    void onClickCafeLayout(Cafe arg1);

    void onClickErrorSearchButton();

    @Override  // xa.a
    void onEditClick(int arg1);

    void onToggleFavorite(Cafe arg1);
}

