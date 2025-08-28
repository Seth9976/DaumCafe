package t2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.G;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.V;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.TextRangeUnits;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import n2.e;
import o2.f;
import o2.v;
import o2.x;
import r2.a;
import r2.b;
import r2.d;
import r2.l;
import r2.m;
import s2.p;

public final class n extends c {
    public final StringBuilder D;
    public final RectF E;
    public final Matrix F;
    public final k G;
    public final k H;
    public final HashMap I;
    public final G J;
    public final ArrayList K;
    public final v L;
    public final C M;
    public final j N;
    public final TextRangeUnits O;
    public final f P;
    public x Q;
    public final f R;
    public x S;
    public final o2.j T;
    public x U;
    public final o2.j V;
    public x W;
    public final f X;
    public x Y;
    public x Z;
    public final f a0;
    public final f b0;
    public final f c0;

    public n(C c0, g g0) {
        super(c0, g0);
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        k k0 = new k(1);  // 初始化器: Landroid/graphics/Paint;-><init>(I)V
        k0.setStyle(Paint.Style.FILL);
        this.G = k0;
        k k1 = new k(1);  // 初始化器: Landroid/graphics/Paint;-><init>(I)V
        k1.setStyle(Paint.Style.STROKE);
        this.H = k1;
        this.I = new HashMap();
        this.J = new G();
        this.K = new ArrayList();
        this.O = TextRangeUnits.INDEX;
        this.M = c0;
        this.N = g0.b;
        v v0 = g0.q.createAnimation();
        this.L = v0;
        v0.addUpdateListener(this);
        this.addAnimation(v0);
        r2.k k2 = g0.r;
        if(k2 != null) {
            m m0 = k2.textStyle;
            if(m0 != null) {
                a a0 = m0.color;
                if(a0 != null) {
                    f f0 = a0.createAnimation();
                    this.P = f0;
                    f0.addUpdateListener(this);
                    this.addAnimation(f0);
                }
            }
        }
        if(k2 != null) {
            m m1 = k2.textStyle;
            if(m1 != null) {
                a a1 = m1.stroke;
                if(a1 != null) {
                    f f1 = a1.createAnimation();
                    this.R = f1;
                    f1.addUpdateListener(this);
                    this.addAnimation(f1);
                }
            }
        }
        if(k2 != null) {
            m m2 = k2.textStyle;
            if(m2 != null) {
                b b0 = m2.strokeWidth;
                if(b0 != null) {
                    o2.j j0 = b0.createAnimation();
                    this.T = j0;
                    j0.addUpdateListener(this);
                    this.addAnimation(j0);
                }
            }
        }
        if(k2 != null) {
            m m3 = k2.textStyle;
            if(m3 != null) {
                b b1 = m3.tracking;
                if(b1 != null) {
                    o2.j j1 = b1.createAnimation();
                    this.V = j1;
                    j1.addUpdateListener(this);
                    this.addAnimation(j1);
                }
            }
        }
        if(k2 != null) {
            m m4 = k2.textStyle;
            if(m4 != null) {
                d d0 = m4.opacity;
                if(d0 != null) {
                    f f2 = d0.createAnimation();
                    this.X = f2;
                    f2.addUpdateListener(this);
                    this.addAnimation(f2);
                }
            }
        }
        if(k2 != null) {
            l l0 = k2.rangeSelector;
            if(l0 != null) {
                d d1 = l0.start;
                if(d1 != null) {
                    f f3 = d1.createAnimation();
                    this.a0 = f3;
                    f3.addUpdateListener(this);
                    this.addAnimation(f3);
                }
            }
        }
        if(k2 != null) {
            l l1 = k2.rangeSelector;
            if(l1 != null) {
                d d2 = l1.end;
                if(d2 != null) {
                    f f4 = d2.createAnimation();
                    this.b0 = f4;
                    f4.addUpdateListener(this);
                    this.addAnimation(f4);
                }
            }
        }
        if(k2 != null) {
            l l2 = k2.rangeSelector;
            if(l2 != null) {
                d d3 = l2.offset;
                if(d3 != null) {
                    f f5 = d3.createAnimation();
                    this.c0 = f5;
                    f5.addUpdateListener(this);
                    this.addAnimation(f5);
                }
            }
        }
        if(k2 != null) {
            l l3 = k2.rangeSelector;
            if(l3 != null) {
                this.O = l3.units;
            }
        }
    }

