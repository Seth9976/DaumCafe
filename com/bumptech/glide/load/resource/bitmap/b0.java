package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;

public final class b0 implements e0 {
    public void initializeExtractor(MediaExtractor mediaExtractor0, AssetFileDescriptor assetFileDescriptor0) {
        mediaExtractor0.setDataSource(assetFileDescriptor0.getFileDescriptor(), assetFileDescriptor0.getStartOffset(), assetFileDescriptor0.getLength());
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.e0
    public void initializeExtractor(MediaExtractor mediaExtractor0, Object object0) {
        this.initializeExtractor(mediaExtractor0, ((AssetFileDescriptor)object0));
    }

    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever0, AssetFileDescriptor assetFileDescriptor0) {
        mediaMetadataRetriever0.setDataSource(assetFileDescriptor0.getFileDescriptor(), assetFileDescriptor0.getStartOffset(), assetFileDescriptor0.getLength());
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.e0
    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever0, Object object0) {
        this.initializeRetriever(mediaMetadataRetriever0, ((AssetFileDescriptor)object0));
    }
}

