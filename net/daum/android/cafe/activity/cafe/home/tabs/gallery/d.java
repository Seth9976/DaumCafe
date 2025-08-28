package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final PhotoGalleryAdapter.ItemType getType(int v) {
        PhotoGalleryAdapter.ItemType[] arr_photoGalleryAdapter$ItemType = PhotoGalleryAdapter.ItemType.values();
        for(int v1 = 0; v1 < arr_photoGalleryAdapter$ItemType.length; ++v1) {
            PhotoGalleryAdapter.ItemType photoGalleryAdapter$ItemType0 = arr_photoGalleryAdapter$ItemType[v1];
            if(photoGalleryAdapter$ItemType0.ordinal() == v) {
                return photoGalleryAdapter$ItemType0;
            }
        }
        return PhotoGalleryAdapter.ItemType.ItemTwo;
    }
}

