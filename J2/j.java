package J2;

import D2.r;
import I2.W;
import I2.X;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.File;
import java.io.FileNotFoundException;

public final class j implements e {
    public final Context b;
    public final X c;
    public final X d;
    public final Uri e;
    public final int f;
    public final int g;
    public final r h;
    public final Class i;
    public volatile boolean j;
    public volatile e k;
    public static final String[] l;

    static {
        j.l = new String[]{"_data"};
    }

    public j(Context context0, X x0, X x1, Uri uri0, int v, int v1, r r0, Class class0) {
        super();
        this.b = context0.getApplicationContext();
        this.c = x0;
        this.d = x1;
        this.e = uri0;
        this.f = v;
        this.g = v1;
        this.h = r0;
        this.i = class0;
    }

    public final e a() {
        W w0;
        File file0;
        Cursor cursor0;
        Uri uri0;
        boolean z = Environment.isExternalStorageLegacy();
        e e0 = null;
        r r0 = this.h;
        int v = this.g;
        int v1 = this.f;
        Context context0 = this.b;
        if(z) {
            try {
                uri0 = this.e;
                cursor0 = context0.getContentResolver().query(uri0, j.l, null, null, null);
            }
            catch(Throwable throwable0) {
                goto label_24;
            }
            if(cursor0 != null) {
                try {
                    if(!cursor0.moveToFirst()) {
                        throw new FileNotFoundException("Failed to media store entry for: " + uri0);
                    }
                    String s = cursor0.getString(cursor0.getColumnIndexOrThrow("_data"));
                    if(TextUtils.isEmpty(s)) {
                        throw new FileNotFoundException("File path was empty in media store for: " + uri0);
                    }
                    file0 = new File(s);
                }
                catch(Throwable throwable0) {
                    goto label_23;
                }
                cursor0.close();
                w0 = this.c.buildLoadData(file0, v1, v, r0);
                return w0 == null ? null : w0.fetcher;
            }
            try {
                throw new FileNotFoundException("Failed to media store entry for: " + uri0);
            }
            catch(Throwable throwable0) {
            label_23:
                e0 = cursor0;
            }
        label_24:
            if(e0 != null) {
                ((Cursor)e0).close();
            }
            throw throwable0;
        }
        Uri uri1 = context0.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0 ? MediaStore.setRequireOriginal(this.e) : this.e;
        w0 = this.d.buildLoadData(uri1, v1, v, r0);
        return w0 == null ? null : w0.fetcher;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
        this.j = true;
        e e0 = this.k;
        if(e0 != null) {
            e0.cancel();
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        e e0 = this.k;
        if(e0 != null) {
            e0.cleanup();
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public Class getDataClass() {
        return this.i;
    }

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, d d0) {
        try {
            e e0 = this.a();
            if(e0 == null) {
                d0.onLoadFailed(new IllegalArgumentException("Failed to build fetcher for: " + this.e));
                return;
            }
            this.k = e0;
            if(this.j) {
                this.cancel();
                return;
            }
            e0.loadData(priority0, d0);
            return;
        }
        catch(FileNotFoundException fileNotFoundException0) {
        }
        d0.onLoadFailed(fileNotFoundException0);
    }
}

