package pc;

import net.daum.android.cafe.uploader.UploadContentType;

public abstract class m {
    public static final int[] a;

    static {
        int[] arr_v = new int[UploadContentType.values().length];
        m.a = arr_v;
        try {
            arr_v[UploadContentType.APPHOME_BACKGROUND.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[UploadContentType.JOIN_PROFILE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[UploadContentType.CAFE_IMAGE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[UploadContentType.ATTACH_FILE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