    @Override  // t2.c
    public void addValueCallback(Object object0, x2.c c0) {
        super.addValueCallback(object0, c0);
        if(object0 == I.COLOR) {
            x x0 = this.Q;
            if(x0 != null) {
                this.removeAnimation(x0);
            }
            if(c0 == null) {
                this.Q = null;
                return;
            }
            x x1 = new x(c0);
            this.Q = x1;
            x1.addUpdateListener(this);
            this.addAnimation(this.Q);
            return;
        }
        if(object0 == I.STROKE_COLOR) {
            x x2 = this.S;
            if(x2 != null) {
                this.removeAnimation(x2);
            }
            if(c0 == null) {
                this.S = null;
                return;
            }
            x x3 = new x(c0);
            this.S = x3;
            x3.addUpdateListener(this);
            this.addAnimation(this.S);
            return;
        }
        if(object0 == I.STROKE_WIDTH) {
            x x4 = this.U;
            if(x4 != null) {
                this.removeAnimation(x4);
            }
            if(c0 == null) {
                this.U = null;
                return;
            }
            x x5 = new x(c0);
            this.U = x5;
            x5.addUpdateListener(this);
            this.addAnimation(this.U);
            return;
        }
        if(object0 == I.TEXT_TRACKING) {
            x x6 = this.W;
            if(x6 != null) {
                this.removeAnimation(x6);
            }
            if(c0 == null) {
                this.W = null;
                return;
            }
            x x7 = new x(c0);
            this.W = x7;
            x7.addUpdateListener(this);
            this.addAnimation(this.W);
            return;
        }
        if(object0 == I.TEXT_SIZE) {
            x x8 = this.Y;
            if(x8 != null) {
                this.removeAnimation(x8);
            }
            if(c0 == null) {
                this.Y = null;
                return;
            }
            x x9 = new x(c0);
            this.Y = x9;
            x9.addUpdateListener(this);
            this.addAnimation(this.Y);
            return;
        }
        if(object0 == I.TYPEFACE) {
            x x10 = this.Z;
            if(x10 != null) {
                this.removeAnimation(x10);
            }
            if(c0 == null) {
                this.Z = null;
                return;
            }
            x x11 = new x(c0);
            this.Z = x11;
            x11.addUpdateListener(this);
            this.addAnimation(this.Z);
            return;
        }
        if(object0 == I.TEXT) {
            this.L.setStringValueCallback(c0);
        }
    }

