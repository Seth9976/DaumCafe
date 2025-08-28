package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "ItemOne", "ItemTwo", "ItemThree", "ItemTwoOne", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PhotoGalleryAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final PhotoGalleryAdapter.ItemType[] $VALUES;
    public static final d Companion;
    public static final enum PhotoGalleryAdapter.ItemType ItemOne;
    public static final enum PhotoGalleryAdapter.ItemType ItemThree;
    public static final enum PhotoGalleryAdapter.ItemType ItemTwo;
    public static final enum PhotoGalleryAdapter.ItemType ItemTwoOne;

    private static final PhotoGalleryAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        PhotoGalleryAdapter.ItemType.ItemOne = new PhotoGalleryAdapter.ItemType("ItemOne", 0);
        PhotoGalleryAdapter.ItemType.ItemTwo = new PhotoGalleryAdapter.ItemType("ItemTwo", 1);
        PhotoGalleryAdapter.ItemType.ItemThree = new PhotoGalleryAdapter.ItemType("ItemThree", 2);
        PhotoGalleryAdapter.ItemType.ItemTwoOne = new PhotoGalleryAdapter.ItemType("ItemTwoOne", 3);
        PhotoGalleryAdapter.ItemType[] arr_photoGalleryAdapter$ItemType = {PhotoGalleryAdapter.ItemType.ItemOne, PhotoGalleryAdapter.ItemType.ItemTwo, PhotoGalleryAdapter.ItemType.ItemThree, PhotoGalleryAdapter.ItemType.ItemTwoOne};
        PhotoGalleryAdapter.ItemType.$VALUES = arr_photoGalleryAdapter$ItemType;
        A.checkNotNullParameter(arr_photoGalleryAdapter$ItemType, "entries");
        PhotoGalleryAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_photoGalleryAdapter$ItemType);
        PhotoGalleryAdapter.ItemType.Companion = new d(null);
    }

    private PhotoGalleryAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PhotoGalleryAdapter.ItemType.$ENTRIES;
    }

    public static PhotoGalleryAdapter.ItemType valueOf(String s) {
        return (PhotoGalleryAdapter.ItemType)Enum.valueOf(PhotoGalleryAdapter.ItemType.class, s);
    }

    public static PhotoGalleryAdapter.ItemType[] values() {
        return (PhotoGalleryAdapter.ItemType[])PhotoGalleryAdapter.ItemType.$VALUES.clone();
    }
}

