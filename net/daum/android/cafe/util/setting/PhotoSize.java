package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u000E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000EB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/util/setting/PhotoSize;", "", "size", "", "sizeString", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getSize", "()I", "getSizeString", "()Ljava/lang/String;", "STANDARD", "ORIGIN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PhotoSize extends Enum {
    private static final a $ENTRIES;
    private static final PhotoSize[] $VALUES;
    public static final q Companion;
    public static final enum PhotoSize ORIGIN;
    public static final enum PhotoSize STANDARD;
    private final int size;
    private final String sizeString;

    private static final PhotoSize[] $values() [...] // Inlined contents

    static {
        PhotoSize.STANDARD = new PhotoSize("STANDARD", 0, 0x400, "1024");
        PhotoSize.ORIGIN = new PhotoSize("ORIGIN", 1, 0, "origin");
        PhotoSize[] arr_photoSize = {PhotoSize.STANDARD, PhotoSize.ORIGIN};
        PhotoSize.$VALUES = arr_photoSize;
        A.checkNotNullParameter(arr_photoSize, "entries");
        PhotoSize.$ENTRIES = new EnumEntriesList(arr_photoSize);
        PhotoSize.Companion = new q(null);
    }

    private PhotoSize(String s, int v, int v1, String s1) {
        super(s, v);
        this.size = v1;
        this.sizeString = s1;
    }

    public static a getEntries() {
        return PhotoSize.$ENTRIES;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getSizeString() {
        return this.sizeString;
    }

    public static PhotoSize valueOf(String s) {
        return (PhotoSize)Enum.valueOf(PhotoSize.class, s);
    }

    public static PhotoSize[] values() {
        return (PhotoSize[])PhotoSize.$VALUES.clone();
    }
}

