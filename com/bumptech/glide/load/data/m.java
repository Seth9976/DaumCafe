package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;

public final class m extends s {
    public m(ContentResolver contentResolver0, Uri uri0) {
        super(contentResolver0, uri0);
    }

    @Override  // com.bumptech.glide.load.data.s
    public final void a(Object object0) {
        ((ParcelFileDescriptor)object0).close();
    }

    @Override  // com.bumptech.glide.load.data.s
    public final Object b(Uri uri0, ContentResolver contentResolver0) {
        AssetFileDescriptor assetFileDescriptor0 = contentResolver0.openAssetFileDescriptor(uri0, "r");
        if(assetFileDescriptor0 == null) {
            throw new FileNotFoundException("FileDescriptor is null for: " + uri0);
        }
        return assetFileDescriptor0.getParcelFileDescriptor();
    }

    @Override  // com.bumptech.glide.load.data.s
    public Class getDataClass() {
        return ParcelFileDescriptor.class;
    }
}

