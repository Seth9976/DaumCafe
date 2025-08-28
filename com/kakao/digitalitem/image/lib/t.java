package com.kakao.digitalitem.image.lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class t extends ImageView implements b {
    public volatile a b;
    public boolean c;
    public m d;
    public s e;
    public Bitmap f;
    public String g;
    public D h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public Paint m;
    public Paint n;
    public Canvas o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public int v;
    public Object w;
    public static final ExecutorService x;
    public static final Handler y;
    public static final HashMap z;

    static {
        t.x = Executors.newFixedThreadPool(3);
        t.y = new Handler(Looper.getMainLooper());
        t.z = new HashMap();
    }

    public t(Context context0) {
        super(context0);
        this.j = 4;
        this.k = true;
        this.l = true;
    }

    public t(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.j = 4;
        this.k = true;
        this.l = true;
    }

    public t(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.j = 4;
        this.k = true;
        this.l = true;
    }

    public final void a() {
        m m0 = this.d;
        if(m0 != null) {
            t.y.removeCallbacks(m0);
            this.d = null;
        }
        Future future0 = (Future)t.z.remove(this.hashCode());
        if(future0 != null) {
            future0.cancel(true);
        }
        this.c = false;
    }

    public final Bitmap b(y y0) {
        if(this.b == null) {
            return null;
        }
        if(this.f != null && (this.f.getWidth() != this.b.getWidth() || this.f.getHeight() != this.b.getHeight())) {
            this.c();
        }
        if(this.b.getWidth() != 0 && this.b.getHeight() != 0) {
            if(this.f == null || this.f.isRecycled()) {
                Bitmap bitmap0 = v.getInstance().getBitmap(this.b.getWidth(), this.b.getHeight());
                this.f = bitmap0;
                if(bitmap0 == null) {
                    return null;
                }
                bitmap0.setDensity(this.b.getDensity());
            }
            if(y0 != null) {
                Canvas canvas0 = this.o;
                if(canvas0 == null) {
                    this.o = new Canvas(this.f);
                }
                else {
                    canvas0.setBitmap(this.f);
                }
                if(this.m == null) {
                    this.m = new Paint();
                }
                int[] arr_v = y0.getFrame();
                if(arr_v != null) {
                    if(this.b.getType() == AnimatedItemImage.Type.WEBP) {
                        if(this.n == null) {
                            Paint paint0 = new Paint();
                            this.n = paint0;
                            paint0.setColor(this.b.getBackgroundColor());
                            this.n.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                        }
                        if(y0.getFrameIndex() == 0) {
                            PorterDuff.Mode porterDuff$Mode0 = PorterDuff.Mode.SRC;
                            this.o.drawColor(this.b.getBackgroundColor(), porterDuff$Mode0);
                            this.m.setXfermode(new PorterDuffXfermode(porterDuff$Mode0));
                        }
                        else {
                            if(this.r) {
                                this.o.drawRect(((float)this.s), ((float)this.t), ((float)(this.s + this.u)), ((float)(this.t + this.v)), this.n);
                            }
                            if(y0.getBlend() == 1) {
                                this.o.drawRect(((float)y0.getX()), ((float)y0.getY()), ((float)(y0.getWidth() + y0.getX())), ((float)(y0.getHeight() + y0.getY())), this.n);
                                this.m.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                            }
                            else {
                                this.m.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                            }
                        }
                        if(y0.getDispose() == 1) {
                            this.s = y0.getX();
                            this.t = y0.getY();
                            this.u = y0.getWidth();
                            this.v = y0.getHeight();
                            this.r = true;
                        }
                        else {
                            this.r = false;
                        }
                    }
                    else {
                        this.o.drawColor(0, PorterDuff.Mode.CLEAR);
                        this.m.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    }
                    try {
                        this.o.drawBitmap(arr_v, 0, y0.getWidth(), y0.getX(), y0.getY(), y0.getWidth(), y0.getHeight(), this.b.hasAlpha(), this.m);
                    }
                    catch(Exception unused_ex) {
                    }
                    s s0 = this.e;
                    if(s0 != null) {
                        s0.onIndexChange(this, y0.getFrameIndex());
                    }
                }
            }
            return this.f;
        }
        return null;
    }

    public final void c() {
        if(this.f != null) {
            v.getInstance().returnBitmap(this.f);
            this.f = null;
            this.o = null;
            this.m = null;
            this.n = null;
            this.r = false;
            this.v = 0;
            this.u = 0;
            this.s = 0;
            this.t = 0;
        }
    }

    public void clearView() {
        this.e();
        this.a();
        if(this.b != null) {
            this.b.clearFrames();
        }
        this.c();
    }

    public final void d(int v, int v1, int v2, int v3) {
        int v4 = 0;
        if(this.b == null) {
            return;
        }
        if(v >= v1) {
            ++v2;
            v = 0;
        }
        if(v2 >= v3) {
            this.c = false;
            if(this.k) {
                v4 = v1 - 1;
            }
            this.setImageBitmapForAsynchronous(v4);
            return;
        }
        this.d = new m(this, v, v + 1, v1, v2, v3);
        if(v == 0 && v2 == 0 && this.b != null) {
            try {
                Bitmap bitmap0 = this.b(this.b.getFrame(0));
                if(bitmap0 != null) {
                    this.setImageBitmap(bitmap0);
                }
            }
            catch(FrameDecodeException imageDecode$FrameDecodeException0) {
                imageDecode$FrameDecodeException0.printStackTrace();
            }
        }
        this.setImageBitmapForAsynchronous(v);
    }

    public final void e() {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 instanceof AnimationDrawable) {
            this.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ((AnimationDrawable)drawable0).stop();
            super.setImageDrawable(null);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public a getAnimatedImage() {
        return this.b;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public int getAnimatedViewHeight() {
        return this.q;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public int getAnimatedViewWidth() {
        return this.p;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public Object getAsyncTaskTagObject() {
        return this.w;
    }

    public boolean isAnimating() {
        return this.c;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public boolean isSetImageNeedToRunOnMainThread() {
        return b.super.isSetImageNeedToRunOnMainThread();
    }

    @Override  // android.widget.ImageView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.clearView();
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void playSoundIfSoundEmoticon() {
        if(this.h != null && this.h.canPlay()) {
            this.h.play(this.g);
        }
    }

    public void restoreImageIfNeed() {
        if(this.b != null && !this.c) {
            this.setAnimatedImage(this.b);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setAnimatedImage(a a0) {
        this.e();
        this.a();
        if(this.b != a0) {
            if(this.b != null) {
                this.b.clearFrames();
            }
            this.b = a0;
        }
        if(a0 == null) {
            this.setImageBitmap(null);
            return;
        }
        if(a0.hasAnimation()) {
            if(this.l) {
                this.startAnimation();
                return;
            }
            if(this.b != null) {
                this.b.clearFrames();
            }
            this.setImageBitmapForAsynchronous(0);
            return;
        }
        this.setImageBitmapForAsynchronous(0);
    }

    public void setAnimatedImageSize(int v, int v1) {
        this.p = v;
        this.q = v1;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setAsyncTaskTagObject(Object object0) {
        this.w = object0;
    }

    private void setImageBitmapForAsynchronous(int v) {
        p p0 = new p(this, v, System.currentTimeMillis());
        Future future0 = t.x.submit(p0);
        Future future1 = (Future)t.z.put(this.hashCode(), future0);
        if(future1 != null) {
            future1.cancel(true);
        }
    }

    @Override  // android.widget.ImageView, com.kakao.digitalitem.image.lib.b
    public void setImageDrawable(Drawable drawable0) {
        this.e();
        super.setImageDrawable(drawable0);
        Drawable drawable1 = this.getDrawable();
        if(drawable1 instanceof AnimationDrawable) {
            this.setScaleType(ImageView.ScaleType.CENTER);
            ((AnimationDrawable)drawable1).start();
        }
    }

    public void setLastIndex(boolean z) {
        this.k = z;
    }

    public void setMinLoopCount(int v) {
        this.j = v;
    }

    public void setNoAnimation(boolean z) {
        this.i = z;
    }

    public void setOnAnimationListener(q q0) {
    }

    public void setOnBitmapDownloadedListener(r r0) {
    }

    public void setOnIndexChangeListener(s s0) {
        this.e = s0;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setOnPreparedListener(C c0) {
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setPlayMethod(D d0) {
        this.h = d0;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setSoundPath(String s) {
        this.g = s;
    }

    public void setStartAnimationWhenImageLoaded(boolean z) {
        this.l = z;
    }

    @Override  // android.widget.ImageView
    public void setVisibility(int v) {
        super.setVisibility(v);
        if(v != 0) {
            this.e();
            this.a();
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void startAnimation() {
        if(this.b != null && !this.c && this.b.hasAnimation()) {
            this.c = true;
            int v = Math.max(this.j, this.b.getLoopCount());
            int v1 = this.b.getFrameCount();
            if(this.i) {
                v = 0;
            }
            this.d(0, v1, 0, v);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void stopAnimation() {
        this.a();
        this.setImageBitmapForAsynchronous(0);
    }

    public void stopSoundEmoticon() {
        D d0 = this.h;
        if(d0 != null) {
            d0.stop();
        }
    }
}

