package com.bumptech.glide.load.resource.bitmap;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import java.nio.ByteBuffer;

public final class d0 implements e0 {
    @Override  // com.bumptech.glide.load.resource.bitmap.e0
    public void initializeExtractor(MediaExtractor mediaExtractor0, Object object0) {
        this.initializeExtractor(mediaExtractor0, ((ByteBuffer)object0));
    }

    public void initializeExtractor(MediaExtractor mediaExtractor0, ByteBuffer byteBuffer0) {
        mediaExtractor0.setDataSource(new c0(byteBuffer0));
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.e0
    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever0, Object object0) {
        this.initializeRetriever(mediaMetadataRetriever0, ((ByteBuffer)object0));
    }

    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever0, ByteBuffer byteBuffer0) {
        mediaMetadataRetriever0.setDataSource(new c0(byteBuffer0));
    }
}

