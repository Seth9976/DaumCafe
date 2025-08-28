package net.daum.android.cafe.activity.cafe.menu.view;

import net.daum.android.cafe.favorite.a;
import net.daum.android.cafe.model.FolderType;

public interface b {
    void onClickCloseDrawer();

    void onRequestFavoriteBoardAction(a arg1);

    void onRequestGetBoardList(String arg1);

    void toggleMenuFolder(FolderType arg1, String arg2);
}

