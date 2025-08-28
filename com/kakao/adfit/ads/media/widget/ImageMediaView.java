package com.kakao.adfit.ads.media.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.kakao.adfit.n.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001D\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u0006¢\u0006\u0004\b\r\u0010\u000EJ\u001F\u0010\u0011\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u000ER\u0014\u0010\u0014\u001A\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R$\u0010\u001B\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00158F@FX\u0086\u000E¢\u0006\f\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001A¨\u0006\u001C"}, d2 = {"Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "Lkotlin/L;", "a", "(II)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Lcom/kakao/adfit/n/g0;", "Lcom/kakao/adfit/n/g0;", "measureSpecCalculator", "", "value", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "aspectRatio", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class ImageMediaView extends ImageView {
    private final g0 a;

    public ImageMediaView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ImageMediaView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ImageMediaView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.a = new g0(this, 0.0f, 0, 0, 14, null);
    }

    public ImageMediaView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void a(int v, int v1) {
        this.a.b(v, v1);
    }

    public final float getAspectRatio() {
        return this.a.a();
    }

    @Override  // android.widget.ImageView
    public void onMeasure(int v, int v1) {
        this.a.a(v, v1);
        super.onMeasure(this.a.e(), this.a.b());
    }

    public final void setAspectRatio(float f) {
        this.a.a(f);
    }
}

