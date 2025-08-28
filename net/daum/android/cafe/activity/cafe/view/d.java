package net.daum.android.cafe.activity.cafe.view;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.menu.view.b;
import net.daum.android.cafe.favorite.a;
import net.daum.android.cafe.model.FolderType;

public final class d implements b {
    public final CafeViewController a;

    public d(CafeViewController cafeViewController0) {
        super();
        this.a = cafeViewController0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.menu.view.b
    public void onClickCloseDrawer() {
        this.a.closeDrawer();
    }

    @Override  // net.daum.android.cafe.activity.cafe.menu.view.b
    public void onRequestFavoriteBoardAction(a a0) {
        A.checkNotNullParameter(a0, "info");
        boolean z = a0.shouldRequestInsert();
        CafeViewController cafeViewController0 = this.a;
        if(z) {
            CafeViewController.access$getViewModel(cafeViewController0).insertFavoriteBoard(a0);
            return;
        }
        if(a0.shouldRequestDelete()) {
            CafeViewController.access$getViewModel(cafeViewController0).deleteFavoriteBoard(a0);
            return;
        }
        if(a0.shouldRequestModify()) {
            CafeViewController.access$getViewModel(cafeViewController0).modifyFavoriteBoard(a0);
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.menu.view.b
    public void onRequestGetBoardList(String s) {
        A.checkNotNullParameter(s, "grpcode");
        CafeViewController.access$getViewModel(this.a).getBoardList(s);
    }

    @Override  // net.daum.android.cafe.activity.cafe.menu.view.b
    public void toggleMenuFolder(FolderType folderType0, String s) {
        A.checkNotNullParameter(folderType0, "type");
        A.checkNotNullParameter(s, "fldid");
        CafeViewController.access$getViewModel(this.a).toggleMenuFolder(folderType0, s);
    }
}

