package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

public abstract class b implements e {
    public final String b;
    public final AssetManager c;
    public Object d;

    public b(AssetManager assetManager0, String s) {
        super();
        this.c = assetManager0;
        this.b = s;
    }

    public abstract void a(Object arg1);

    public abstract Object b(AssetManager arg1, String arg2);

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        Object object0 = this.d;
        if(object0 == null) {
            return;
        }
        try {
            this.a(object0);
        }
        catch(IOException unused_ex) {
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public abstract Class getDataClass();

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, d d0) {
        try {
            Object object0 = this.b(this.c, this.b);
            this.d = object0;
            d0.onDataReady(object0);
        }
        catch(IOException iOException0) {
            if(Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", iOException0);
            }
            d0.onLoadFailed(iOException0);
        }
    }
}

