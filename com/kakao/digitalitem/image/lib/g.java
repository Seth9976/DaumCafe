package com.kakao.digitalitem.image.lib;

import android.os.Handler;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import androidx.collection.K;
import java.io.File;
import java.lang.ref.WeakReference;

public final class g {
    public K a;
    public int b;
    public final Handler c;
    public final B d;
    public static final boolean e;

    static {
        try {
            System.loadLibrary("digitalitem_image_decoder");
            g.e = true;
        }
        catch(Throwable throwable0) {
            g.e = false;
            throwable0.printStackTrace();
        }
    }

    public g(Handler handler0) {
        super();
        this.b = 0xF0;
        this.c = handler0;
        this.d = new B();
        this.resetCache();
    }

    public static void a(b b0, a a0, boolean z) {
        if(b0 != null && a0 != null) {
            if(z && b0 instanceof ImageView) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = ((ImageView)b0).getLayoutParams();
                if(viewGroup$LayoutParams0 != null) {
                    viewGroup$LayoutParams0.height = -2;
                    viewGroup$LayoutParams0.width = -2;
                }
            }
            b0.setAnimatedImage(a0);
        }
    }

    public void cancelDecoding(int v) {
        this.d.cancel(v);
    }

    public static boolean isLoadedLibrary() {
        return g.e;
    }

    public void loadImage(File file0, b b0, boolean z, AnimatedItemImage.Type animatedItemImage$Type0, boolean z1) {
        A a0 = new A(file0.getAbsolutePath(), b0.getAnimatedViewWidth(), b0.getAnimatedViewHeight());
        int v = b0.hashCode();
        a a1 = (a)this.a.get(a0);
        B b1 = this.d;
        if(a1 != null) {
            if(a1.isAllFrameDecodeSucceed()) {
                b1.cancel(v);
                g.a(b0, a1, z);
                return;
            }
            this.a.remove(a0);
        }
        WeakReference weakReference0 = new WeakReference(b0);
        int v1 = b0.getAnimatedViewWidth();
        int v2 = b0.getAnimatedViewHeight();
        c c0 = new c(this, weakReference0, a0, v, b0, z);
        b1.execute(v, new f(a0, this.a, file0, animatedItemImage$Type0, this.b, z1, v1, v2, c0));
    }

    public void resetCache() {
        K k0 = this.a;
        if(k0 != null) {
            k0.evictAll();
            this.a = null;
        }
        this.a = new K(0x100);
    }

    public void setBitmapDensity(int v) {
        this.b = v;
    }
}