    @Override  // t2.c
    public final void drawLayer(Canvas canvas0, Matrix matrix0, int v) {
        int v21;
        String s5;
        List list6;
        Typeface typeface0;
        List list2;
        int v7;
        String s2;
        float f3;
        Object object0 = this.L.getValue();
        j j0 = this.N;
        q2.c c0 = (q2.c)j0.getFonts().get(((q2.b)object0).fontName);
        if(c0 == null) {
            return;
        }
        canvas0.save();
        canvas0.concat(matrix0);
        this.e(((q2.b)object0), v, 0);
        C c1 = this.M;
        o2.j j1 = this.V;
        k k0 = this.G;
        k k1 = this.H;
        if(c1.useTextGlyphs()) {
            float f = (this.Y == null ? ((q2.b)object0).size : ((float)(((Float)this.Y.getValue())))) / 100.0f;
            w2.j.getScale(matrix0);
            List list0 = Arrays.asList(((q2.b)object0).text.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int v2 = list0.size();
            float f1 = ((float)((q2.b)object0).tracking) / 10.0f;
            x x0 = this.W;
            if(x0 != null) {
                f1 += (float)(((Float)x0.getValue()));
            }
            else if(j1 != null) {
                f1 += (float)(((Float)j1.getValue()));
            }
            int v3 = 0;
            while(v3 < v2) {
                String s = (String)list0.get(v3);
                PointF pointF0 = ((q2.b)object0).boxSize;
                float f2 = f;
                List list1 = this.k(s, (pointF0 == null ? 0.0f : pointF0.x), c0, f2, f1, true);
                int v4 = 0;
                for(int v1 = -1; v4 < list1.size(); v1 = v5) {
                    t2.m m0 = (t2.m)list1.get(v4);
                    int v5 = v1 + 1;
                    canvas0.save();
                    if(this.j(canvas0, ((q2.b)object0), v5, m0.b)) {
                        String s1 = m0.a;
                        int v6 = 0;
                        while(v6 < s1.length()) {
                            q2.d d0 = (q2.d)j0.getCharacters().get(q2.d.hashFor(s1.charAt(v6), c0.getFamily(), c0.getStyle()));
                            if(d0 == null) {
                                f3 = f2;
                                s2 = s1;
                                v7 = v5;
                            }
                            else {
                                this.e(((q2.b)object0), v, v6);
                                HashMap hashMap0 = this.I;
                                if(hashMap0.containsKey(d0)) {
                                    list2 = (List)hashMap0.get(d0);
                                    s2 = s1;
                                    v7 = v5;
                                }
                                else {
                                    List list3 = d0.getShapes();
                                    s2 = s1;
                                    int v8 = list3.size();
                                    v7 = v5;
                                    ArrayList arrayList0 = new ArrayList(v8);
                                    for(int v9 = 0; v9 < v8; ++v9) {
                                        arrayList0.add(new e(c1, this, ((p)list3.get(v9)), j0));
                                    }
                                    hashMap0.put(d0, arrayList0);
                                    list2 = arrayList0;
                                }
                                for(int v10 = 0; v10 < list2.size(); ++v10) {
                                    Path path0 = ((e)list2.get(v10)).getPath();
                                    path0.computeBounds(this.E, false);
                                    this.F.reset();
                                    float f4 = -((q2.b)object0).baselineShift;
                                    float f5 = w2.j.dpScale();
                                    this.F.preTranslate(0.0f, f4 * f5);
                                    this.F.preScale(f2, f2);
                                    path0.transform(this.F);
                                    if(((q2.b)object0).strokeOverFill) {
                                        n.g(path0, k0, canvas0);
                                        n.g(path0, k1, canvas0);
                                    }
                                    else {
                                        n.g(path0, k1, canvas0);
                                        n.g(path0, k0, canvas0);
                                    }
                                }
                                f3 = f2;
                                canvas0.translate(w2.j.dpScale() * (((float)d0.getWidth()) * f3) + f1, 0.0f);
                            }
                            ++v6;
                            f2 = f3;
                            s1 = s2;
                            v5 = v7;
                        }
                    }
                    canvas0.restore();
                    ++v4;
                }
                ++v3;
                f = f2;
            }
        }
        else {
            x x1 = this.Z;
            if(x1 == null) {
            label_102:
                typeface0 = c1.getTypeface(c0);
                if(typeface0 == null) {
                    typeface0 = c0.getTypeface();
                }
            }
            else {
                typeface0 = (Typeface)x1.getValue();
                if(typeface0 == null) {
                    goto label_102;
                }
            }
            if(typeface0 != null) {
                String s3 = ((q2.b)object0).text;
                V v11 = c1.getTextDelegate();
                if(v11 != null) {
                    s3 = v11.getTextInternal(this.getName(), s3);
                }
                k0.setTypeface(typeface0);
                float f6 = this.Y == null ? ((q2.b)object0).size : ((float)(((Float)this.Y.getValue())));
                k0.setTextSize(w2.j.dpScale() * f6);
                k1.setTypeface(k0.getTypeface());
                k1.setTextSize(k0.getTextSize());
                float f7 = ((float)((q2.b)object0).tracking) / 10.0f;
                x x2 = this.W;
                if(x2 != null) {
                    f7 += (float)(((Float)x2.getValue()));
                }
                else if(j1 != null) {
                    f7 += (float)(((Float)j1.getValue()));
                }
                float f8 = w2.j.dpScale() * f7 * f6 / 100.0f;
                List list4 = Arrays.asList(s3.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                int v12 = list4.size();
                int v13 = -1;
                int v14 = 0;
                int v15 = 0;
                while(v14 < v12) {
                    Object object1 = list4.get(v14);
                    PointF pointF1 = ((q2.b)object0).boxSize;
                    List list5 = this.k(((String)object1), (pointF1 == null ? 0.0f : pointF1.x), c0, 0.0f, f8, false);
                    int v16 = 0;
                    while(v16 < list5.size()) {
                        t2.m m1 = (t2.m)list5.get(v16);
                        canvas0.save();
                        if(this.j(canvas0, ((q2.b)object0), v13 + 1, m1.b)) {
                            String s4 = m1.a;
                            int v17 = 0;
                            while(v17 < s4.length()) {
                                int v18 = s4.codePointAt(v17);
                                int v19 = Character.charCount(v18) + v17;
                            alab1:
                                while(true) {
                                    if(v19 < s4.length()) {
                                        int v20 = s4.codePointAt(v19);
                                        list6 = list4;
                                        switch(Character.getType(v20)) {
                                            case 6: 
                                            case 8: 
                                            case 16: 
                                            case 19: 
                                            case 27: 
                                            case 28: {
                                                v19 += Character.charCount(v20);
                                                v18 = v18 * 0x1F + v20;
                                                list4 = list6;
                                                continue;
                                            }
                                            default: {
                                                break alab1;
                                            }
                                        }
                                    }
                                    list6 = list4;
                                    break;
                                }
                                G g0 = this.J;
                                if(g0.containsKey(((long)v18))) {
                                    s5 = (String)g0.get(((long)v18));
                                    v21 = v12;
                                }
                                else {
                                    StringBuilder stringBuilder0 = this.D;
                                    v21 = v12;
                                    stringBuilder0.setLength(0);
                                    for(int v22 = v17; v22 < v19; v22 += Character.charCount(v23)) {
                                        int v23 = s4.codePointAt(v22);
                                        stringBuilder0.appendCodePoint(v23);
                                    }
                                    s5 = stringBuilder0.toString();
                                    g0.put(((long)v18), s5);
                                }
                                this.e(((q2.b)object0), v, v15 + v17);
                                if(((q2.b)object0).strokeOverFill) {
                                    n.f(s5, k0, canvas0);
                                    n.f(s5, k1, canvas0);
                                }
                                else {
                                    n.f(s5, k1, canvas0);
                                    n.f(s5, k0, canvas0);
                                }
                                canvas0.translate(k0.measureText(s5) + f8, 0.0f);
                                v17 += s5.length();
                                list4 = list6;
                                v12 = v21;
                            }
                        }
                        ++v13;
                        v15 = m1.a.length() + v15;
                        canvas0.restore();
                        ++v16;
                    }
                    ++v14;
                }
            }
        }
        canvas0.restore();
    }

    public final void e(q2.b b0, int v, int v1) {
        x x0 = this.Q;
        k k0 = this.G;
        if(x0 == null) {
            f f0 = this.P;
            if(f0 == null || !this.i(v1)) {
                k0.setColor(b0.color);
            }
            else {
                k0.setColor(((int)(((Integer)f0.getValue()))));
            }
        }
        else {
            k0.setColor(((int)(((Integer)x0.getValue()))));
        }
        x x1 = this.S;
        k k1 = this.H;
        if(x1 == null) {
            f f1 = this.R;
            if(f1 == null || !this.i(v1)) {
                k1.setColor(b0.strokeColor);
            }
            else {
                k1.setColor(((int)(((Integer)f1.getValue()))));
            }
        }
        else {
            k1.setColor(((int)(((Integer)x1.getValue()))));
        }
        int v2 = 100;
        int v3 = this.transform.getOpacity() == null ? 100 : ((int)(((Integer)this.transform.getOpacity().getValue())));
        f f2 = this.X;
        if(f2 != null && this.i(v1)) {
            v2 = (int)(((Integer)f2.getValue()));
        }
        int v4 = Math.round(((float)v2) / 100.0f * (((float)v3) * 255.0f / 100.0f) * ((float)v) / 255.0f);
        k0.setAlpha(v4);
        k1.setAlpha(v4);
        x x2 = this.U;
        if(x2 != null) {
            k1.setStrokeWidth(((float)(((Float)x2.getValue()))));
            return;
        }
        o2.j j0 = this.T;
        if(j0 != null && this.i(v1)) {
            k1.setStrokeWidth(((float)(((Float)j0.getValue()))));
            return;
        }
        float f3 = b0.strokeWidth;
        k1.setStrokeWidth(w2.j.dpScale() * f3);
    }

    public static void f(String s, Paint paint0, Canvas canvas0) {
        if(paint0.getColor() == 0) {
            return;
        }
        if(paint0.getStyle() == Paint.Style.STROKE && paint0.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas0.drawText(s, 0, s.length(), 0.0f, 0.0f, paint0);
    }

    public static void g(Path path0, Paint paint0, Canvas canvas0) {
        if(paint0.getColor() == 0) {
            return;
        }
        if(paint0.getStyle() == Paint.Style.STROKE && paint0.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas0.drawPath(path0, paint0);
    }

    @Override  // t2.c
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        super.getBounds(rectF0, matrix0, z);
        rectF0.set(0.0f, 0.0f, ((float)this.N.getBounds().width()), ((float)this.N.getBounds().height()));
    }

    public final t2.m h(int v) {
        ArrayList arrayList0 = this.K;
        for(int v1 = arrayList0.size(); v1 < v; ++v1) {
            t2.m m0 = new t2.m();  // 初始化器: Ljava/lang/Object;-><init>()V
            m0.a = "";
            m0.b = 0.0f;
            arrayList0.add(m0);
        }
        return (t2.m)arrayList0.get(v - 1);
    }

    public final boolean i(int v) {
        int v1 = ((q2.b)this.L.getValue()).text.length();
        f f0 = this.a0;
        if(f0 != null) {
            f f1 = this.b0;
            if(f1 != null) {
                int v2 = Math.min(((int)(((Integer)f0.getValue()))), ((int)(((Integer)f1.getValue()))));
                int v3 = Math.max(((int)(((Integer)f0.getValue()))), ((int)(((Integer)f1.getValue()))));
                f f2 = this.c0;
                if(f2 != null) {
                    int v4 = (int)(((Integer)f2.getValue()));
                    v2 += v4;
                    v3 += v4;
                }
                if(this.O == TextRangeUnits.INDEX) {
                    return v >= v2 && v < v3;
                }
                float f3 = ((float)v) / ((float)v1) * 100.0f;
                return f3 >= ((float)v2) && f3 < ((float)v3);
            }
        }
        return true;
    }

    public final boolean j(Canvas canvas0, q2.b b0, int v, float f) {
        PointF pointF0 = b0.boxPosition;
        PointF pointF1 = b0.boxSize;
        float f1 = w2.j.dpScale();
        float f2 = 0.0f;
        float f3 = ((float)v) * b0.lineHeight * f1 + (pointF0 == null ? 0.0f : b0.lineHeight * f1 + pointF0.y);
        if(this.M.getClipTextToBoundingBox() && pointF1 != null && pointF0 != null && f3 >= pointF0.y + pointF1.y + b0.size) {
            return false;
        }
        float f4 = pointF0 == null ? 0.0f : pointF0.x;
        if(pointF1 != null) {
            f2 = pointF1.x;
        }
        switch(t2.l.a[b0.justification.ordinal()]) {
            case 1: {
                canvas0.translate(f4, f3);
                return true;
            }
            case 2: {
                canvas0.translate(f4 + f2 - f, f3);
                return true;
            }
            case 3: {
                canvas0.translate(f2 / 2.0f + f4 - f / 2.0f, f3);
                return true;
            }
            default: {
                return true;
            }
        }
    }

    public final List k(String s, float f, q2.c c0, float f1, float f2, boolean z) {
        float f6;
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        boolean z1 = false;
        int v3 = 0;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        while(v < s.length()) {
            int v4 = s.charAt(v);
            if(z) {
                q2.d d0 = (q2.d)this.N.getCharacters().get(q2.d.hashFor(((char)v4), c0.getFamily(), c0.getStyle()));
                if(d0 != null) {
                    f6 = w2.j.dpScale() * (((float)d0.getWidth()) * f1) + f2;
                    goto label_16;
                }
            }
            else {
                f6 = this.G.measureText(s.substring(v, v + 1)) + f2;
            label_16:
                if(v4 == 0x20) {
                    z1 = true;
                    f5 = f6;
                }
                else if(z1) {
                    z1 = false;
                    v3 = v;
                    f4 = f6;
                }
                else {
                    f4 += f6;
                }
                f3 += f6;
                if(f > 0.0f && f3 >= f && v4 != 0x20) {
                    ++v1;
                    t2.m m0 = this.h(v1);
                    if(v3 == v2) {
                        String s1 = s.substring(v2, v);
                        String s2 = s1.trim();
                        m0.a = s2;
                        m0.b = f3 - f6 - ((float)(s2.length() - s1.length())) * f5;
                        v2 = v;
                        v3 = v2;
                        f3 = f6;
                        f4 = f3;
                    }
                    else {
                        String s3 = s.substring(v2, v3 - 1);
                        String s4 = s3.trim();
                        m0.a = s4;
                        m0.b = f3 - f4 - ((float)(s3.length() - s4.length())) * f5 - f5;
                        f3 = f4;
                        v2 = v3;
                    }
                }
            }
            ++v;
        }
        if(f3 > 0.0f) {
            ++v1;
            t2.m m1 = this.h(v1);
            m1.a = s.substring(v2);
            m1.b = f3;
        }
        return this.K.subList(0, v1);
    }
}

