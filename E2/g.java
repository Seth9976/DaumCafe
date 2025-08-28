package E2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import jeb.synthetic.TWR;

public final class g {
    public final f a;
    public final b b;
    public final ContentResolver c;
    public final List d;
    public static final a e;

    static {
        g.e = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public g(List list0, f f0, b b0, ContentResolver contentResolver0) {
        super();
        this.a = f0;
        this.b = b0;
        this.c = contentResolver0;
        this.d = list0;
    }

    public InputStream open(Uri uri0) {
        String s;
        Cursor cursor0 = null;
        try {
            cursor0 = this.a.query(uri0);
            goto label_6;
        }
        catch(SecurityException securityException0) {
            goto label_11;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
    label_6:
        if(cursor0 == null) {
        label_21:
            if(cursor0 != null) {
                cursor0.close();
            }
        label_23:
            s = null;
        }
        else {
            try {
                try {
                    if(cursor0.moveToFirst()) {
                        s = cursor0.getString(0);
                        goto label_19;
                    }
                    else {
                        goto label_21;
                    }
                    goto label_24;
                }
                catch(SecurityException securityException0) {
                }
            label_11:
                if(Log.isLoggable("ThumbStreamOpener", 3)) {
                    Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri0, securityException0);
                }
            }
            catch(Throwable throwable0) {
                goto label_17;
            }
            if(cursor0 != null) {
                cursor0.close();
                goto label_23;
            label_17:
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            label_19:
                cursor0.close();
                goto label_24;
            }
            goto label_23;
        }
    label_24:
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        File file0 = g.e.get(s);
        if(g.e.exists(file0) && 0L < g.e.length(file0)) {
            Uri uri1 = Uri.fromFile(file0);
            try {
                return this.c.openInputStream(uri1);
            }
            catch(NullPointerException nullPointerException0) {
                throw (FileNotFoundException)new FileNotFoundException("NPE opening uri: " + uri0 + " -> " + uri1).initCause(nullPointerException0);
            }
        }
        return null;
    }
}

