package androidx.compose.ui.graphics.painter;

import O.i;
import O.m;
import O.r;
import O.s;
import U7.l;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class Painter {
    public Q0 b;
    public boolean c;
    public d0 d;
    public float e;
    public LayoutDirection f;

    public Painter() {
        super();
        this.e = 1.0f;
        this.f = LayoutDirection.Ltr;
        new l() {
            {
                Painter.this = painter0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                Painter.this.d(drawScope0);
            }
        };
    }

    public boolean a(float f) {
        return false;
    }

    public boolean b(d0 d00) {
        return false;
    }

    public void c(LayoutDirection layoutDirection0) {
    }

    public abstract void d(DrawScope arg1);

    public final void draw-x_KDEd0(DrawScope drawScope0, long v, float f, d0 d00) {
        Q0 q04;
        T t0;
        O.l l0;
        if(Float.compare(this.e, f) != 0) {
            if(!this.a(f)) {
                if(f == 1.0f) {
                    Q0 q00 = this.b;
                    if(q00 != null) {
                        ((o)q00).setAlpha(1.0f);
                    }
                    this.c = false;
                }
                else {
                    Q0 q01 = this.b;
                    if(q01 == null) {
                        q01 = q.Paint();
                        this.b = q01;
                    }
                    ((o)q01).setAlpha(f);
                    this.c = true;
                }
            }
            this.e = f;
        }
        if(!A.areEqual(this.d, d00)) {
            if(!this.b(d00)) {
                if(d00 == null) {
                    Q0 q02 = this.b;
                    if(q02 != null) {
                        ((o)q02).setColorFilter(null);
                    }
                    this.c = false;
                }
                else {
                    Q0 q03 = this.b;
                    if(q03 == null) {
                        q03 = q.Paint();
                        this.b = q03;
                    }
                    ((o)q03).setColorFilter(d00);
                    this.c = true;
                }
            }
            this.d = d00;
        }
        LayoutDirection layoutDirection0 = drawScope0.getLayoutDirection();
        if(this.f != layoutDirection0) {
            this.c(layoutDirection0);
            this.f = layoutDirection0;
        }
        float f1 = r.getWidth-impl(drawScope0.getSize-NH-jbRc()) - r.getWidth-impl(v);
        float f2 = r.getHeight-impl(drawScope0.getSize-NH-jbRc()) - r.getHeight-impl(v);
        ((d)((b)drawScope0.getDrawContext()).getTransform()).inset(0.0f, 0.0f, f1, f2);
        if(Float.compare(f, 0.0f) > 0) {
            try {
                if(r.getWidth-impl(v) > 0.0f && r.getHeight-impl(v) > 0.0f) {
                    if(this.c) {
                        long v1 = s.Size(r.getWidth-impl(v), r.getHeight-impl(v));
                        l0 = m.Rect-tz77jQw(i.Companion.getZero-F1C5BW0(), v1);
                        t0 = ((b)drawScope0.getDrawContext()).getCanvas();
                        q04 = this.b;
                        if(q04 == null) {
                            q04 = q.Paint();
                            this.b = q04;
                        }
                        goto label_47;
                    }
                    else {
                        goto label_55;
                    }
                }
                goto label_60;
            }
            catch(Throwable throwable0) {
                ((d)((b)drawScope0.getDrawContext()).getTransform()).inset(-0.0f, -0.0f, -f1, -f2);
                throw throwable0;
            }
            try {
            label_47:
                t0.saveLayer(l0, q04);
                this.d(drawScope0);
                goto label_53;
            }
            catch(Throwable throwable1) {
                try {
                    t0.restore();
                    throw throwable1;
                label_53:
                    t0.restore();
                    goto label_60;
                label_55:
                    this.d(drawScope0);
                    goto label_60;
                }
                catch(Throwable throwable0) {
                }
            }
            ((d)((b)drawScope0.getDrawContext()).getTransform()).inset(-0.0f, -0.0f, -f1, -f2);
            throw throwable0;
        }
    label_60:
        ((d)((b)drawScope0.getDrawContext()).getTransform()).inset(-0.0f, -0.0f, -f1, -f2);
    }

    public static void draw-x_KDEd0$default(Painter painter0, DrawScope drawScope0, long v, float f, d0 d00, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw-x_KDEd0");
        }
        if((v1 & 2) != 0) {
            f = 1.0f;
        }
        if((v1 & 4) != 0) {
            d00 = null;
        }
        painter0.draw-x_KDEd0(drawScope0, v, f, d00);
    }

    public abstract long getIntrinsicSize-NH-jbRc();
}

