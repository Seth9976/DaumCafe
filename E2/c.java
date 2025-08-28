package E2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore.Images.Thumbnails;

public final class c implements f {
    public final ContentResolver a;
    public static final String[] b;

    static {
        c.b = new String[]{"_data"};
    }

    public c(ContentResolver contentResolver0) {
        super();
        this.a = contentResolver0;
    }

    @Override  // E2.f
    public Cursor query(Uri uri0) {
        String[] arr_s = {uri0.getLastPathSegment()};
        return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, c.b, "kind = 1 AND image_id = ?", arr_s, null);
    }
}

