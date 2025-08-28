package com.bumptech.glide.load.resource.bitmap;

public final class s extends w {
    @Override  // com.bumptech.glide.load.resource.bitmap.w
    public DownsampleStrategy.SampleSizeRounding getSampleSizeRounding(int v, int v1, int v2, int v3) {
        return this.getScaleFactor(v, v1, v2, v3) == 1.0f ? DownsampleStrategy.SampleSizeRounding.QUALITY : w.FIT_CENTER.getSampleSizeRounding(v, v1, v2, v3);
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.w
    public float getScaleFactor(int v, int v1, int v2, int v3) {
        return Math.min(1.0f, w.FIT_CENTER.getScaleFactor(v, v1, v2, v3));
    }
}

