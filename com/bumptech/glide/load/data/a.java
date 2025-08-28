package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;

public final class a extends s {
    public a(ContentResolver contentResolver0, Uri uri0) {
        super(contentResolver0, uri0);
    }

    @Override  // com.bumptech.glide.load.data.s
    public final void a(Object object0) {
        ((AssetFileDescriptor)object0).close();
    }

    @Override  // com.bumptech.glide.load.data.s
    public final Object b(Uri uri0, ContentResolver contentResolver0) {
        Object object0 = contentResolver0.openAssetFileDescriptor(uri0, "r");
        if(object0 == null) {
            throw new FileNotFoundException("FileDescriptor is null for: " + uri0);
        }
        return object0;
    }

    @Override  // com.bumptech.glide.load.data.s
    public Class getDataClass() {
        return AssetFileDescriptor.class;
    }
}

