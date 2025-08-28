package com.kakao.digitalitem.image.lib;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class a {
    public int a;
    public ImageDecode b;

    public final A a() {
        return this.b.getViewWidth() == 0 || this.b.getViewHeight() == 0 ? new A(this.b.getFilePath(), this.b.getWidth(), this.b.getHeight()) : new A(this.b.getFilePath(), this.b.getViewWidth(), this.b.getViewHeight());
    }

    public void clearFrames() {
        ConcurrentMap concurrentMap0 = (ConcurrentMap)y.imageFrameLruCache.get(this.a());
        if(concurrentMap0 != null && !concurrentMap0.isEmpty()) {
            concurrentMap0.clear();
        }
    }

    public int getBackgroundColor() {
        return this.b.getBackgroundColor();
    }

    public int getDensity() {
        return this.a;
    }

    public y getFrame(int v) {
        ConcurrentMap concurrentMap0 = (ConcurrentMap)y.imageFrameLruCache.get(this.a());
        if(concurrentMap0 == null) {
            concurrentMap0 = new ConcurrentHashMap();
        }
        y y0 = (y)concurrentMap0.get(v);
        if(y0 == null) {
            try {
                y0 = this.b.getFrame(v);
                this.b.clearCurrentFrame();
            }
            catch(FrameDecodeException imageDecode$FrameDecodeException0) {
                this.clearFrames();
                throw imageDecode$FrameDecodeException0;
            }
            if(v != 0 && this.isNoCacheSize()) {
                return y0;
            }
            if(y0 != null) {
                concurrentMap0.putIfAbsent(v, y0);
                return y0;
            }
        }
        return y0;
    }

    public int getFrameCount() {
        return this.b.getFrameCount();
    }

    public int getHeight() {
        return this.b.getHeight();
    }

    public int getLoopCount() {
        return this.b.getLoopCount();
    }

    public AnimatedItemImage.Type getType() {
        return this.b.getType();
    }

    public int getWidth() {
        return this.b.getWidth();
    }

    public boolean hasAlpha() {
        return this.b.hasAlpha();
    }

    public boolean hasAnimation() {
        return this.b.hasAnimation();
    }

    public boolean isAllFrameDecodeSucceed() {
        return !this.b.isDecodeFailed();
    }

    public boolean isNoCacheSize() {
        return this.b.getWidth() > 360 || this.b.getHeight() > 360;
    }

    public void setDensity(int v) {
        this.a = v;
    }
}

