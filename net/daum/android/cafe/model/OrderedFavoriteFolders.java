package net.daum.android.cafe.model;

import java.util.ArrayList;
import java.util.List;

public class OrderedFavoriteFolders {
    private final List favoriteFolderList;

    public OrderedFavoriteFolders() {
        super();
        this.favoriteFolderList = new ArrayList();
    }

    public void addAll(List list0) {
        this.favoriteFolderList.addAll(list0);
    }
}

