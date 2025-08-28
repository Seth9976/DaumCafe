package net.daum.android.cafe.model;

import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.List;

public class FavoriteFolders extends RequestResult {
    private List favoriteFolders;
    private boolean showBizBoard;

    public FavoriteFolders() {
        super();
        this.favoriteFolders = new ArrayList();
    }

    public List getList() {
        return this.favoriteFolders;
    }

    public boolean isShowBizBoard() {
        return this.showBizBoard;
    }

    public void setList(List list0) {
        this.favoriteFolders = list0;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" FavoriteFolders{favoriteFolders=");
        return a.u(stringBuilder0, this.favoriteFolders, '}');
    }

    public void trimFolderNames() {
        List list0 = this.favoriteFolders;
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            ((FavoriteFolder)object0).trimFolderName();
        }
    }
}

