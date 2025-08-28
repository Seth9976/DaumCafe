package y0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.l;
import java.io.InputStream;

public abstract class e {
    public static IconCompat a(Icon icon0) {
        l.checkNotNull(icon0);
        switch(g.c(icon0)) {
            case 2: {
                return IconCompat.createWithResource(null, g.b(icon0), g.a(icon0));
            }
            case 4: {
                return IconCompat.createWithContentUri(e.b(icon0));
            }
            case 6: {
                return IconCompat.createWithAdaptiveBitmapContentUri(e.b(icon0));
            }
            default: {
                IconCompat iconCompat0 = new IconCompat(-1);
                iconCompat0.a = icon0;
                return iconCompat0;
            }
        }
    }

    public static Uri b(Object object0) {
        return g.d(object0);
    }

    public static Drawable c(Icon icon0, Context context0) {
        return icon0.loadDrawable(context0);
    }

    public static Icon d(IconCompat iconCompat0, Context context0) {
        Icon icon0;
        switch(iconCompat0.mType) {
            case -1: {
                return (Icon)iconCompat0.a;
            }
            case 1: {
                icon0 = Icon.createWithBitmap(((Bitmap)iconCompat0.a));
                goto label_20;
            }
            case 2: {
                icon0 = Icon.createWithResource(iconCompat0.getResPackage(), iconCompat0.mInt1);
                goto label_20;
            }
            case 3: {
                icon0 = Icon.createWithData(((byte[])iconCompat0.a), iconCompat0.mInt1, iconCompat0.mInt2);
                goto label_20;
            }
            case 4: {
                icon0 = Icon.createWithContentUri(((String)iconCompat0.a));
                goto label_20;
            }
            case 5: {
                icon0 = f.b(((Bitmap)iconCompat0.a));
                goto label_20;
            }
            case 6: {
                if(Build.VERSION.SDK_INT >= 30) {
                    icon0 = h.a(iconCompat0.getUri());
                }
                else {
                    if(context0 == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat0.getUri());
                    }
                    InputStream inputStream0 = iconCompat0.getUriInputStream(context0);
                    if(inputStream0 == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat0.getUri());
                    }
                    icon0 = f.b(BitmapFactory.decodeStream(inputStream0));
                }
            label_20:
                ColorStateList colorStateList0 = iconCompat0.mTintList;
                if(colorStateList0 != null) {
                    icon0.setTintList(colorStateList0);
                }
                PorterDuff.Mode porterDuff$Mode0 = iconCompat0.b;
                if(porterDuff$Mode0 != IconCompat.c) {
                    icon0.setTintMode(porterDuff$Mode0);
                }
                return icon0;
            }
            default: {
                throw new IllegalArgumentException("Unknown type");
            }
        }
    }
}

