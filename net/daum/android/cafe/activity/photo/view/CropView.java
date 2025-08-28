package net.daum.android.cafe.activity.photo.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.model.photo.ImageEditInfo;
import net.daum.android.cafe.util.z0;

public class CropView extends View {
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public ImageEditInfo n;
    public Paint o;
    public Paint p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public Bitmap v;
    public RectF[] w;
    public boolean x;
    public final float y;

    public CropView(Context context0) {
        super(context0);
        this.y = 200.0f;
        this.a();
    }

    public CropView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.y = 200.0f;
        this.a();
    }

    public final void a() {
        this.x = false;
        Paint paint0 = new Paint();
        this.o = paint0;
        paint0.setColor(this.getResources().getColor(Q0.dim_80, null));
        Paint paint1 = new Paint();
        this.p = paint1;
        paint1.setColor(this.getResources().getColor(Q0.line_red, null));
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(((float)z0.convertDipToPx(this.getContext(), 1)));
        Bitmap bitmap0 = BitmapFactory.decodeResource(this.getResources(), S0.photo_ico_crop_handle);
        int v1 = z0.convertDipToPx(this.getContext(), 16);
        Bitmap bitmap1 = Bitmap.createScaledBitmap(bitmap0, v1, v1, true);
        this.v = bitmap1;
        if(bitmap1 != bitmap0) {
            bitmap0.recycle();
        }
        this.w = new RectF[4];
        for(int v = 0; v < 4; ++v) {
            RectF[] arr_rectF = this.w;
            arr_rectF[v] = new RectF();
        }
    }

    public final void b(float f, float f1, int v) {
        float f2 = ((float)this.v.getWidth()) + f + 60.0f;
        float f3 = ((float)this.v.getHeight()) + f1 + 60.0f;
        this.w[v].set(f, f1, f2, f3);
    }

    public final void c() {
        float f = this.i;
        int v = this.v.getWidth();
        float f1 = this.k - ((float)(this.v.getHeight() / 2)) - 30.0f;
        this.b(f - ((float)(v / 2)) - 30.0f, f1, 0);
        float f2 = this.j - ((float)(this.v.getWidth() / 2)) - 30.0f;
        this.b(f2, f1, 1);
        float f3 = this.l - ((float)(this.v.getWidth() / 2)) - 30.0f;
        this.b(f2, f3, 3);
        this.b(this.i - ((float)(this.v.getWidth() / 2)) - 30.0f, f3, 2);
    }

    public ImageEditInfo getImageEditInfo() {
        int v3;
        int v2;
        float f3;
        float f2;
        int v1;
        float f1;
        float f;
        ImageEditInfo imageEditInfo0 = this.n;
        if(imageEditInfo0 != null) {
            int v = this.d;
            if(v == 0 || v == 180) {
                f = ((float)this.b) / (this.g - this.e);
                f1 = ((float)this.c) / (this.h - this.f);
                v1 = (int)((this.j - this.i) * f);
                f2 = this.l;
                f3 = this.k;
            }
            else {
                f = ((float)this.b) / (this.h - this.f);
                f1 = ((float)this.c) / (this.g - this.e);
                v1 = (int)((this.l - this.k) * f);
                f2 = this.j;
                f3 = this.i;
            }
            if(v == 0) {
                v2 = (int)((this.i - this.e) * f);
                v3 = (int)((this.k - this.f) * f1);
            }
            else {
                switch(v) {
                    case 90: {
                        v2 = (int)((this.k - this.f) * f);
                        v3 = (int)((this.g - this.j) * f1);
                        break;
                    }
                    case 180: {
                        v2 = (int)((this.g - this.j) * f);
                        v3 = (int)((this.h - this.l) * f1);
                        break;
                    }
                    default: {
                        if(v == 270) {
                            v2 = (int)((this.h - this.l) * f1);
                            v3 = (int)((this.i - this.e) * f);
                        }
                        else {
                            v2 = 0;
                            v3 = 0;
                        }
                    }
                }
            }
            imageEditInfo0.setCropRange(v2, v3, v1, ((int)((f2 - f3) * f1)));
            return this.n;
        }
        return null;
    }

    public void hideCropView() {
        this.n = null;
        this.l = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.i = 0.0f;
        this.setVisibility(8);
        this.x = false;
    }

    public boolean isActive() {
        return this.x;
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        canvas0.drawRect(this.e, this.f, this.i, this.h, this.o);
        canvas0.drawRect(this.i, this.f, this.j, this.k, this.o);
        canvas0.drawRect(this.j, this.f, this.g, this.h, this.o);
        canvas0.drawRect(this.i, this.l, this.j, this.h, this.o);
        canvas0.drawRect(this.i, this.k, this.j, this.l, this.p);
        this.c();
        for(int v = 0; v < 4; ++v) {
            Bitmap bitmap0 = this.v;
            RectF rectF0 = this.w[v];
            canvas0.drawBitmap(bitmap0, rectF0.left + 30.0f, rectF0.top + 30.0f, null);
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        float f33;
        float f32;
        float f31;
        float f30;
        boolean z1;
        boolean z;
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        int v = 0;
        switch(motionEvent0.getAction()) {
            case 0: {
                if(this.w[0].contains(f, f1)) {
                    v = 2;
                }
                else if(this.w[1].contains(f, f1)) {
                    v = 4;
                }
                else if(this.w[2].contains(f, f1)) {
                    v = 8;
                }
                else if(this.w[3].contains(f, f1)) {
                    v = 16;
                }
                else if(this.i < f && f < this.j && this.k < f1 && f1 < this.l) {
                    v = 1;
                }
                this.u = v;
                if(v == 1) {
                    this.q = this.i - f;
                    this.r = this.j - f;
                    this.s = this.k - f1;
                    this.t = this.l - f1;
                }
                return true;
            }
            case 1: {
                this.invalidate();
                return true;
            }
            case 2: {
                int v1 = this.u;
                if(v1 == 1) {
                    float f2 = this.q;
                    float f3 = f + f2;
                    this.i = f3;
                    float f4 = this.r;
                    float f5 = f + f4;
                    this.j = f5;
                    float f6 = this.s;
                    float f7 = f1 + f6;
                    this.k = f7;
                    float f8 = this.t;
                    float f9 = f1 + f8;
                    this.l = f9;
                    float f10 = this.g;
                    if(f5 > f10) {
                        this.i = f10 - f4 + f2;
                        this.j = f10;
                    }
                    else {
                        float f11 = this.e;
                        if(f3 < f11) {
                            this.i = f11;
                            this.j = f11 - f2 + f4;
                        }
                    }
                    float f12 = this.h;
                    if(f9 > f12) {
                        this.k = f12 - f8 + f6;
                        this.l = f12;
                    }
                    else {
                        float f13 = this.f;
                        if(f7 < f13) {
                            this.k = f13;
                            this.l = f13 - f6 + f8;
                        }
                    }
                }
                else if(v1 > 1) {
                    switch(v1) {
                        case 2: {
                            z = true;
                            z1 = true;
                            break;
                        }
                        case 4: {
                            z1 = true;
                            z = false;
                            break;
                        }
                        case 8: {
                            z = true;
                            z1 = false;
                            break;
                        }
                        default: {
                            z = false;
                            z1 = false;
                        }
                    }
                    float f14 = this.m;
                    if(f14 != 0.0f) {
                        v = 1;
                    }
                    float f15 = this.y;
                    if(v == 0) {
                        if(z) {
                            f30 = this.e;
                            f31 = this.j - f15;
                        }
                        else {
                            f30 = this.i + f15;
                            f31 = this.g;
                        }
                        if(f < f30) {
                            f = f30;
                        }
                        else if(f > f31) {
                            f = f31;
                        }
                        if(z) {
                            this.i = f;
                        }
                        else {
                            this.j = f;
                        }
                        if(z1) {
                            f32 = this.f;
                            f33 = this.l - f15;
                        }
                        else {
                            f32 = this.k + f15;
                            f33 = this.h;
                        }
                        if(f1 < f32) {
                            f1 = f32;
                        }
                        else if(f1 > f33) {
                            f1 = f33;
                        }
                        if(z1) {
                            this.k = f1;
                        }
                        else {
                            this.l = f1;
                        }
                    }
                    else if(z1 && f1 >= this.f) {
                        float f16 = this.l;
                        if(f1 > f16 - f15) {
                            goto label_105;
                        }
                        else if(z) {
                            float f17 = this.j;
                            float f18 = f17 - (f16 - f1) / f14;
                            float f19 = this.e;
                            if(f19 > f18) {
                                this.k = f16 - (f17 - this.i) * f14;
                                this.i = f19;
                            }
                            else if(f18 <= f17 - f15) {
                                this.k = f1;
                                this.i = f18;
                            }
                        }
                        else {
                            float f20 = this.i;
                            float f21 = (f16 - f1) / f14 + f20;
                            float f22 = this.g;
                            if(f22 < f21) {
                                this.k = f16 - (this.j - f20) * f14;
                                this.j = f22;
                            }
                            else if(f21 >= f20 + f15) {
                                this.k = f1;
                                this.j = f21;
                            }
                        }
                    }
                    else {
                    label_105:
                        if(!z1 && f1 <= this.h) {
                            float f23 = this.k;
                            if(f1 >= f23 + f15) {
                                if(z) {
                                    float f24 = this.j;
                                    float f25 = f24 - (f1 - f23) / f14;
                                    float f26 = this.e;
                                    if(f26 > f25) {
                                        this.l = (f24 - this.i) * f14 + f23;
                                        this.i = f26;
                                    }
                                    else if(f25 <= f24 - f15) {
                                        this.l = f1;
                                        this.i = f25;
                                    }
                                }
                                else {
                                    float f27 = this.i;
                                    float f28 = (f1 - f23) / f14 + f27;
                                    float f29 = this.g;
                                    if(f29 < f28) {
                                        this.l = (this.j - f27) * f14 + f23;
                                        this.j = f29;
                                    }
                                    else if(f28 >= f27 + f15) {
                                        this.l = f1;
                                        this.j = f28;
                                    }
                                }
                            }
                        }
                    }
                }
                this.invalidate();
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public void showCropView(ImageEditInfo imageEditInfo0) {
        if(imageEditInfo0 == null) {
            return;
        }
        this.n = imageEditInfo0;
        this.b = imageEditInfo0.getBitmapWidth();
        this.c = imageEditInfo0.getBitmapHeight();
        this.d = imageEditInfo0.getDegrees();
        this.e = imageEditInfo0.getImgLeft();
        this.f = imageEditInfo0.getImgTop();
        this.g = imageEditInfo0.getImgRight();
        this.h = imageEditInfo0.getImgBottom();
        float f = imageEditInfo0.getRatio();
        this.m = f;
        if(f == 0.0f) {
            this.i = this.e;
            this.k = this.f;
            this.j = this.g;
            this.l = this.h;
        }
        else {
            float f1 = this.g;
            float f2 = this.e;
            float f3 = this.h;
            float f4 = this.f;
            float f5 = f3 - f4;
            float f6 = (f1 - f2) * f;
            if(Float.compare(f6, f5) >= 0) {
                float f7 = (f2 + f1) / 2.0f;
                float f8 = f5 / (f * 2.0f);
                this.i = f7 - f8;
                this.j = f8 + f7;
                this.k = f4;
                this.l = f3;
            }
            else {
                this.i = f2;
                this.j = f1;
                float f9 = (f4 + f3) / 2.0f;
                this.k = f9 - f6 / 2.0f;
                this.l = f6 / 2.0f + f9;
            }
        }
        this.c();
        this.setVisibility(0);
        this.x = true;
    }
}

