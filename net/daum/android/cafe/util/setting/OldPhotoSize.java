package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u0000 \u000F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000FB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/util/setting/OldPhotoSize;", "", "size", "", "sizeString", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getSize", "()I", "getSizeString", "()Ljava/lang/String;", "NORMAL", "BIG", "ORIGIN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OldPhotoSize extends Enum {
    private static final a $ENTRIES;
    private static final OldPhotoSize[] $VALUES;
    public static final enum OldPhotoSize BIG;
    public static final o Companion;
    public static final enum OldPhotoSize NORMAL;
    public static final enum OldPhotoSize ORIGIN;
    private final int size;
    private final String sizeString;

    private static final OldPhotoSize[] $values() [...] // Inlined contents

    static {
        OldPhotoSize.NORMAL = new OldPhotoSize("NORMAL", 0, 720, "720");
        OldPhotoSize.BIG = new OldPhotoSize("BIG", 1, 0x400, "1024");
        OldPhotoSize.ORIGIN = new OldPhotoSize("ORIGIN", 2, 0, "origin");
        OldPhotoSize[] arr_oldPhotoSize = {OldPhotoSize.NORMAL, OldPhotoSize.BIG, OldPhotoSize.ORIGIN};
        OldPhotoSize.$VALUES = arr_oldPhotoSize;
        A.checkNotNullParameter(arr_oldPhotoSize, "entries");
        OldPhotoSize.$ENTRIES = new EnumEntriesList(arr_oldPhotoSize);
        OldPhotoSize.Companion = new o(null);
    }

    private OldPhotoSize(String s, int v, int v1, String s1) {
        super(s, v);
        this.size = v1;
        this.sizeString = s1;
    }

    public static final OldPhotoSize get(int v) {
        return OldPhotoSize.Companion.get(v);
    }

    public static a getEntries() {
        return OldPhotoSize.$ENTRIES;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getSizeString() {
        return this.sizeString;
    }

    public static OldPhotoSize valueOf(String s) {
        return (OldPhotoSize)Enum.valueOf(OldPhotoSize.class, s);
    }

    public static OldPhotoSize[] values() {
        return (OldPhotoSize[])OldPhotoSize.$VALUES.clone();
    }
}

