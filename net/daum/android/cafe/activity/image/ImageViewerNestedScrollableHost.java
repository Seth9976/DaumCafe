package net.daum.android.cafe.activity.image;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0011H\u0016R\u000E\u0010\n\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\fX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/image/ImageViewerNestedScrollableHost;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "touchSlop", "initialX", "", "initialY", "onInterceptTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class ImageViewerNestedScrollableHost extends FrameLayout {
    public static final int $stable = 8;
    public final int b;
    public float c;
    public float d;

    public ImageViewerNestedScrollableHost(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ImageViewerNestedScrollableHost(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ImageViewerNestedScrollableHost(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = ViewConfiguration.get(context0).getScaledTouchSlop();
    }

    public ImageViewerNestedScrollableHost(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        A.checkNotNullParameter(motionEvent0, "ev");
        switch(motionEvent0.getAction()) {
            case 0: {
                this.c = motionEvent0.getX();
                this.d = motionEvent0.getY();
                this.getParent().requestDisallowInterceptTouchEvent(true);
                return super.onInterceptTouchEvent(motionEvent0);
            }
            case 2: {
                float f = Math.abs(motionEvent0.getX() - this.c);
                float f1 = Math.abs(motionEvent0.getY() - this.d);
                if((f / 2.0f > ((float)this.b) || f1 > ((float)this.b)) && f1 < f / 2.0f) {
                    this.getParent().requestDisallowInterceptTouchEvent(false);
                    return super.onInterceptTouchEvent(motionEvent0);
                }
                return super.onInterceptTouchEvent(motionEvent0);
            }
            default: {
                return super.onInterceptTouchEvent(motionEvent0);
            }
        }
    }
}

