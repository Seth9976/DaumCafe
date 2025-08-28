package com.kakao.kandinsky.base;

import O.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001A\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000BR \u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/base/ImageDisplayBoundsImpl;", "Lcom/kakao/kandinsky/base/ImageDisplayBounds;", "<init>", "()V", "LO/l;", "rect", "Lkotlin/L;", "updateImageDisplayBounds", "(LO/l;)V", "Lkotlinx/coroutines/flow/P;", "_imageDisplayBounds", "Lkotlinx/coroutines/flow/P;", "Lkotlinx/coroutines/flow/e0;", "imageDisplayBounds", "Lkotlinx/coroutines/flow/e0;", "getImageDisplayBounds", "()Lkotlinx/coroutines/flow/e0;", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageDisplayBoundsImpl implements ImageDisplayBounds {
    public static final int $stable = 8;
    private final P _imageDisplayBounds;
    private final e0 imageDisplayBounds;

    public ImageDisplayBoundsImpl() {
        super();
        P p0 = f0.MutableStateFlow(l.Companion.getZero());
        this._imageDisplayBounds = p0;
        this.imageDisplayBounds = p0;
    }

    @Override  // com.kakao.kandinsky.base.ImageDisplayBounds
    public e0 getImageDisplayBounds() {
        return this.imageDisplayBounds;
    }

    @Override  // com.kakao.kandinsky.base.ImageDisplayBounds
    public void updateImageDisplayBounds(l l0) {
        A.checkNotNullParameter(l0, "rect");
        P p0 = this._imageDisplayBounds;
        do {
            Object object0 = ((StateFlowImpl)p0).getValue();
            l l1 = (l)object0;
        }
        while(!((StateFlowImpl)p0).compareAndSet(object0, l0));
    }
}

