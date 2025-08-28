package n2;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.model.content.PolystarShape.Type;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.util.List;
import o2.a;
import o2.f;
import o2.j;
import q2.e;
import w2.i;

public final class q implements l, o, a {
    public final Path a;
    public final Path b;
    public final PathMeasure c;
    public final float[] d;
    public final String e;
    public final C f;
    public final PolystarShape.Type g;
    public final boolean h;
    public final boolean i;
    public final j j;
    public final f k;
    public final j l;
    public final j m;
    public final j n;
    public final j o;
    public final j p;
    public final c q;
    public boolean r;

    public q(C c0, t2.c c1, s2.j j0) {
        super();
        this.a = new Path();
        this.b = new Path();
        this.c = new PathMeasure();
        this.d = new float[2];
        this.q = new c();
        this.f = c0;
        this.e = j0.getName();
        PolystarShape.Type polystarShape$Type0 = j0.getType();
        this.g = polystarShape$Type0;
        this.h = j0.isHidden();
        this.i = j0.isReversed();
        j j1 = j0.getPoints().createAnimation();
        this.j = j1;
        f f0 = j0.getPosition().createAnimation();
        this.k = f0;
        j j2 = j0.getRotation().createAnimation();
        this.l = j2;
        j j3 = j0.getOuterRadius().createAnimation();
        this.n = j3;
        j j4 = j0.getOuterRoundedness().createAnimation();
        this.p = j4;
        PolystarShape.Type polystarShape$Type1 = PolystarShape.Type.STAR;
        if(polystarShape$Type0 == polystarShape$Type1) {
            this.m = j0.getInnerRadius().createAnimation();
            this.o = j0.getInnerRoundedness().createAnimation();
        }
        else {
            this.m = null;
            this.o = null;
        }
        c1.addAnimation(j1);
        c1.addAnimation(f0);
        c1.addAnimation(j2);
        c1.addAnimation(j3);
        c1.addAnimation(j4);
        if(polystarShape$Type0 == polystarShape$Type1) {
            c1.addAnimation(this.m);
            c1.addAnimation(this.o);
        }
        j1.addUpdateListener(this);
        f0.addUpdateListener(this);
        j2.addUpdateListener(this);
        j3.addUpdateListener(this);
        j4.addUpdateListener(this);
        if(polystarShape$Type0 == polystarShape$Type1) {
            this.m.addUpdateListener(this);
            this.o.addUpdateListener(this);
        }
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.POLYSTAR_POINTS) {
            this.j.setValueCallback(c0);
            return;
        }
        if(object0 == I.POLYSTAR_ROTATION) {
            this.l.setValueCallback(c0);
            return;
        }
        if(object0 == I.POSITION) {
            this.k.setValueCallback(c0);
            return;
        }
        if(object0 == I.POLYSTAR_INNER_RADIUS) {
            j j0 = this.m;
            if(j0 != null) {
                j0.setValueCallback(c0);
                return;
            }
        }
        if(object0 == I.POLYSTAR_OUTER_RADIUS) {
            this.n.setValueCallback(c0);
            return;
        }
        if(object0 == I.POLYSTAR_INNER_ROUNDEDNESS) {
            j j1 = this.o;
            if(j1 != null) {
                j1.setValueCallback(c0);
                return;
            }
        }
        if(object0 == I.POLYSTAR_OUTER_ROUNDEDNESS) {
            this.p.setValueCallback(c0);
        }
    }

    @Override  // n2.o, n2.l
    public String getName() {
        return this.e;
    }

    @Override  // n2.o
    public Path getPath() {
        float f66;
        float f65;
        q q1;
        int v7;
        double f52;
        int v4;
        float f32;
        float f31;
        float f28;
        float f27;
        float f26;
        float f25;
        float f24;
        float f18;
        float f17;
        float f16;
        float f15;
        double f14;
        q q0 = this;
        Path path0 = q0.a;
        if(q0.r) {
            return path0;
        }
        path0.reset();
        if(q0.h) {
            q0.r = true;
            return path0;
        }
        f f0 = q0.k;
        j j0 = q0.n;
        j j1 = q0.p;
        double f1 = 0.0;
        j j2 = q0.l;
        j j3 = q0.j;
        switch(p.a[q0.g.ordinal()]) {
            case 1: {
                int v = 0;
                float f2 = (float)(((Float)j3.getValue()));
                if(j2 != null) {
                    f1 = (double)(((float)(((Float)j2.getValue()))));
                }
                double f3 = Math.toRadians(f1 - 90.0);
                float f4 = (float)(6.283185 / ((double)f2));
                if(q0.i) {
                    f4 *= -1.0f;
                }
                float f5 = f4;
                float f6 = f2 - ((float)(((int)f2)));
                int v1 = Float.compare(f6, 0.0f);
                if(v1 != 0) {
                    f3 += (double)((1.0f - f6) * (f5 / 2.0f));
                }
                float f7 = (float)(((Float)j0.getValue()));
                float f8 = (float)(((Float)q0.m.getValue()));
                float f9 = q0.o == null ? 0.0f : ((float)(((Float)q0.o.getValue()))) / 100.0f;
                float f10 = j1 == null ? 0.0f : ((float)(((Float)j1.getValue()))) / 100.0f;
                if(v1 == 0) {
                    float f19 = (float)(Math.cos(f3) * ((double)f7));
                    float f20 = (float)(((double)f7) * Math.sin(f3));
                    path0.moveTo(f19, f20);
                    f18 = f5 / 2.0f;
                    f14 = f3 + ((double)f18);
                    f17 = f20;
                    f15 = f19;
                    f16 = 0.0f;
                }
                else {
                    float f11 = (f7 - f8) * f6 + f8;
                    float f12 = (float)(Math.cos(f3) * ((double)f11));
                    float f13 = (float)(((double)f11) * Math.sin(f3));
                    path0.moveTo(f12, f13);
                    f14 = f3 + ((double)(f5 * f6 / 2.0f));
                    f15 = f12;
                    f16 = f11;
                    f17 = f13;
                    f18 = f5 / 2.0f;
                }
                double f21 = Math.ceil(f2);
                double f22 = f14;
                int v2 = 0;
                float f23 = f8;
                while(((double)v2) < f21 * 2.0) {
                    int v3 = Float.compare(f16, 0.0f);
                    if(v3 == 0 || ((double)v2) != f21 * 2.0 - 2.0) {
                        f24 = f5;
                        f25 = f18;
                    }
                    else {
                        f24 = f5;
                        f25 = f5 * f6 / 2.0f;
                    }
                    if(v3 == 0 || ((double)v2) != f21 * 2.0 - 1.0) {
                        f26 = f7;
                        f28 = v == 0 ? f23 : f7;
                        f27 = f23;
                    }
                    else {
                        f26 = f7;
                        f27 = f23;
                        f28 = f16;
                    }
                    float f29 = (float)(Math.cos(f22) * ((double)f28));
                    float f30 = (float)(((double)f28) * Math.sin(f22));
                    if(f9 != 0.0f || f10 != 0.0f) {
                        double f33 = (double)(((float)(Math.atan2(f17, f15) - 1.570796)));
                        double f34 = (double)(((float)(Math.atan2(f30, f29) - 1.570796)));
                        float f35 = (v == 0 ? f26 : f27) * (v == 0 ? f10 : f9) * 0.47829f;
                        float f36 = ((float)Math.cos(f33)) * f35;
                        float f37 = f35 * ((float)Math.sin(f33));
                        float f38 = (v == 0 ? f27 : f26) * (v == 0 ? f9 : f10) * 0.47829f;
                        float f39 = ((float)Math.cos(f34)) * f38;
                        float f40 = f38 * ((float)Math.sin(f34));
                        if(v1 != 0) {
                            if(v2 == 0) {
                                f36 *= f6;
                                f37 *= f6;
                            }
                            else if(((double)v2) == f21 * 2.0 - 1.0) {
                                f39 *= f6;
                                f40 *= f6;
                            }
                        }
                        f31 = f27;
                        f32 = f26;
                        v4 = v2;
                        path0.cubicTo(f15 - f36, f17 - f37, f29 + f39, f30 + f40, f29, f30);
                    }
                    else {
                        path0.lineTo(f29, f30);
                        f31 = f27;
                        f32 = f26;
                        v4 = v2;
                    }
                    f22 += (double)f25;
                    v ^= 1;
                    v2 = v4 + 1;
                    f23 = f31;
                    f15 = f29;
                    f17 = f30;
                    f7 = f32;
                    f5 = f24;
                }
                PointF pointF0 = (PointF)f0.getValue();
                path0.offset(pointF0.x, pointF0.y);
                path0.close();
                break;
            }
            case 2: {
                int v5 = (int)Math.floor(((float)(((Float)j3.getValue()))));
                if(j2 != null) {
                    f1 = (double)(((float)(((Float)j2.getValue()))));
                }
                double f41 = Math.toRadians(f1 - 90.0);
                float f42 = (float)(((Float)j1.getValue()));
                float f43 = (float)(((Float)j0.getValue()));
                double f44 = (double)f43;
                float f45 = (float)(Math.cos(f41) * f44);
                float f46 = (float)(Math.sin(f41) * f44);
                path0.moveTo(f45, f46);
                double f47 = (double)(((float)(6.283185 / ((double)v5))));
                double f48 = Math.ceil(v5);
                double f49 = f41 + f47;
                int v6 = 0;
                while(((double)v6) < f48) {
                    float f50 = (float)(Math.cos(f49) * f44);
                    float f51 = (float)(Math.sin(f49) * f44);
                    if(f42 / 100.0f == 0.0f) {
                        v7 = v6;
                        f52 = f44;
                        f65 = f43;
                        q1 = q0;
                        if(((double)v6) == f48 - 1.0) {
                            f66 = f51;
                            goto label_170;
                        }
                        else {
                            f66 = f51;
                            path0.lineTo(f50, f66);
                        }
                    }
                    else {
                        f52 = f44;
                        double f53 = (double)(((float)(Math.atan2(f46, f45) - 1.570796)));
                        v7 = v6;
                        double f54 = (double)(((float)(Math.atan2(f51, f50) - 1.570796)));
                        float f55 = f43 * (f42 / 100.0f) * 0.25f;
                        float f56 = ((float)Math.cos(f53)) * f55;
                        float f57 = ((float)Math.sin(f53)) * f55;
                        float f58 = ((float)Math.cos(f54)) * f55;
                        float f59 = f55 * ((float)Math.sin(f54));
                        if(((double)v6) == f48 - 1.0) {
                            q1 = this;
                            q1.b.reset();
                            q1.b.moveTo(f45, f46);
                            float f60 = f45 - f56;
                            float f61 = f46 - f57;
                            float f62 = f50 + f58;
                            float f63 = f51 + f59;
                            q1.b.cubicTo(f60, f61, f62, f63, f50, f51);
                            q1.c.setPath(q1.b, false);
                            float f64 = q1.c.getLength();
                            q1.c.getPosTan(f64 * 0.9999f, q1.d, null);
                            f65 = f43;
                            path0.cubicTo(f60, f61, f62, f63, q1.d[0], q1.d[1]);
                        }
                        else {
                            q1 = this;
                            f65 = f43;
                            path0.cubicTo(f45 - f56, f46 - f57, f50 + f58, f51 + f59, f50, f51);
                        }
                        f66 = f51;
                    }
                    f49 += f47;
                label_170:
                    f46 = f66;
                    q0 = q1;
                    v6 = v7 + 1;
                    f45 = f50;
                    f44 = f52;
                    f43 = f65;
                }
                PointF pointF1 = (PointF)f0.getValue();
                path0.offset(pointF1.x, pointF1.y);
                path0.close();
            }
        }
        path0.close();
        this.q.apply(path0);
        this.r = true;
        return path0;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.r = false;
        this.f.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.o, n2.l
    public void setContents(List list0, List list1) {
        for(int v = 0; v < list0.size(); ++v) {
            d d0 = (d)list0.get(v);
            if(d0 instanceof x && ((x)d0).d == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                this.q.a.add(((x)d0));
                ((x)d0).a(this);
            }
        }
    }
}

