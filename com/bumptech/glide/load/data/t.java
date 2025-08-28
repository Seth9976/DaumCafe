package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;

public final class t implements f {
    public t() {
        super();
    }

    public g build(ParcelFileDescriptor parcelFileDescriptor0) {
        return new u(parcelFileDescriptor0);
    }

    @Override  // com.bumptech.glide.load.data.f
    public g build(Object object0) {
        return this.build(((ParcelFileDescriptor)object0));
    }

    @Override  // com.bumptech.glide.load.data.f
    public Class getDataClass() {
        return ParcelFileDescriptor.class;
    }
}

