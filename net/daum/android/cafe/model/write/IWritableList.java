package net.daum.android.cafe.model.write;

import java.util.ArrayList;

public interface IWritableList {
    ArrayList getAttachableFileList();

    int getContentCount();

    int getFileCount();

    int getImageCount();

    int getMapCount();

    int getVideoCount();

    boolean isOverContentsForAlbum();

    boolean isOverContentsForMemo();
}

