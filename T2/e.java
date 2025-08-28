package t2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.G;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.j;
import java.util.ArrayList;
import java.util.List;
import o2.f;
import o2.x;
import r2.b;
import w2.d;

public final class e extends c {
    public f D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final Paint H;
    public Boolean I;
    public Boolean J;
    public float K;
    public boolean L;

    public e(C c0, g g0, List list0, j j0) {
        super(c0, g0);
        i i1;
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Paint();
        this.L = true;
        b b0 = g0.s;
        if(b0 == null) {
            this.D = null;
        }
        else {
            o2.j j1 = b0.createAnimation();
            this.D = j1;
            this.addAnimation(j1);
            this.D.addUpdateListener(this);
        }
        G g1 = new G(j0.getLayers().size());
        int v = list0.size() - 1;
        i i0 = null;
        while(v >= 0) {
            g g2 = (g)list0.get(v);
            switch(t2.b.a[g2.getLayerType().ordinal()]) {
                case 1: {
                    i1 = new i(c0, g2, this, j0);
                    break;
                }
                case 2: {
                    i1 = new e(c0, g2, j0.getPrecomps(g2.getRefId()), j0);
                    break;
                }
                case 3: {
                    i1 = new t2.j(c0, g2);
                    break;
                }
                case 4: {
                    i1 = new t2.f(c0, g2);
                    break;
                }
                case 5: {
                    i1 = new h(c0, g2);  // 初始化器: Lt2/c;-><init>(Lcom/airbnb/lottie/C;Lt2/g;)V
                    break;
                }
                case 6: {
                    i1 = new n(c0, g2);
                    break;
                }
                default: {
                    d.warning(("Unknown layer type " + g2.getLayerType()));
                    i1 = null;
                }
            }
            if(i1 != null) {
                g1.put(i1.q.getId(), i1);
                if(i0 == null) {
                    this.E.add(0, i1);
                    switch(t2.d.a[g2.u.ordinal()]) {
                        case 1: 
                        case 2: {
                            i0 = i1;
                        }
                    }
                }
                else {
                    i0.t = i1;
                    i0 = null;
                }
            }
            --v;
        }
        for(int v1 = 0; v1 < g1.size(); ++v1) {
            c c1 = (c)g1.get(g1.keyAt(v1));
            if(c1 != null) {
                c c2 = (c)g1.get(c1.q.f);
                if(c2 != null) {
                    c1.u = c2;
                }
            }
        }
    }

    @Override  // t2.c
    public void addValueCallback(Object object0, x2.c c0) {
        super.addValueCallback(object0, c0);
        if(object0 == I.TIME_REMAP) {
            if(c0 == null) {
                f f0 = this.D;
                if(f0 != null) {
                    f0.setValueCallback(null);
                }
            }
            else {
                x x0 = new x(c0);
                this.D = x0;
                x0.addUpdateListener(this);
                this.addAnimation(this.D);
            }
        }
    }

    @Override  // t2.c
    public final void d(q2.e e0, int v, List list0, q2.e e1) {
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.E;
            if(v1 >= arrayList0.size()) {
                break;
            }
            ((c)arrayList0.get(v1)).resolveKeyPath(e0, v, list0, e1);
        }
    }

    @Override  // t2.c
    public final void drawLayer(Canvas canvas0, Matrix matrix0, int v) {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("CompositionLayer#draw");
        }
        RectF rectF0 = this.G;
        g g0 = this.q;
        rectF0.set(0.0f, 0.0f, g0.o, g0.p);
        matrix0.mapRect(rectF0);
        ArrayList arrayList0 = this.E;
        boolean z = this.p.isApplyingOpacityToLayersEnabled() && arrayList0.size() > 1 && v != 0xFF;
        if(z) {
            this.H.setAlpha(v);
            w2.j.saveLayerCompat(canvas0, rectF0, this.H);
        }
        else {
            canvas0.save();
        }
        if(z) {
            v = 0xFF;
        }
        for(int v1 = arrayList0.size() - 1; v1 >= 0; --v1) {
            if((!this.L && "__container".equals(g0.getName()) || rectF0.isEmpty() ? true : canvas0.clipRect(rectF0))) {
                ((c)arrayList0.get(v1)).draw(canvas0, matrix0, v);
            }
        }
        canvas0.restore();
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("CompositionLayer#draw");
        }
    }

    @Override  // t2.c
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        super.getBounds(rectF0, matrix0, z);
        ArrayList arrayList0 = this.E;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            this.F.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((c)arrayList0.get(v)).getBounds(this.F, this.o, true);
            rectF0.union(this.F);
        }
    }

    public float getProgress() {
        return this.K;
    }

    public boolean hasMasks() {
        if(this.J == null) {
            ArrayList arrayList0 = this.E;
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                c c0 = (c)arrayList0.get(v);
                if(c0 instanceof i) {
                    if(c0.c()) {
                        this.J = Boolean.TRUE;
                        return true;
                    }
                }
                else if(c0 instanceof e && ((e)c0).hasMasks()) {
                    this.J = Boolean.TRUE;
                    return true;
                }
            }
            this.J = Boolean.FALSE;
        }
        return this.J.booleanValue();
    }

    public boolean hasMatte() {
        if(this.I == null) {
            if(this.t != null) {
                this.I = Boolean.TRUE;
                return true;
            }
            ArrayList arrayList0 = this.E;
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                if(((c)arrayList0.get(v)).t != null) {
                    this.I = Boolean.TRUE;
                    return true;
                }
            }
            this.I = Boolean.FALSE;
        }
        return this.I.booleanValue();
    }

    public void setClipToCompositionBounds(boolean z) {
        this.L = z;
    }

    @Override  // t2.c
    public void setOutlineMasksAndMattes(boolean z) {
        super.setOutlineMasksAndMattes(z);
        for(Object object0: this.E) {
            ((c)object0).setOutlineMasksAndMattes(z);
        }
    }

    @Override  // t2.c
    public void setProgress(float f) {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("CompositionLayer#setProgress");
        }
        this.K = f;
        super.setProgress(f);
        g g0 = this.q;
        if(this.D != null) {
            float f1 = (float)(((Float)this.D.getValue()));
            f = (g0.b.getFrameRate() * f1 - g0.b.getStartFrame()) / (this.p.getComposition().getDurationFrames() + 0.01f);
        }
        if(this.D == null) {
            f -= g0.n / g0.b.getDurationFrames();
        }
        if(g0.m != 0.0f && !"__container".equals(g0.getName())) {
            f /= g0.m;
        }
        ArrayList arrayList0 = this.E;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            ((c)arrayList0.get(v)).setProgress(f);
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("CompositionLayer#setProgress");
        }
    }
}

