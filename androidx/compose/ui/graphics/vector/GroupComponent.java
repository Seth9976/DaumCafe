package androidx.compose.ui.graphics.vector;

import B.e;
import U7.l;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.k;
import androidx.compose.ui.graphics.x1;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;

public final class GroupComponent extends F {
    public static final int $stable = 8;
    public float[] b;
    public final ArrayList c;
    public boolean d;
    public long e;
    public List f;
    public boolean g;
    public U0 h;
    public l i;
    public final l j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public GroupComponent() {
        super(null);
        this.c = new ArrayList();
        this.d = true;
        this.e = b0.Companion.getUnspecified-0d7_KjU();
        this.f = K.getEmptyPath();
        this.g = true;
        this.j = new l() {
            {
                GroupComponent.this = groupComponent0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                GroupComponent.access$markTintForVNode(GroupComponent.this, f0);
                l l0 = GroupComponent.this.getInvalidateListener$ui_release();
                if(l0 != null) {
                    l0.invoke(f0);
                }
            }
        };
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    public final void a(long v) {
        if(!this.d) {
            return;
        }
        if(v != 16L) {
            long v1 = this.e;
            if(v1 == 16L) {
                this.e = v;
                return;
            }
            if(!K.rgbEqual--OWjLjI(v1, v)) {
                this.d = false;
                this.e = b0.Companion.getUnspecified-0d7_KjU();
            }
        }
    }

    public static final void access$markTintForVNode(GroupComponent groupComponent0, F f0) {
        groupComponent0.b(f0);
    }

    public final void b(F f0) {
        if(f0 instanceof PathComponent) {
            P p0 = ((PathComponent)f0).getFill();
            if(this.d && p0 != null) {
                if(p0 instanceof x1) {
                    this.a(((x1)p0).getValue-0d7_KjU());
                }
                else {
                    this.d = false;
                    this.e = b0.Companion.getUnspecified-0d7_KjU();
                }
            }
            P p1 = ((PathComponent)f0).getStroke();
            if(this.d && p1 != null) {
                if(p1 instanceof x1) {
                    this.a(((x1)p1).getValue-0d7_KjU());
                    return;
                }
                this.d = false;
                this.e = b0.Companion.getUnspecified-0d7_KjU();
            }
        }
        else if(f0 instanceof GroupComponent) {
            if(((GroupComponent)f0).d && this.d) {
                this.a(((GroupComponent)f0).e);
                return;
            }
            this.d = false;
            this.e = b0.Companion.getUnspecified-0d7_KjU();
        }
    }

    @Override  // androidx.compose.ui.graphics.vector.F
    public void draw(DrawScope drawScope0) {
        int v = 0;
        if(this.s) {
            float[] arr_f = this.b;
            if(arr_f == null) {
                arr_f = I0.constructor-impl$default(null, 1, null);
                this.b = arr_f;
            }
            else {
                I0.reset-impl(arr_f);
            }
            I0.translate-impl$default(arr_f, this.m + this.q, this.n + this.r, 0.0f, 4, null);
            I0.rotateZ-impl(arr_f, this.l);
            I0.scale-impl(arr_f, this.o, this.p, 1.0f);
            I0.translate-impl$default(arr_f, -this.m, -this.n, 0.0f, 4, null);
            this.s = false;
        }
        if(this.g) {
            if(!this.f.isEmpty()) {
                U0 u00 = this.h;
                if(u00 == null) {
                    u00 = B.Path();
                    this.h = u00;
                }
                E.toPath(this.f, u00);
            }
            this.g = false;
        }
        b b0 = (b)drawScope0.getDrawContext();
        long v1 = b0.getSize-NH-jbRc();
        b0.getCanvas().save();
        try {
            k k0 = b0.getTransform();
            float[] arr_f1 = this.b;
            if(arr_f1 != null) {
                ((d)k0).transform-58bKbWc(I0.box-impl(arr_f1).unbox-impl());
            }
            U0 u01 = this.h;
            if(!this.f.isEmpty() && u01 != null) {
                k.clipPath-mtrdD-E$default(k0, u01, 0, 2, null);
            }
            ArrayList arrayList0 = this.c;
            int v2 = arrayList0.size();
            while(true) {
                if(v >= v2) {
                    goto label_40;
                }
                ((F)arrayList0.get(v)).draw(drawScope0);
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        e.A(b0, v1);
        throw throwable0;
    label_40:
        e.A(b0, v1);
    }

    public final List getClipPathData() {
        return this.f;
    }

    @Override  // androidx.compose.ui.graphics.vector.F
    public l getInvalidateListener$ui_release() {
        return this.i;
    }

    public final String getName() {
        return this.k;
    }

    public final int getNumChildren() {
        return this.c.size();
    }

    public final float getPivotX() {
        return this.m;
    }

    public final float getPivotY() {
        return this.n;
    }

    public final float getRotation() {
        return this.l;
    }

    public final float getScaleX() {
        return this.o;
    }

    public final float getScaleY() {
        return this.p;
    }

    public final long getTintColor-0d7_KjU() {
        return this.e;
    }

    public final float getTranslationX() {
        return this.q;
    }

    public final float getTranslationY() {
        return this.r;
    }

    public final void insertAt(int v, F f0) {
        ArrayList arrayList0 = this.c;
        if(v < this.getNumChildren()) {
            arrayList0.set(v, f0);
        }
        else {
            arrayList0.add(f0);
        }
        this.b(f0);
        f0.setInvalidateListener$ui_release(this.j);
        this.invalidate();
    }

    public final boolean isTintable() {
        return this.d;
    }

    public final void move(int v, int v1, int v2) {
        ArrayList arrayList0 = this.c;
        int v3 = 0;
        if(v > v1) {
            while(v3 < v2) {
                F f0 = (F)arrayList0.get(v);
                arrayList0.remove(v);
                arrayList0.add(v1, f0);
                ++v1;
                ++v3;
            }
        }
        else {
            while(v3 < v2) {
                F f1 = (F)arrayList0.get(v);
                arrayList0.remove(v);
                arrayList0.add(v1 - 1, f1);
                ++v3;
            }
        }
        this.invalidate();
    }

    public final void remove(int v, int v1) {
        for(int v2 = 0; v2 < v1; ++v2) {
            ArrayList arrayList0 = this.c;
            if(v < arrayList0.size()) {
                ((F)arrayList0.get(v)).setInvalidateListener$ui_release(null);
                arrayList0.remove(v);
            }
        }
        this.invalidate();
    }

    public final void setClipPathData(List list0) {
        this.f = list0;
        this.g = true;
        this.invalidate();
    }

    @Override  // androidx.compose.ui.graphics.vector.F
    public void setInvalidateListener$ui_release(l l0) {
        this.i = l0;
    }

    public final void setName(String s) {
        this.k = s;
        this.invalidate();
    }

    public final void setPivotX(float f) {
        this.m = f;
        this.s = true;
        this.invalidate();
    }

    public final void setPivotY(float f) {
        this.n = f;
        this.s = true;
        this.invalidate();
    }

    public final void setRotation(float f) {
        this.l = f;
        this.s = true;
        this.invalidate();
    }

    public final void setScaleX(float f) {
        this.o = f;
        this.s = true;
        this.invalidate();
    }

    public final void setScaleY(float f) {
        this.p = f;
        this.s = true;
        this.invalidate();
    }

    public final void setTranslationX(float f) {
        this.q = f;
        this.s = true;
        this.invalidate();
    }

    public final void setTranslationY(float f) {
        this.r = f;
        this.s = true;
        this.invalidate();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VGroup: ");
        stringBuilder0.append(this.k);
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            F f0 = (F)arrayList0.get(v1);
            stringBuilder0.append("\t");
            stringBuilder0.append(f0.toString());
            stringBuilder0.append("\n");
        }
        return stringBuilder0.toString();
    }
}

