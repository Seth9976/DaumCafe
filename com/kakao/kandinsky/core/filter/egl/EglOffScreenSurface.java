package com.kakao.kandinsky.core.filter.egl;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0006\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\t¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/core/filter/egl/EglOffScreenSurface;", "Lcom/kakao/kandinsky/core/filter/egl/EglSurfaceBase;", "eglCore", "Lcom/kakao/kandinsky/core/filter/egl/EglCore;", "width", "", "height", "(Lcom/kakao/kandinsky/core/filter/egl/EglCore;II)V", "getHeight", "()I", "getWidth", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EglOffScreenSurface extends EglSurfaceBase {
    private final int height;
    private final int width;

    public EglOffScreenSurface(EglCore eglCore0, int v, int v1) {
        A.checkNotNullParameter(eglCore0, "eglCore");
        super(eglCore0);
        this.width = v;
        this.height = v1;
        this.setEglSurface(eglCore0.createOffscreenSurface(this.getWidth(), this.getHeight()));
    }

    @Override  // com.kakao.kandinsky.core.filter.egl.EglSurfaceBase
    public int getHeight() {
        return this.height;
    }

    @Override  // com.kakao.kandinsky.core.filter.egl.EglSurfaceBase
    public int getWidth() {
        return this.width;
    }
}

