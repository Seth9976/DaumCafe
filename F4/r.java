package f4;

import W3.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout.Alignment;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import j4.Y;
import j4.a;
import j4.v;

public final class r {
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public StaticLayout G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public Rect L;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final TextPaint f;
    public final Paint g;
    public final Paint h;
    public CharSequence i;
    public Layout.Alignment j;
    public Bitmap k;
    public float l;
    public int m;
    public int n;
    public float o;
    public int p;
    public float q;
    public float r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public float z;

    public r(Context context0) {
        super();
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, new int[]{0x1010217, 0x1010218}, 0, 0);
        this.e = (float)typedArray0.getDimensionPixelSize(0, 0);
        this.d = typedArray0.getFloat(1, 1.0f);
        typedArray0.recycle();
        float f = (float)Math.round(((float)context0.getResources().getDisplayMetrics().densityDpi) * 2.0f / 160.0f);
        this.a = f;
        this.b = f;
        this.c = f;
        TextPaint textPaint0 = new TextPaint();
        this.f = textPaint0;
        textPaint0.setAntiAlias(true);
        textPaint0.setSubpixelText(true);
        Paint paint0 = new Paint();
        this.g = paint0;
        paint0.setAntiAlias(true);
        paint0.setStyle(Paint.Style.FILL);
        Paint paint1 = new Paint();
        this.h = paint1;
        paint1.setAntiAlias(true);
        paint1.setFilterBitmap(true);
    }

    public final void a(Canvas canvas0, boolean z) {
        if(z) {
            StaticLayout staticLayout0 = this.G;
            StaticLayout staticLayout1 = this.H;
            if(staticLayout0 != null && staticLayout1 != null) {
                int v = canvas0.save();
                canvas0.translate(((float)this.I), ((float)this.J));
                if(Color.alpha(this.w) > 0) {
                    this.g.setColor(this.w);
                    canvas0.drawRect(((float)(-this.K)), 0.0f, ((float)(staticLayout0.getWidth() + this.K)), ((float)staticLayout0.getHeight()), this.g);
                }
                int v1 = this.y;
                TextPaint textPaint0 = this.f;
                boolean z1 = true;
                if(v1 == 1) {
                    textPaint0.setStrokeJoin(Paint.Join.ROUND);
                    textPaint0.setStrokeWidth(this.a);
                    textPaint0.setColor(this.x);
                    textPaint0.setStyle(Paint.Style.FILL_AND_STROKE);
                    staticLayout1.draw(canvas0);
                }
                else {
                    float f = this.b;
                    if(v1 == 2) {
                        textPaint0.setShadowLayer(f, this.c, this.c, this.x);
                    }
                    else if(v1 == 3 || v1 == 4) {
                        if(v1 != 3) {
                            z1 = false;
                        }
                        int v2 = -1;
                        int v3 = z1 ? -1 : this.x;
                        if(z1) {
                            v2 = this.x;
                        }
                        textPaint0.setColor(this.u);
                        textPaint0.setStyle(Paint.Style.FILL);
                        float f1 = -(f / 2.0f);
                        textPaint0.setShadowLayer(f, f1, f1, v3);
                        staticLayout1.draw(canvas0);
                        textPaint0.setShadowLayer(f, f / 2.0f, f / 2.0f, v2);
                    }
                }
                textPaint0.setColor(this.u);
                textPaint0.setStyle(Paint.Style.FILL);
                staticLayout0.draw(canvas0);
                textPaint0.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                canvas0.restoreToCount(v);
            }
        }
        else {
            a.checkNotNull(this.L);
            a.checkNotNull(this.k);
            canvas0.drawBitmap(this.k, null, this.L, this.h);
        }
    }

    public void draw(b b0, boolean z, boolean z1, W3.a a0, float f, float f1, float f2, Canvas canvas0, int v, int v1, int v2, int v3) {
        int v26;
        int v24;
        int v23;
        int v21;
        int v20;
        int v4;
        boolean z2 = b0.bitmap == null;
        if(z2) {
            if(TextUtils.isEmpty(b0.text)) {
                return;
            }
            v4 = !b0.windowColorSet || !z ? a0.windowColor : b0.windowColor;
        }
        else {
            v4 = 0xFF000000;
        }
        TextPaint textPaint0 = this.f;
        if((this.i == b0.text || this.i != null && this.i.equals(b0.text)) && Y.areEqual(this.j, b0.textAlignment) && this.k == b0.bitmap && this.l == b0.line && this.m == b0.lineType && Y.areEqual(this.n, b0.lineAnchor) && this.o == b0.position && Y.areEqual(this.p, b0.positionAnchor) && this.q == b0.size && this.r == b0.bitmapHeight && this.s == z && this.t == z1 && this.u == a0.foregroundColor && this.v == a0.backgroundColor && this.w == v4 && this.y == a0.edgeType && this.x == a0.edgeColor && Y.areEqual(textPaint0.getTypeface(), a0.typeface) && this.z == f && this.A == f1 && this.B == f2 && this.C == v && this.D == v1 && this.E == v2 && this.F == v3) {
            this.a(canvas0, z2);
            return;
        }
        this.i = b0.text;
        this.j = b0.textAlignment;
        this.k = b0.bitmap;
        this.l = b0.line;
        this.m = b0.lineType;
        this.n = b0.lineAnchor;
        this.o = b0.position;
        this.p = b0.positionAnchor;
        this.q = b0.size;
        this.r = b0.bitmapHeight;
        this.s = z;
        this.t = z1;
        this.u = a0.foregroundColor;
        this.v = a0.backgroundColor;
        this.w = v4;
        this.y = a0.edgeType;
        this.x = a0.edgeColor;
        textPaint0.setTypeface(a0.typeface);
        this.z = f;
        this.A = f1;
        this.B = f2;
        this.C = v;
        this.D = v1;
        this.E = v2;
        this.F = v3;
        if(z2) {
            a.checkNotNull(this.i);
            CharSequence charSequence0 = this.i;
            int v5 = this.E - this.C;
            int v6 = this.F - this.D;
            textPaint0.setTextSize(this.z);
            int v7 = (int)(this.z * 0.125f + 0.5f);
            int v8 = v5 - v7 * 2;
            float f3 = this.q;
            if(f3 != -3.402823E+38f) {
                v8 = (int)(((float)v8) * f3);
            }
            if(v8 <= 0) {
                v.w("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            }
            else {
                if(!this.s) {
                    charSequence0 = charSequence0.toString();
                }
                else if(!this.t) {
                    SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder(charSequence0);
                    int v9 = spannableStringBuilder0.length();
                    AbsoluteSizeSpan[] arr_absoluteSizeSpan = (AbsoluteSizeSpan[])spannableStringBuilder0.getSpans(0, v9, AbsoluteSizeSpan.class);
                    RelativeSizeSpan[] arr_relativeSizeSpan = (RelativeSizeSpan[])spannableStringBuilder0.getSpans(0, v9, RelativeSizeSpan.class);
                    for(int v10 = 0; v10 < arr_absoluteSizeSpan.length; ++v10) {
                        spannableStringBuilder0.removeSpan(arr_absoluteSizeSpan[v10]);
                    }
                    for(int v11 = 0; v11 < arr_relativeSizeSpan.length; ++v11) {
                        spannableStringBuilder0.removeSpan(arr_relativeSizeSpan[v11]);
                    }
                    charSequence0 = spannableStringBuilder0;
                }
                else if(this.A > 0.0f) {
                    SpannableStringBuilder spannableStringBuilder1 = new SpannableStringBuilder(charSequence0);
                    spannableStringBuilder1.setSpan(new AbsoluteSizeSpan(((int)this.A)), 0, spannableStringBuilder1.length(), 0xFF0000);
                    charSequence0 = spannableStringBuilder1;
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence0);
                if(this.y == 1) {
                    ForegroundColorSpan[] arr_foregroundColorSpan = (ForegroundColorSpan[])spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                    for(int v12 = 0; v12 < arr_foregroundColorSpan.length; ++v12) {
                        spannableStringBuilder2.removeSpan(arr_foregroundColorSpan[v12]);
                    }
                }
                if(Color.alpha(this.v) > 0) {
                    if(this.y == 0 || this.y == 2) {
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence0);
                        spannableStringBuilder3.setSpan(new BackgroundColorSpan(this.v), 0, spannableStringBuilder3.length(), 0xFF0000);
                        charSequence0 = spannableStringBuilder3;
                    }
                    else {
                        spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.v), 0, spannableStringBuilder2.length(), 0xFF0000);
                    }
                }
                Layout.Alignment layout$Alignment0 = this.j == null ? Layout.Alignment.ALIGN_CENTER : this.j;
                StaticLayout staticLayout0 = new StaticLayout(charSequence0, textPaint0, v8, layout$Alignment0, this.d, this.e, true);
                this.G = staticLayout0;
                int v13 = staticLayout0.getHeight();
                int v14 = this.G.getLineCount();
                int v15 = 0;
                for(int v16 = 0; v16 < v14; ++v16) {
                    v15 = Math.max(((int)Math.ceil(this.G.getLineWidth(v16))), v15);
                }
                if(this.q == -3.402823E+38f || v15 >= v8) {
                    v8 = v15;
                }
                int v17 = v8 + v7 * 2;
                float f4 = this.o;
                if(f4 == -3.402823E+38f) {
                    v20 = this.C + (v5 - v17) / 2;
                    v21 = v20 + v17;
                }
                else {
                    int v18 = this.C;
                    int v19 = Math.round(((float)v5) * f4) + v18;
                    switch(this.p) {
                        case 1: {
                            v19 = (v19 * 2 - v17) / 2;
                            break;
                        }
                        case 2: {
                            v19 -= v17;
                        }
                    }
                    v20 = Math.max(v19, v18);
                    v21 = Math.min(v17 + v20, this.E);
                }
                int v22 = v21 - v20;
                if(v22 <= 0) {
                    v.w("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                }
                else {
                    float f5 = this.l;
                    if(f5 == -3.402823E+38f) {
                        v26 = this.F - v13 - ((int)(((float)v6) * this.B));
                    }
                    else {
                        if(this.m == 0) {
                            v23 = Math.round(((float)v6) * f5);
                            v24 = this.D;
                        }
                        else {
                            int v25 = this.G.getLineBottom(0) - this.G.getLineTop(0);
                            float f6 = this.l;
                            if(f6 >= 0.0f) {
                                v23 = Math.round(f6 * ((float)v25));
                                v24 = this.D;
                            }
                            else {
                                v23 = Math.round((f6 + 1.0f) * ((float)v25));
                                v24 = this.F;
                            }
                        }
                        v26 = v23 + v24;
                        int v27 = this.n;
                        if(v27 == 2) {
                            v26 -= v13;
                        }
                        else if(v27 == 1) {
                            v26 = (v26 * 2 - v13) / 2;
                        }
                        int v28 = this.F;
                        if(v26 + v13 > v28) {
                            v26 = v28 - v13;
                        }
                        else {
                            int v29 = this.D;
                            if(v26 < v29) {
                                v26 = v29;
                            }
                        }
                    }
                    this.G = new StaticLayout(charSequence0, textPaint0, v22, layout$Alignment0, this.d, this.e, true);
                    this.H = new StaticLayout(spannableStringBuilder2, textPaint0, v22, layout$Alignment0, this.d, this.e, true);
                    this.I = v20;
                    this.J = v26;
                    this.K = v7;
                }
            }
        }
        else {
            a.checkNotNull(this.k);
            Bitmap bitmap0 = this.k;
            float f7 = (float)(this.E - this.C);
            float f8 = this.o * f7 + ((float)this.C);
            float f9 = (float)(this.F - this.D);
            float f10 = this.l * f9 + ((float)this.D);
            int v30 = Math.round(f7 * this.q);
            float f11 = this.r;
            int v31 = f11 == -3.402823E+38f ? Math.round(((float)bitmap0.getHeight()) / ((float)bitmap0.getWidth()) * ((float)v30)) : Math.round(f9 * f11);
            int v32 = this.p;
            if(v32 == 2) {
                f8 -= (float)v30;
            }
            else if(v32 == 1) {
                f8 -= (float)(v30 / 2);
            }
            int v33 = Math.round(f8);
            int v34 = this.n;
            if(v34 == 2) {
                f10 -= (float)v31;
            }
            else if(v34 == 1) {
                f10 -= (float)(v31 / 2);
            }
            int v35 = Math.round(f10);
            this.L = new Rect(v33, v35, v30 + v33, v31 + v35);
        }
        this.a(canvas0, z2);
    }
}

