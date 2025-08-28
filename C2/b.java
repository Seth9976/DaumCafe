package C2;

import I2.I;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map.Entry;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.internal.connection.j;
import okhttp3.q;
import okhttp3.r;
import okhttp3.s;
import okhttp3.t0;
import okhttp3.v0;
import okhttp3.w0;

public final class b implements e, s {
    public final q b;
    public final I c;
    public InputStream d;
    public H0 e;
    public d f;
    public volatile r g;

    public b(q q0, I i0) {
        super();
        this.b = q0;
        this.c = i0;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
        r r0 = this.g;
        if(r0 != null) {
            ((j)r0).cancel();
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        try {
            InputStream inputStream0 = this.d;
            if(inputStream0 != null) {
                inputStream0.close();
            }
        }
        catch(IOException unused_ex) {
        }
        H0 h00 = this.e;
        if(h00 != null) {
            h00.close();
        }
        this.f = null;
    }

    @Override  // com.bumptech.glide.load.data.e
    public Class getDataClass() {
        return InputStream.class;
    }

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, d d0) {
        v0 v00 = new v0().url(this.c.toStringUrl());
        for(Object object0: this.c.getHeaders().entrySet()) {
            v00.addHeader(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
        }
        w0 w00 = v00.build();
        this.f = d0;
        this.g = ((t0)this.b).newCall(w00);
        ((j)this.g).enqueue(this);
    }

    @Override  // okhttp3.s
    public void onFailure(r r0, IOException iOException0) {
        if(Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException0);
        }
        this.f.onLoadFailed(iOException0);
    }

    @Override  // okhttp3.s
    public void onResponse(r r0, D0 d00) {
        this.e = d00.body();
        if(d00.isSuccessful()) {
            long v = ((H0)W2.r.checkNotNull(this.e)).contentLength();
            InputStream inputStream0 = W2.e.obtain(this.e.byteStream(), v);
            this.d = inputStream0;
            this.f.onDataReady(inputStream0);
            return;
        }
        this.f.onLoadFailed(new HttpException(d00.message(), d00.code()));
    }
}

