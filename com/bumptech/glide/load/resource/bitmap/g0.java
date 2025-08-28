package com.bumptech.glide.load.resource.bitmap;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;

public final class g0 implements e0 {
    public void initializeExtractor(MediaExtractor mediaExtractor0, ParcelFileDescriptor parcelFileDescriptor0) {
        mediaExtractor0.setDataSource(parcelFileDescriptor0.getFileDescriptor());
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.e0
    public void initializeExtractor(MediaExtractor mediaExtractor0, Object object0) {
        this.initializeExtractor(mediaExtractor0, ((ParcelFileDescriptor)object0));
    }

    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever0, ParcelFileDescriptor parcelFileDescriptor0) {
        mediaMetadataRetriever0.setDataSource(parcelFileDescriptor0.getFileDescriptor());
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.e0
    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever0, Object object0) {
        this.initializeRetriever(mediaMetadataRetriever0, ((ParcelFileDescriptor)object0));
    }
}

