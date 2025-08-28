package net.daum.android.cafe.image;

import Zb.a;
import Zb.b;
import Zb.d;
import Zb.f;
import Zb.h;
import Zb.j;
import Zb.l;
import Zb.n;
import Zb.p;
import Zb.r;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\t\b\u0012¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0012\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u0013H\u0002J\u0012\u0010\u0014\u001A\u00020\u00152\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013H&R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000F¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/image/ImageType;", "", "<init>", "(Ljava/lang/String;I)V", "pattern", "Ljava/util/regex/Pattern;", "(Ljava/lang/String;ILjava/util/regex/Pattern;)V", "UF_CDN_MOBILE_THUMB", "UF_CDN_MOBILE_ORIGINAL", "UF_CDN_ORIGINAL", "PDS", "OLD_UF", "UF_NEW_PATTERN", "TENTH2_THUMB_PATTERN", "TENTH2_PATTERN", "NO_IMAGE", "hasMatchesPattern", "", "imageUrl", "", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class ImageType extends Enum {
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.NO_IMAGE", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NO_IMAGE extends ImageType {
        public NO_IMAGE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new b(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.OLD_UF", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OLD_UF extends ImageType {
        public OLD_UF(String s, int v) {
            super(s, v, d.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new d(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.PDS", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PDS extends ImageType {
        public PDS(String s, int v) {
            super(s, v, f.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new f(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.TENTH2_PATTERN", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TENTH2_PATTERN extends ImageType {
        public TENTH2_PATTERN(String s, int v) {
            super(s, v, h.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new h(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.TENTH2_THUMB_PATTERN", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TENTH2_THUMB_PATTERN extends ImageType {
        public TENTH2_THUMB_PATTERN(String s, int v) {
            super(s, v, j.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new j(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.UF_CDN_MOBILE_ORIGINAL", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UF_CDN_MOBILE_ORIGINAL extends ImageType {
        public UF_CDN_MOBILE_ORIGINAL(String s, int v) {
            super(s, v, n.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new n(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.UF_CDN_MOBILE_THUMB", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UF_CDN_MOBILE_THUMB extends ImageType {
        public UF_CDN_MOBILE_THUMB(String s, int v) {
            super(s, v, p.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new p(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.UF_CDN_ORIGINAL", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UF_CDN_ORIGINAL extends ImageType {
        public UF_CDN_ORIGINAL(String s, int v) {
            super(s, v, r.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new r(s);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/image/ImageType.UF_NEW_PATTERN", "Lnet/daum/android/cafe/image/ImageType;", "create", "Lnet/daum/android/cafe/image/matcher/ImageMatcher;", "imageUrl", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UF_NEW_PATTERN extends ImageType {
        public UF_NEW_PATTERN(String s, int v) {
            super(s, v, l.PATTERN, null);
        }

        @Override  // net.daum.android.cafe.image.ImageType
        public a create(String s) {
            A.checkNotNull(s);
            return new l(s);
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final ImageType[] $VALUES;
    public static final net.daum.android.cafe.image.b Companion;
    public static final enum ImageType NO_IMAGE;
    public static final enum ImageType OLD_UF;
    public static final enum ImageType PDS;
    public static final enum ImageType TENTH2_PATTERN;
    public static final enum ImageType TENTH2_THUMB_PATTERN;
    public static final enum ImageType UF_CDN_MOBILE_ORIGINAL;
    public static final enum ImageType UF_CDN_MOBILE_THUMB;
    public static final enum ImageType UF_CDN_ORIGINAL;
    public static final enum ImageType UF_NEW_PATTERN;
    private Pattern pattern;

    private static final ImageType[] $values() [...] // Inlined contents

    static {
        ImageType.UF_CDN_MOBILE_THUMB = new UF_CDN_MOBILE_THUMB("UF_CDN_MOBILE_THUMB", 0);
        ImageType.UF_CDN_MOBILE_ORIGINAL = new UF_CDN_MOBILE_ORIGINAL("UF_CDN_MOBILE_ORIGINAL", 1);
        ImageType.UF_CDN_ORIGINAL = new UF_CDN_ORIGINAL("UF_CDN_ORIGINAL", 2);
        ImageType.PDS = new PDS("PDS", 3);
        ImageType.OLD_UF = new OLD_UF("OLD_UF", 4);
        ImageType.UF_NEW_PATTERN = new UF_NEW_PATTERN("UF_NEW_PATTERN", 5);
        ImageType.TENTH2_THUMB_PATTERN = new TENTH2_THUMB_PATTERN("TENTH2_THUMB_PATTERN", 6);
        ImageType.TENTH2_PATTERN = new TENTH2_PATTERN("TENTH2_PATTERN", 7);
        ImageType.NO_IMAGE = new NO_IMAGE("NO_IMAGE", 8);
        ImageType[] arr_imageType = {ImageType.UF_CDN_MOBILE_THUMB, ImageType.UF_CDN_MOBILE_ORIGINAL, ImageType.UF_CDN_ORIGINAL, ImageType.PDS, ImageType.OLD_UF, ImageType.UF_NEW_PATTERN, ImageType.TENTH2_THUMB_PATTERN, ImageType.TENTH2_PATTERN, ImageType.NO_IMAGE};
        ImageType.$VALUES = arr_imageType;
        A.checkNotNullParameter(arr_imageType, "entries");
        ImageType.$ENTRIES = new EnumEntriesList(arr_imageType);
        ImageType.Companion = new net.daum.android.cafe.image.b(null);
    }

    private ImageType(String s, int v) {
        super(s, v);
    }

    private ImageType(String s, int v, Pattern pattern0) {
        super(s, v);
        this.pattern = pattern0;
    }

    public ImageType(String s, int v, Pattern pattern0, s s1) {
        this(s, v, pattern0);
    }

    public ImageType(String s, int v, s s1) {
        this(s, v);
    }

    public abstract a create(String arg1);

    public static kotlin.enums.a getEntries() {
        return ImageType.$ENTRIES;
    }

    private final boolean hasMatchesPattern(String s) {
        Pattern pattern0 = this.pattern;
        if(pattern0 != null) {
            A.checkNotNull(pattern0);
            return pattern0.matcher(s).matches();
        }
        return false;
    }

    public static ImageType valueOf(String s) {
        return (ImageType)Enum.valueOf(ImageType.class, s);
    }

    public static ImageType[] values() {
        return (ImageType[])ImageType.$VALUES.clone();
    }
}

