package t2;

import android.graphics.BlurMaskFilter.Blur;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask.MaskMode;
import com.airbnb.lottie.model.layer.Layer.MatteType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n2.f;
import o2.a;
import o2.j;
import o2.n;
import o2.w;
import q2.e;
import s2.h;

public abstract class c implements f, a, q2.f {
    public float A;
    public BlurMaskFilter B;
    public m2.a C;
    public final Path a;
    public final Matrix b;
    public final Matrix c;
    public final m2.a d;
    public final m2.a e;
    public final m2.a f;
    public final m2.a g;
    public final m2.a h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final String n;
    public final Matrix o;
    public final C p;
    public final g q;
    public final n r;
    public final j s;
    public c t;
    public final w transform;
    public c u;
    public List v;
    public final ArrayList w;
    public boolean x;
    public boolean y;
    public m2.a z;

    public c(C c0, g g0) {
        super();
        this.a = new Path();
        this.b = new Matrix();
        this.c = new Matrix();
        boolean z = true;
        this.d = new m2.a(1);
        PorterDuff.Mode porterDuff$Mode0 = PorterDuff.Mode.DST_IN;
        this.e = new m2.a(1, porterDuff$Mode0);
        PorterDuff.Mode porterDuff$Mode1 = PorterDuff.Mode.DST_OUT;
        this.f = new m2.a(1, porterDuff$Mode1);
        m2.a a0 = new m2.a(1);
        this.g = a0;
        this.h = new m2.a(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.o = new Matrix();
        this.w = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.p = c0;
        this.q = g0;
        this.n = g0.getName() + "#draw";
        if(g0.u == Layer.MatteType.INVERT) {
            a0.setXfermode(new PorterDuffXfermode(porterDuff$Mode1));
        }
        else {
            a0.setXfermode(new PorterDuffXfermode(porterDuff$Mode0));
        }
        w w0 = g0.i.createAnimation();
        this.transform = w0;
        w0.addListener(this);
        List list0 = g0.h;
        if(list0 != null && !list0.isEmpty()) {
            n n0 = new n(list0);
            this.r = n0;
            for(Object object0: n0.getMaskAnimations()) {
                ((o2.f)object0).addUpdateListener(this);
            }
            for(Object object1: this.r.getOpacityAnimations()) {
                this.addAnimation(((o2.f)object1));
                ((o2.f)object1).addUpdateListener(this);
            }
        }
        g g1 = this.q;
        if(!g1.t.isEmpty()) {
            j j0 = new j(g1.t);
            this.s = j0;
            j0.setIsDiscrete();
            t2.a a1 = new t2.a(this);
            this.s.addUpdateListener(a1);
            if(((float)(((Float)this.s.getValue()))) != 1.0f) {
                z = false;
            }
            if(z != this.x) {
                this.x = z;
                this.p.invalidateSelf();
            }
            this.addAnimation(this.s);
            return;
        }
        if(!this.x) {
            this.x = true;
            this.p.invalidateSelf();
        }
    }

    public final void a() {
        if(this.v != null) {
            return;
        }
        if(this.u == null) {
            this.v = Collections.emptyList();
            return;
        }
        this.v = new ArrayList();
        for(c c0 = this.u; c0 != null; c0 = c0.u) {
            this.v.add(c0);
        }
    }

    public void addAnimation(o2.f f0) {
        if(f0 == null) {
            return;
        }
        this.w.add(f0);
    }

    @Override  // q2.f
    public void addValueCallback(Object object0, x2.c c0) {
        this.transform.applyValueCallback(object0, c0);
    }

    public final void b(Canvas canvas0) {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("Layer#clearLayer");
        }
        canvas0.drawRect(this.i.left - 1.0f, this.i.top - 1.0f, this.i.right + 1.0f, this.i.bottom + 1.0f, this.h);
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("Layer#clearLayer");
        }
    }

    public final boolean c() {
        return this.r != null && !this.r.getMaskAnimations().isEmpty();
    }

    public void d(e e0, int v, List list0, e e1) {
    }

    @Override  // n2.f
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        int v10;
        int v8;
        RectF rectF4;
        Path path4;
        C c1;
        n n1;
        g g1;
        Path path2;
        int v2;
        String s = this.n;
        com.airbnb.lottie.c.beginSection(s);
        if(this.x) {
            g g0 = this.q;
            if(!g0.isHidden()) {
                this.a();
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.beginSection("Layer#parentMatrix");
                }
                Matrix matrix1 = this.b;
                matrix1.reset();
                matrix1.set(matrix0);
                for(int v1 = this.v.size() - 1; v1 >= 0; --v1) {
                    matrix1.preConcat(((c)this.v.get(v1)).transform.getMatrix());
                }
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.endSection("Layer#parentMatrix");
                }
                o2.f f0 = this.transform.getOpacity();
                if(f0 == null) {
                    v2 = 100;
                }
                else {
                    Integer integer0 = (Integer)f0.getValue();
                    v2 = integer0 == null ? 100 : ((int)integer0);
                }
                int v3 = (int)(((float)v) / 255.0f * ((float)v2) / 100.0f * 255.0f);
                C c0 = this.p;
                if(this.t == null && !this.c() && this.getBlendMode() == LBlendMode.NORMAL) {
                    matrix1.preConcat(this.transform.getMatrix());
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.beginSection("Layer#drawLayer");
                    }
                    this.drawLayer(canvas0, matrix1, v3);
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.endSection("Layer#drawLayer");
                    }
                    c0.getComposition().getPerformanceTracker().recordRenderTime(g0.getName(), com.airbnb.lottie.c.endSection(s));
                    return;
                }
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.beginSection("Layer#computeBounds");
                }
                RectF rectF0 = this.i;
                this.getBounds(rectF0, matrix1, false);
                if(this.t != null && g0.u != Layer.MatteType.INVERT) {
                    this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.t.getBounds(this.l, matrix0, true);
                    if(!rectF0.intersect(this.l)) {
                        rectF0.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix1.preConcat(this.transform.getMatrix());
                RectF rectF1 = this.k;
                rectF1.set(0.0f, 0.0f, 0.0f, 0.0f);
                Path path0 = this.a;
                n n0 = this.r;
                if(this.c()) {
                    int v4 = n0.getMasks().size();
                    int v5 = 0;
                alab1:
                    while(true) {
                        if(v5 >= v4) {
                            goto label_89;
                        }
                        h h0 = (h)n0.getMasks().get(v5);
                        Path path1 = (Path)((o2.f)n0.getMaskAnimations().get(v5)).getValue();
                        if(path1 == null) {
                            n1 = n0;
                            path2 = path0;
                            g1 = g0;
                        }
                        else {
                            path0.set(path1);
                            path0.transform(matrix1);
                            n1 = n0;
                            switch(b.b[h0.getMaskMode().ordinal()]) {
                                case 1: 
                                case 2: {
                                    break alab1;
                                }
                                case 3: 
                                case 4: {
                                    if(h0.isInverted()) {
                                        break alab1;
                                    }
                                label_71:
                                    RectF rectF2 = this.m;
                                    path0.computeBounds(rectF2, false);
                                    if(v5 == 0) {
                                        rectF1.set(rectF2);
                                        path2 = path0;
                                        g1 = g0;
                                    }
                                    else {
                                        path2 = path0;
                                        g1 = g0;
                                        rectF1.set(Math.min(rectF1.left, rectF2.left), Math.min(rectF1.top, rectF2.top), Math.max(rectF1.right, rectF2.right), Math.max(rectF1.bottom, rectF2.bottom));
                                    }
                                    break;
                                }
                                default: {
                                    goto label_71;
                                }
                            }
                        }
                        ++v5;
                        n0 = n1;
                        path0 = path2;
                        g0 = g1;
                    }
                }
                else {
                    n1 = n0;
                }
                Path path3 = path0;
                g g2 = g0;
                goto label_95;
            label_89:
                n1 = n0;
                path3 = path0;
                g2 = g0;
                if(!rectF0.intersect(rectF1)) {
                    rectF0.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            label_95:
                RectF rectF3 = this.j;
                rectF3.set(0.0f, 0.0f, ((float)canvas0.getWidth()), ((float)canvas0.getHeight()));
                Matrix matrix2 = this.c;
                canvas0.getMatrix(matrix2);
                if(!matrix2.isIdentity()) {
                    matrix2.invert(matrix2);
                    matrix2.mapRect(rectF3);
                }
                if(!rectF0.intersect(rectF3)) {
                    rectF0.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.endSection("Layer#computeBounds");
                }
                if(rectF0.width() < 1.0f || rectF0.height() < 1.0f) {
                    c1 = c0;
                    rectF4 = rectF0;
                }
                else {
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.beginSection("Layer#saveLayer");
                    }
                    m2.a a0 = this.d;
                    a0.setAlpha(0xFF);
                    x0.j.setBlendMode(a0, this.getBlendMode().toNativeBlendMode());
                    w2.j.saveLayerCompat(canvas0, rectF0, a0);
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.endSection("Layer#saveLayer");
                    }
                    if(this.getBlendMode() == LBlendMode.MULTIPLY) {
                        if(this.C == null) {
                            m2.a a1 = new m2.a();
                            this.C = a1;
                            a1.setColor(-1);
                        }
                        path4 = path3;
                        c1 = c0;
                        rectF4 = rectF0;
                        canvas0.drawRect(rectF0.left - 1.0f, rectF0.top - 1.0f, rectF0.right + 1.0f, rectF0.bottom + 1.0f, this.C);
                    }
                    else {
                        this.b(canvas0);
                        c1 = c0;
                        path4 = path3;
                        rectF4 = rectF0;
                    }
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.beginSection("Layer#drawLayer");
                    }
                    this.drawLayer(canvas0, matrix1, v3);
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.endSection("Layer#drawLayer");
                    }
                    if(this.c()) {
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.beginSection("Layer#saveLayer");
                        }
                        m2.a a2 = this.e;
                        w2.j.saveLayerCompat(canvas0, rectF4, a2, 19);
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.endSection("Layer#saveLayer");
                        }
                        int v6 = 0;
                        while(v6 < n1.getMasks().size()) {
                            h h1 = (h)n1.getMasks().get(v6);
                            o2.f f1 = (o2.f)n1.getMaskAnimations().get(v6);
                            o2.f f2 = (o2.f)n1.getOpacityAnimations().get(v6);
                            int v7 = b.b[h1.getMaskMode().ordinal()];
                            if(v7 == 1) {
                                v8 = v3;
                                if(!n1.getMaskAnimations().isEmpty()) {
                                    int v9 = 0;
                                    while(true) {
                                        if(v9 < n1.getMasks().size()) {
                                            if(((h)n1.getMasks().get(v9)).getMaskMode() == Mask.MaskMode.MASK_MODE_NONE) {
                                                ++v9;
                                                continue;
                                            }
                                            else {
                                                break;
                                            }
                                        }
                                        a0.setAlpha(0xFF);
                                        canvas0.drawRect(rectF4, a0);
                                        break;
                                    }
                                }
                            }
                            else {
                                m2.a a3 = this.f;
                                v8 = v3;
                                switch(v7) {
                                    case 2: {
                                        if(v6 == 0) {
                                            a0.setColor(0xFF000000);
                                            a0.setAlpha(0xFF);
                                            canvas0.drawRect(rectF4, a0);
                                        }
                                        if(h1.isInverted()) {
                                            w2.j.saveLayerCompat(canvas0, rectF4, a3);
                                            canvas0.drawRect(rectF4, a0);
                                            a3.setAlpha(((int)(((float)(((int)(((Integer)f2.getValue()))))) * 2.55f)));
                                            path4.set(((Path)f1.getValue()));
                                            path4.transform(matrix1);
                                            canvas0.drawPath(path4, a3);
                                            canvas0.restore();
                                        }
                                        else {
                                            path4.set(((Path)f1.getValue()));
                                            path4.transform(matrix1);
                                            canvas0.drawPath(path4, a3);
                                        }
                                        break;
                                    }
                                    case 3: {
                                        if(h1.isInverted()) {
                                            w2.j.saveLayerCompat(canvas0, rectF4, a2);
                                            canvas0.drawRect(rectF4, a0);
                                            a3.setAlpha(((int)(((float)(((int)(((Integer)f2.getValue()))))) * 2.55f)));
                                            path4.set(((Path)f1.getValue()));
                                            path4.transform(matrix1);
                                            canvas0.drawPath(path4, a3);
                                        }
                                        else {
                                            w2.j.saveLayerCompat(canvas0, rectF4, a2);
                                            path4.set(((Path)f1.getValue()));
                                            path4.transform(matrix1);
                                            a0.setAlpha(((int)(((float)(((int)(((Integer)f2.getValue()))))) * 2.55f)));
                                            canvas0.drawPath(path4, a0);
                                        }
                                        canvas0.restore();
                                        break;
                                    }
                                    case 4: {
                                        if(h1.isInverted()) {
                                            w2.j.saveLayerCompat(canvas0, rectF4, a0);
                                            canvas0.drawRect(rectF4, a0);
                                            path4.set(((Path)f1.getValue()));
                                            path4.transform(matrix1);
                                            a0.setAlpha(((int)(((float)(((int)(((Integer)f2.getValue()))))) * 2.55f)));
                                            canvas0.drawPath(path4, a3);
                                            canvas0.restore();
                                        }
                                        else {
                                            path4.set(((Path)f1.getValue()));
                                            path4.transform(matrix1);
                                            a0.setAlpha(((int)(((float)(((int)(((Integer)f2.getValue()))))) * 2.55f)));
                                            canvas0.drawPath(path4, a0);
                                        }
                                    }
                                }
                            }
                            ++v6;
                            v3 = v8;
                        }
                        v10 = v3;
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.beginSection("Layer#restoreLayer");
                        }
                        canvas0.restore();
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.endSection("Layer#restoreLayer");
                        }
                    }
                    else {
                        v10 = v3;
                    }
                    if(this.t != null) {
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.beginSection("Layer#drawMatte");
                            com.airbnb.lottie.c.beginSection("Layer#saveLayer");
                        }
                        w2.j.saveLayerCompat(canvas0, rectF4, this.g, 19);
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.endSection("Layer#saveLayer");
                        }
                        this.b(canvas0);
                        this.t.draw(canvas0, matrix0, v10);
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.beginSection("Layer#restoreLayer");
                        }
                        canvas0.restore();
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.endSection("Layer#restoreLayer");
                            com.airbnb.lottie.c.endSection("Layer#drawMatte");
                        }
                    }
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.beginSection("Layer#restoreLayer");
                    }
                    canvas0.restore();
                    if(com.airbnb.lottie.c.isTraceEnabled()) {
                        com.airbnb.lottie.c.endSection("Layer#restoreLayer");
                    }
                }
                if(this.y) {
                    m2.a a4 = this.z;
                    if(a4 != null) {
                        a4.setStyle(Paint.Style.STROKE);
                        this.z.setColor(0xFFFC2803);
                        this.z.setStrokeWidth(4.0f);
                        canvas0.drawRect(rectF4, this.z);
                        this.z.setStyle(Paint.Style.FILL);
                        this.z.setColor(0x50EBEBEB);
                        canvas0.drawRect(rectF4, this.z);
                    }
                }
                c1.getComposition().getPerformanceTracker().recordRenderTime(g2.getName(), com.airbnb.lottie.c.endSection(s));
                return;
            }
        }
        com.airbnb.lottie.c.endSection(s);
    }

    public abstract void drawLayer(Canvas arg1, Matrix arg2, int arg3);

    public LBlendMode getBlendMode() {
        return this.q.getBlendMode();
    }

    public s2.a getBlurEffect() {
        return this.q.getBlurEffect();
    }

    public BlurMaskFilter getBlurMaskFilter(float f) {
        if(this.A == f) {
            return this.B;
        }
        BlurMaskFilter blurMaskFilter0 = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.B = blurMaskFilter0;
        this.A = f;
        return blurMaskFilter0;
    }

    @Override  // n2.f
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        this.a();
        Matrix matrix1 = this.o;
        matrix1.set(matrix0);
        if(z) {
            List list0 = this.v;
            if(list0 == null) {
                c c0 = this.u;
                if(c0 != null) {
                    matrix1.preConcat(c0.transform.getMatrix());
                }
            }
            else {
                for(int v = list0.size() - 1; v >= 0; --v) {
                    matrix1.preConcat(((c)this.v.get(v)).transform.getMatrix());
                }
            }
        }
        matrix1.preConcat(this.transform.getMatrix());
    }

    public v2.j getDropShadowEffect() {
        return this.q.getDropShadowEffect();
    }

    @Override  // n2.f
    public String getName() {
        return this.q.getName();
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.p.invalidateSelf();
    }

    public void removeAnimation(o2.f f0) {
        this.w.remove(f0);
    }

    @Override  // q2.f
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        c c0 = this.t;
        if(c0 != null) {
            e e2 = e1.addKey(c0.getName());
            if(e0.fullyResolvesTo(this.t.getName(), v)) {
                list0.add(e2.resolve(this.t));
            }
            if(e0.propagateToChildren(this.getName(), v)) {
                int v1 = e0.incrementDepthBy(this.t.getName(), v);
                this.t.d(e0, v1 + v, list0, e2);
            }
        }
        if(!e0.matches(this.getName(), v)) {
            return;
        }
        if(!"__container".equals(this.getName())) {
            e1 = e1.addKey(this.getName());
            if(e0.fullyResolvesTo(this.getName(), v)) {
                list0.add(e1.resolve(this));
            }
        }
        if(e0.propagateToChildren(this.getName(), v)) {
            this.d(e0, e0.incrementDepthBy(this.getName(), v) + v, list0, e1);
        }
    }

    @Override  // n2.f
    public void setContents(List list0, List list1) {
    }

    public void setOutlineMasksAndMattes(boolean z) {
        if(z && this.z == null) {
            this.z = new m2.a();
        }
        this.y = z;
    }

    public void setProgress(float f) {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("BaseLayer#setProgress");
            com.airbnb.lottie.c.beginSection("BaseLayer#setProgress.transform");
        }
        this.transform.setProgress(f);
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("BaseLayer#setProgress.transform");
        }
        n n0 = this.r;
        if(n0 != null) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.beginSection("BaseLayer#setProgress.mask");
            }
            for(int v1 = 0; v1 < n0.getMaskAnimations().size(); ++v1) {
                ((o2.f)n0.getMaskAnimations().get(v1)).setProgress(f);
            }
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("BaseLayer#setProgress.mask");
            }
        }
        if(this.s != null) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.beginSection("BaseLayer#setProgress.inout");
            }
            this.s.setProgress(f);
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("BaseLayer#setProgress.inout");
            }
        }
        if(this.t != null) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.beginSection("BaseLayer#setProgress.matte");
            }
            this.t.setProgress(f);
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("BaseLayer#setProgress.matte");
            }
        }
        ArrayList arrayList0 = this.w;
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection(("BaseLayer#setProgress.animations." + arrayList0.size()));
        }
        for(int v = 0; v < arrayList0.size(); ++v) {
            ((o2.f)arrayList0.get(v)).setProgress(f);
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection(("BaseLayer#setProgress.animations." + arrayList0.size()));
            com.airbnb.lottie.c.endSection("BaseLayer#setProgress");
        }
    }
}

