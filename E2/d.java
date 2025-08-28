package E2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore.Video.Thumbnails;

public final class d implements f {
    public final ContentResolver a;
    public static final String[] b;

    static {
        d.b = new String[]{"_data"};
    }

    public d(ContentResolver contentResolver0) {
        super();
        this.a = contentResolver0;
    }

    @Override  // E2.f
    public Cursor query(Uri uri0) {
        String[] arr_s = {uri0.getLastPathSegment()};
        return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, d.b, "kind = 1 AND video_id = ?", arr_s, null);
    }
}

