package yb;

import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;

public abstract class a {
    public static final int[] a;

    static {
        int[] arr_v = new int[WriteContentType.values().length];
        a.a = arr_v;
        try {
            arr_v[WriteContentType.TEXT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[WriteContentType.IMAGE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[WriteContentType.MOVIE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[WriteContentType.MAP.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[WriteContentType.LINK.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[WriteContentType.STICKER.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            a.a[WriteContentType.FILE.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

