package net.daum.android.cafe.activity.image.adapter.viewholder;

import Bb.h;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import da.b;
import ea.m;
import ea.n;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001D2\u00020\u0001:\u0001\u001DB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0010\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\nH\u0002J\u0010\u0010\u001A\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\fH\u0002J\b\u0010\u001C\u001A\u00020\u0018H\u0002R\u000E\u0010\t\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\fX\u0082\u000E¢\u0006\u0002\n\u0000R(\u0010\u0012\u001A\u0004\u0018\u00010\u00112\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011@FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/activity/image/adapter/viewholder/PinchPhotoView;", "Lcom/davemorrissey/labs/subscaleview/SubsamplingScaleImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "state", "", "scaleCache", "", "doubleTapZoomLock", "", "doubleTapEventScale", "value", "Lnet/daum/android/cafe/activity/image/adapter/PhotoViewPagerListener;", "photoViewPagerListener", "getPhotoViewPagerListener", "()Lnet/daum/android/cafe/activity/image/adapter/PhotoViewPagerListener;", "setPhotoViewPagerListener", "(Lnet/daum/android/cafe/activity/image/adapter/PhotoViewPagerListener;)V", "setDoubleTapZoomWithDpi", "", "dpi", "onDoubleTapEvent", "newScale", "handleEventByState", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PinchPhotoView extends SubsamplingScaleImageView {
    public static final int $stable;
    public static final n Companion;
    public int b;
    public float c;
    public boolean d;
    public float e;
    public b f;

    static {
        PinchPhotoView.Companion = new n(null);
        PinchPhotoView.$stable = 8;
    }

    public PinchPhotoView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.c = this.getScale();
        this.e = 1.0f;
        this.setMaxScale(10.0f);
        this.setDoubleTapZoomDuration(200);
        this.setDoubleTapZoomWithDpi(0xA0);
        this.setOnStateChangedListener(new m(this));
    }

    public PinchPhotoView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attr");
        super(context0, attributeSet0);
        this.c = this.getScale();
        this.e = 1.0f;
        this.setMaxScale(10.0f);
        this.setDoubleTapZoomDuration(200);
        this.setDoubleTapZoomWithDpi(0xA0);
        this.setOnStateChangedListener(new m(this));
    }

    public static final void access$handleEventByState(PinchPhotoView pinchPhotoView0) {
        switch(pinchPhotoView0.b) {
            case 1: {
                b b0 = pinchPhotoView0.f;
                if(b0 != null) {
                    b0.onDoubleTap(true);
                    return;
                }
                break;
            }
            case 4: {
                b b1 = pinchPhotoView0.f;
                if(b1 != null) {
                    b1.onDoubleTap(false);
                    return;
                }
                break;
            }
        }
    }

    public static final void access$onDoubleTapEvent(PinchPhotoView pinchPhotoView0, float f) {
        if(!pinchPhotoView0.d) {
            float f1 = pinchPhotoView0.c;
            if(Float.compare(f1, f) < 0) {
                pinchPhotoView0.b = 1;
            }
            else if(f1 > f) {
                pinchPhotoView0.b = 3;
            }
            pinchPhotoView0.d = true;
        }
        if(Float.compare(f, pinchPhotoView0.e) == 0) {
            pinchPhotoView0.b = 2;
            pinchPhotoView0.d = false;
            return;
        }
        if(f == pinchPhotoView0.getMinScale()) {
            pinchPhotoView0.b = 4;
            pinchPhotoView0.d = false;
        }
    }

    public static final void access$setScaleCache$p(PinchPhotoView pinchPhotoView0, float f) {
        pinchPhotoView0.c = f;
    }

    public final b getPhotoViewPagerListener() {
        return this.f;
    }

    private final void setDoubleTapZoomWithDpi(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        float f = (displayMetrics0.xdpi + displayMetrics0.ydpi) / 2.0f / ((float)v);
        this.setDoubleTapZoomScale(f);
        this.e = f;
    }

    public final void setPhotoViewPagerListener(b b0) {
        this.setOnClickListener(new h(b0, 20));
        this.f = b0;
    }
}

