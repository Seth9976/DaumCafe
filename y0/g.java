package y0;

import android.graphics.drawable.Icon;
import android.net.Uri;

public abstract class g {
    public static int a(Object object0) {
        return ((Icon)object0).getResId();
    }

    public static String b(Object object0) {
        return ((Icon)object0).getResPackage();
    }

    public static int c(Object object0) {
        return ((Icon)object0).getType();
    }

    public static Uri d(Object object0) {
        return ((Icon)object0).getUri();
    }
}

