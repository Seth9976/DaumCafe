package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;

public final class u implements g {
    public final ParcelFileDescriptorRewinder.InternalRewinder a;

    public u(ParcelFileDescriptor parcelFileDescriptor0) {
        super();
        this.a = new ParcelFileDescriptorRewinder.InternalRewinder(parcelFileDescriptor0);
    }

    @Override  // com.bumptech.glide.load.data.g
    public void cleanup() {
    }

    public static boolean isSupported() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    public ParcelFileDescriptor rewindAndGet() {
        return this.a.rewind();
    }

    @Override  // com.bumptech.glide.load.data.g
    public Object rewindAndGet() {
        return this.rewindAndGet();
    }
}

