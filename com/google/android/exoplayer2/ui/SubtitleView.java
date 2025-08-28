package com.google.android.exoplayer2.ui;

import W3.a;
import W3.b;
import W3.k;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import f4.r;
import j4.Y;
import java.util.ArrayList;
import java.util.List;

public final class SubtitleView extends View implements k {
    public static final float DEFAULT_BOTTOM_PADDING_FRACTION = 0.08f;
    public static final float DEFAULT_TEXT_SIZE_FRACTION = 0.0533f;
    public final ArrayList b;
    public List c;
    public int d;
    public float e;
    public boolean f;
    public boolean g;
    public a h;
    public float i;

    public SubtitleView(Context context0) {
        this(context0, null);
    }

    public SubtitleView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = new ArrayList();
        this.d = 0;
        this.e = 0.0533f;
        this.f = true;
        this.g = true;
        this.h = a.DEFAULT;
        this.i = 0.08f;
    }

    @Override  // android.view.View
    public void dispatchDraw(Canvas canvas0) {
        float f3;
        float f1;
        List list0 = this.c;
        if(list0 != null && !list0.isEmpty()) {
            int v = this.getHeight();
            int v1 = this.getPaddingLeft();
            int v2 = this.getPaddingTop();
            int v3 = this.getWidth() - this.getPaddingRight();
            int v4 = v - this.getPaddingBottom();
            if(v4 > v2 && v3 > v1) {
                int v5 = v4 - v2;
                float f = this.e;
                switch(this.d) {
                    case 0: {
                        f1 = f * ((float)v5);
                        break;
                    }
                    case 1: {
                        f1 = f * ((float)v);
                        break;
                    }
                    case 2: {
                        f1 = f;
                        break;
                    }
                    default: {
                        f1 = -3.402823E+38f;
                    }
                }
                if(f1 <= 0.0f) {
                    return;
                }
                int v6 = list0.size();
                for(int v7 = 0; v7 < v6; ++v7) {
                    b b0 = (b)list0.get(v7);
                    int v8 = b0.textSizeType;
                    if(v8 == 0x80000000) {
                        f3 = 0.0f;
                    }
                    else {
                        float f2 = b0.textSize;
                        if(f2 != -3.402823E+38f) {
                            switch(v8) {
                                case 0: {
                                    f2 *= (float)v5;
                                    break;
                                }
                                case 1: {
                                    f2 *= (float)v;
                                    break;
                                }
                                case 2: {
                                    break;
                                }
                                default: {
                                    f2 = -3.402823E+38f;
                                }
                            }
                            f3 = Math.max(f2, 0.0f);
                        }
                    }
                    ((r)this.b.get(v7)).draw(b0, this.f, this.g, this.h, f1, f3, this.i, canvas0, v1, v2, v3, v4);
                }
            }
        }
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager)this.getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private a getUserCaptionStyleV19() {
        return a.createFromCaptionStyle(((CaptioningManager)this.getContext().getSystemService("captioning")).getUserStyle());
    }

    @Override  // W3.k
    public void onCues(List list0) {
        this.setCues(list0);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if(this.g == z) {
            return;
        }
        this.g = z;
        this.invalidate();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if(this.f == z && this.g == z) {
            return;
        }
        this.f = z;
        this.g = z;
        this.invalidate();
    }

    public void setBottomPaddingFraction(float f) {
        if(this.i == f) {
            return;
        }
        this.i = f;
        this.invalidate();
    }

    public void setCues(List list0) {
        if(this.c == list0) {
            return;
        }
        this.c = list0;
        int v = list0 == null ? 0 : list0.size();
        while(true) {
            ArrayList arrayList0 = this.b;
            if(arrayList0.size() >= v) {
                break;
            }
            arrayList0.add(new r(this.getContext()));
        }
        this.invalidate();
    }

    public void setFixedTextSize(int v, float f) {
        Context context0 = this.getContext();
        float f1 = TypedValue.applyDimension(v, f, (context0 == null ? Resources.getSystem() : context0.getResources()).getDisplayMetrics());
        if(this.d != 2 || this.e != f1) {
            this.d = 2;
            this.e = f1;
            this.invalidate();
        }
    }

    public void setFractionalTextSize(float f) {
        this.setFractionalTextSize(f, false);
    }

    public void setFractionalTextSize(float f, boolean z) {
        if(this.d != z || this.e != f) {
            this.d = z;
            this.e = f;
            this.invalidate();
        }
    }

    public void setStyle(a a0) {
        if(this.h == a0) {
            return;
        }
        this.h = a0;
        this.invalidate();
    }

    public void setUserDefaultStyle() {
        this.setStyle((Y.SDK_INT < 19 || !((CaptioningManager)this.getContext().getSystemService("captioning")).isEnabled() || this.isInEditMode() ? a.DEFAULT : this.getUserCaptionStyleV19()));
    }

    public void setUserDefaultTextSize() {
        this.setFractionalTextSize((Y.SDK_INT < 19 || this.isInEditMode() ? 1.0f : this.getUserCaptionFontScaleV19()) * 0.0533f);
    }
}

