package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

final class ParcelFileDescriptorRewinder.InternalRewinder {
    public final ParcelFileDescriptor a;

    public ParcelFileDescriptorRewinder.InternalRewinder(ParcelFileDescriptor parcelFileDescriptor0) {
        super();
        this.a = parcelFileDescriptor0;
    }

    public ParcelFileDescriptor rewind() {
        try {
            Os.lseek(this.a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
            return this.a;
        }
        catch(ErrnoException errnoException0) {
            throw new IOException(errnoException0);
        }
    }
}

