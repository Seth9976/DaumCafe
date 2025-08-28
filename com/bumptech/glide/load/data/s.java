package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

public abstract class s implements e {
    public final Uri b;
    public final ContentResolver c;
    public Object d;

    public s(ContentResolver contentResolver0, Uri uri0) {
        super();
        this.c = contentResolver0;
        this.b = uri0;
    }

    public abstract void a(Object arg1);

    public abstract Object b(Uri arg1, ContentResolver arg2);

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        Object object0 = this.d;
        if(object0 != null) {
            try {
                this.a(object0);
            }
            catch(IOException unused_ex) {
            }
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public abstract Class getDataClass();

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override  // com.bumptech.glide.load.data.e
    public final void loadData(Priority priority0, d d0) {
        try {
            Object object0 = this.b(this.b, this.c);
            this.d = object0;
            d0.onDataReady(object0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            if(Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", fileNotFoundException0);
            }
            d0.onLoadFailed(fileNotFoundException0);
        }
    }
}

