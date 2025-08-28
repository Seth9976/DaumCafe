package E2;

import D2.l;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class e implements com.bumptech.glide.load.data.e {
    public final Uri b;
    public final g c;
    public InputStream d;

    public e(Uri uri0, g g0) {
        super();
        this.b = uri0;
        this.c = g0;
    }

    public static e a(Context context0, Uri uri0, f f0) {
        b b0 = c.get(context0).getArrayPool();
        return new e(uri0, new g(c.get(context0).getRegistry().getImageHeaderParsers(), f0, b0, context0.getContentResolver()));
    }

    public final InputStream b() {
        int v;
        g g0 = this.c;
        Uri uri0 = this.b;
        InputStream inputStream0 = g0.open(uri0);
        if(inputStream0 == null) {
            v = -1;
            return v != -1 ? new k(inputStream0, v) : inputStream0;
        }
        else {
            g0.getClass();
            InputStream inputStream1 = null;
            try {
                try {
                    inputStream1 = g0.c.openInputStream(uri0);
                    v = l.getOrientation(g0.d, inputStream1, g0.b);
                    goto label_19;
                }
                catch(IOException | NullPointerException iOException0) {
                }
                if(Log.isLoggable("ThumbStreamOpener", 3)) {
                    Log.d("ThumbStreamOpener", "Failed to open uri: " + uri0, iOException0);
                }
            }
            catch(Throwable throwable0) {
                goto label_16;
            }
            if(inputStream1 == null) {
                v = -1;
                return v != -1 ? new k(inputStream0, v) : inputStream0;
            }
            else {
                try {
                    inputStream1.close();
                }
                catch(IOException unused_ex) {
                }
                v = -1;
                return v != -1 ? new k(inputStream0, v) : inputStream0;
            label_16:
                if(inputStream1 != null) {
                    try {
                        inputStream1.close();
                    }
                    catch(IOException unused_ex) {
                    }
                }
                throw throwable0;
            label_19:
                if(inputStream1 != null) {
                    try {
                        inputStream1.close();
                        return v != -1 ? new k(inputStream0, v) : inputStream0;
                    }
                    catch(IOException unused_ex) {
                    }
                }
            }
        }
        return v != -1 ? new k(inputStream0, v) : inputStream0;
    }

    public static e buildImageFetcher(Context context0, Uri uri0) {
        return e.a(context0, uri0, new E2.c(context0.getContentResolver()));
    }

    public static e buildVideoFetcher(Context context0, Uri uri0) {
        return e.a(context0, uri0, new d(context0.getContentResolver()));
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        InputStream inputStream0 = this.d;
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public Class getDataClass() {
        return InputStream.class;
    }

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, com.bumptech.glide.load.data.d d0) {
        try {
            InputStream inputStream0 = this.b();
            this.d = inputStream0;
            d0.onDataReady(inputStream0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            if(Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", fileNotFoundException0);
            }
            d0.onLoadFailed(fileNotFoundException0);
        }
    }
}

