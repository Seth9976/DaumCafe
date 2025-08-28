package com.kakao.digitalitem.image.lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.style.DynamicDrawableSpan;
import com.kakao.emoticon.ui.widget.p;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class l extends DynamicDrawableSpan implements b {
    public static final ExecutorService A;
    public static final Handler B;
    public static final HashMap C;
    public Context b;
    public volatile a c;
    public boolean d;
    public h e;
    public s f;
    public Bitmap g;
    public String h;
    public D i;
    public boolean j;
    public int k;
    public boolean l;
    public boolean m;
    public C n;
    public Paint o;
    public Canvas p;
    public Drawable q;
    public int r;
    public int s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public Paint y;
    public boolean z;

    static {
        l.A = Executors.newFixedThreadPool(3);
        l.B = new Handler(Looper.getMainLooper());
        l.C = new HashMap();
    }

    public l() {
        super();
        this.k = 4;
        this.l = true;
        this.m = true;
    }

    public final void a() {
        h h0 = this.e;
        if(h0 != null) {
            l.B.removeCallbacks(h0);
            this.e = null;
        }
        Future future0 = (Future)l.C.remove(this.hashCode());
        if(future0 != null) {
            future0.cancel(true);
        }
        this.d = false;
    }

    public final Bitmap b(y y0) {
        if(this.c == null) {
            return null;
        }
        if(this.g != null && (this.g.getWidth() != this.c.getWidth() || this.g.getHeight() != this.c.getHeight())) {
            this.c();
        }
        if(this.c.getWidth() != 0 && this.c.getHeight() != 0) {
            if(this.g == null || this.g.isRecycled()) {
                Bitmap bitmap0 = v.getInstance().getBitmap(this.c.getWidth(), this.c.getHeight());
                this.g = bitmap0;
                if(bitmap0 == null) {
                    return null;
                }
                bitmap0.setDensity(this.c.getDensity());
            }
            if(y0 != null) {
                Canvas canvas0 = this.p;
                if(canvas0 == null) {
                    this.p = new Canvas(this.g);
                }
                else {
                    canvas0.setBitmap(this.g);
                }
                if(this.o == null) {
                    this.o = new Paint();
                }
                int[] arr_v = y0.getFrame();
                if(arr_v != null) {
                    if(this.c.getType() == AnimatedItemImage.Type.WEBP) {
                        if(this.y == null) {
                            Paint paint0 = new Paint();
                            this.y = paint0;
                            paint0.setColor(this.c.getBackgroundColor());
                            this.y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                        }
                        if(y0.getFrameIndex() == 0) {
                            PorterDuff.Mode porterDuff$Mode0 = PorterDuff.Mode.SRC;
                            this.p.drawColor(this.c.getBackgroundColor(), porterDuff$Mode0);
                            this.o.setXfermode(new PorterDuffXfermode(porterDuff$Mode0));
                        }
                        else {
                            if(this.t) {
                                this.p.drawRect(((float)this.u), ((float)this.v), ((float)(this.u + this.w)), ((float)(this.v + this.x)), this.y);
                            }
                            if(y0.getBlend() == 1) {
                                this.p.drawRect(((float)y0.getX()), ((float)y0.getY()), ((float)(y0.getWidth() + y0.getX())), ((float)(y0.getHeight() + y0.getY())), this.y);
                                this.o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                            }
                            else {
                                this.o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                            }
                        }
                        if(y0.getDispose() == 1) {
                            this.u = y0.getX();
                            this.v = y0.getY();
                            this.w = y0.getWidth();
                            this.x = y0.getHeight();
                            this.t = true;
                        }
                        else {
                            this.t = false;
                        }
                    }
                    else {
                        this.p.drawColor(0, PorterDuff.Mode.CLEAR);
                        this.o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    }
                    try {
                        this.p.drawBitmap(arr_v, 0, y0.getWidth(), y0.getX(), y0.getY(), y0.getWidth(), y0.getHeight(), this.c.hasAlpha(), this.o);
                    }
                    catch(Exception unused_ex) {
                    }
                    s s0 = this.f;
                    if(s0 != null) {
                        s0.onIndexChange(this, y0.getFrameIndex());
                    }
                }
            }
            return this.g;
        }
        return null;
    }

    public final void c() {
        if(this.g != null) {
            v.getInstance().returnBitmap(this.g);
            this.g = null;
            this.p = null;
            this.o = null;
            this.y = null;
            this.t = false;
            this.x = 0;
            this.w = 0;
            this.u = 0;
            this.v = 0;
        }
    }

    public void clearView() {
        this.f();
        this.a();
        if(this.c != null) {
            this.c.clearFrames();
        }
        this.c();
    }

    public final void d(int v) {
        k k0 = new k(this, v, System.currentTimeMillis());
        Future future0 = l.A.submit(k0);
        Future future1 = (Future)l.C.put(this.hashCode(), future0);
        if(future1 != null) {
            future1.cancel(true);
        }
    }

    @Override  // android.text.style.DynamicDrawableSpan
    public void draw(Canvas canvas0, CharSequence charSequence0, int v, int v1, float f, int v2, int v3, int v4, Paint paint0) {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 == null) {
            return;
        }
        canvas0.save();
        int v5 = v4 - drawable0.getBounds().bottom;
        if(this.mVerticalAlignment == 1) {
            v5 -= paint0.getFontMetricsInt().descent;
        }
        canvas0.translate(f, ((float)v5));
        drawable0.draw(canvas0);
        canvas0.restore();
    }

    public final void e(int v, int v1, int v2, int v3) {
        int v4 = 0;
        if(this.c == null) {
            return;
        }
        if(v >= v1) {
            ++v2;
            v = 0;
        }
        if(v2 >= v3) {
            this.d = false;
            if(this.l) {
                v4 = v1 - 1;
            }
            this.d(v4);
            return;
        }
        this.e = new h(this, v, v + 1, v1, v2, v3);
        if(v == 0 && v2 == 0 && this.c != null) {
            try {
                Bitmap bitmap0 = this.b(this.c.getFrame(0));
                if(bitmap0 != null) {
                    this.setImageBitmap(bitmap0);
                }
            }
            catch(FrameDecodeException imageDecode$FrameDecodeException0) {
                imageDecode$FrameDecodeException0.printStackTrace();
            }
        }
        this.d(v);
    }

    public final void f() {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 instanceof AnimationDrawable) {
            ((AnimationDrawable)drawable0).stop();
            this.setImageDrawable(null);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public a getAnimatedImage() {
        return this.c;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public int getAnimatedViewHeight() {
        return this.s;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public int getAnimatedViewWidth() {
        return this.r;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public Object getAsyncTaskTagObject() {
        return null;
    }

    @Override  // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        if(this.q == null) {
            return null;
        }
        float f = this.getAnimatedViewHeight() <= 0 ? 1.0f : ((float)this.getAnimatedViewHeight()) / ((float)this.q.getIntrinsicHeight());
        int v = (int)(((float)this.q.getIntrinsicWidth()) * f);
        int v1 = (int)(((float)this.q.getIntrinsicHeight()) * f);
        this.q.setBounds(0, 0, v, v1);
        return this.q;
    }

    @Override  // android.text.style.DynamicDrawableSpan
    public int getSize(Paint paint0, CharSequence charSequence0, int v, int v1, Paint.FontMetricsInt paint$FontMetricsInt0) {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 == null) {
            return 0;
        }
        Rect rect0 = drawable0.getBounds();
        if(paint$FontMetricsInt0 != null) {
            paint$FontMetricsInt0.ascent = -rect0.bottom;
            paint$FontMetricsInt0.descent = 0;
            paint$FontMetricsInt0.top = -rect0.bottom;
            paint$FontMetricsInt0.bottom = 0;
        }
        return rect0.right;
    }

    public boolean isAnimating() {
        return this.d;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public boolean isSetImageNeedToRunOnMainThread() {
        return b.super.isSetImageNeedToRunOnMainThread();
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void playSoundIfSoundEmoticon() {
        if(this.i != null && this.i.canPlay()) {
            this.i.play(this.h);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setAnimatedImage(a a0) {
        this.f();
        this.a();
        if(this.c != a0) {
            if(this.c != null) {
                this.c.clearFrames();
            }
            this.c = a0;
        }
        if(a0 == null) {
            this.setImageBitmap(null);
            return;
        }
        this.z = false;
        if(a0.hasAnimation()) {
            if(this.m) {
                this.startAnimation();
                return;
            }
            if(this.c != null) {
                this.c.clearFrames();
            }
            this.d(0);
            return;
        }
        this.d(0);
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setAsyncTaskTagObject(Object object0) {
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setBackgroundResource(int v) {
        try {
            this.q = u0.h.getDrawable(this.b, v);
        }
        catch(Exception unused_ex) {
            this.q = new ColorDrawable(-1);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setImageBitmap(Bitmap bitmap0) {
        if(bitmap0 != null) {
            this.q = new BitmapDrawable(this.b.getResources(), bitmap0);
        }
        if(!this.z) {
            C c0 = this.n;
            if(c0 != null) {
                this.z = true;
                ((p)c0).onPrepared();
            }
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setImageDrawable(Drawable drawable0) {
        this.f();
        this.q = drawable0;
        Drawable drawable1 = this.getDrawable();
        if(drawable1 instanceof AnimationDrawable) {
            ((AnimationDrawable)drawable1).start();
        }
    }

    public void setLastIndex(boolean z) {
        this.l = z;
    }

    public void setMinLoopCount(int v) {
        this.k = v;
    }

    public void setNoAnimation(boolean z) {
        this.j = z;
    }

    public void setOnAnimationListener(q q0) {
    }

    public void setOnBitmapDownloadedListener(r r0) {
    }

    public void setOnIndexChangeListener(s s0) {
        this.f = s0;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setOnPreparedListener(C c0) {
        this.n = c0;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setPlayMethod(D d0) {
        this.i = d0;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void setSoundPath(String s) {
        this.h = s;
    }

    public void setStartAnimationWhenImageLoaded(boolean z) {
        this.m = z;
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void startAnimation() {
        if(this.c != null && !this.d && this.c.hasAnimation()) {
            this.d = true;
            int v = Math.max(this.k, this.c.getLoopCount());
            int v1 = this.c.getFrameCount();
            if(this.j) {
                v = 0;
            }
            this.e(0, v1, 0, v);
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.b
    public void stopAnimation() {
        this.a();
        this.d(0);
    }

    public void stopSoundEmoticon() {
        D d0 = this.i;
        if(d0 != null) {
            d0.stop();
        }
    }
}

