package com.kakao.kphotopicker.loader;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kphotopicker/loader/GalleryType;", "", "(Ljava/lang/String;I)V", "getMediaPermissions", "", "", "getMediaPermissions$kphotopicker_release", "()[Ljava/lang/String;", "VideoOnly", "ImageOnly", "AllMedia", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GalleryType extends Enum {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[GalleryType.values().length];
            try {
                arr_v[GalleryType.AllMedia.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[GalleryType.ImageOnly.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[GalleryType.VideoOnly.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final a $ENTRIES;
    private static final GalleryType[] $VALUES;
    public static final enum GalleryType AllMedia;
    public static final enum GalleryType ImageOnly;
    public static final enum GalleryType VideoOnly;

    private static final GalleryType[] $values() [...] // Inlined contents

    static {
        GalleryType.VideoOnly = new GalleryType("VideoOnly", 0);
        GalleryType.ImageOnly = new GalleryType("ImageOnly", 1);
        GalleryType.AllMedia = new GalleryType("AllMedia", 2);
        GalleryType[] arr_galleryType = {GalleryType.VideoOnly, GalleryType.ImageOnly, GalleryType.AllMedia};
        GalleryType.$VALUES = arr_galleryType;
        A.checkNotNullParameter(arr_galleryType, "entries");
        GalleryType.$ENTRIES = new EnumEntriesList(arr_galleryType);
    }

    private GalleryType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return GalleryType.$ENTRIES;
    }

    public final String[] getMediaPermissions$kphotopicker_release() {
        int v = WhenMappings.$EnumSwitchMapping$0[this.ordinal()];
        switch(v) {
            case 1: {
                return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
            }
            case 2: {
                return new String[]{"android.permission.READ_MEDIA_IMAGES"};
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return new String[]{"android.permission.READ_MEDIA_VIDEO"};
            }
        }
    }

    public static GalleryType valueOf(String s) {
        return (GalleryType)Enum.valueOf(GalleryType.class, s);
    }

    public static GalleryType[] values() {
        return (GalleryType[])GalleryType.$VALUES.clone();
    }
}

