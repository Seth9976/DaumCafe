package com.bumptech.glide.load.resource.bitmap;

public final class t extends w {
    @Override  // com.bumptech.glide.load.resource.bitmap.w
    public DownsampleStrategy.SampleSizeRounding getSampleSizeRounding(int v, int v1, int v2, int v3) {
        return DownsampleStrategy.SampleSizeRounding.QUALITY;
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.w
    public float getScaleFactor(int v, int v1, int v2, int v3) {
        return Math.max(((float)v2) / ((float)v), ((float)v3) / ((float)v1));
    }
}

