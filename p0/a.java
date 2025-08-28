package P0;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;

public final class a {
    public a() {
        super();
    }

    public static void setImageDrawable(ImageView imageView0, Drawable drawable0) {
        imageView0.setImageDrawable(drawable0);
    }

    public static void setImageUri(ImageView imageView0, Uri uri0) {
        imageView0.setImageURI(uri0);
    }

    public static void setImageUri(ImageView imageView0, String s) {
        if(s == null) {
            imageView0.setImageURI(null);
            return;
        }
        imageView0.setImageURI(Uri.parse(s));
    }
}

