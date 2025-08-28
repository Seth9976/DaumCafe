package kotlin.jvm.internal;

import U7.a;
import U7.b;
import U7.c;
import U7.d;
import U7.e;
import U7.g;
import U7.h;
import U7.i;
import U7.j;
import U7.k;
import U7.l;
import U7.m;
import U7.n;
import U7.o;
import U7.p;
import U7.q;
import U7.r;
import U7.s;
import U7.t;
import U7.u;
import U7.v;
import U7.w;
import java.io.Serializable;
import kotlin.f;

@Deprecated
@f
public abstract class FunctionImpl implements a, b, c, d, e, U7.f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, Serializable, kotlin.h {
    public FunctionImpl() {
        super();
    }

    private void checkArity(int v) {
        if(this.getArity() != v) {
            this.throwWrongArity(v);
        }
    }

    public abstract int getArity();

    @Override  // U7.a
    public Object invoke() {
        this.checkArity(0);
        return this.invokeVararg(new Object[0]);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.checkArity(1);
        return this.invokeVararg(new Object[]{object0});
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.checkArity(2);
        return this.invokeVararg(new Object[]{object0, object1});
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.checkArity(3);
        return this.invokeVararg(new Object[]{object0, object1, object2});
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.checkArity(4);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3});
    }

    @Override  // U7.s
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
        this.checkArity(5);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4});
    }

    @Override  // U7.t
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        this.checkArity(6);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5});
    }

    @Override  // U7.u
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
        this.checkArity(7);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6});
    }

    @Override  // U7.v
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        this.checkArity(8);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7});
    }

    @Override  // U7.w
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
        this.checkArity(9);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8});
    }

    @Override  // U7.b
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        this.checkArity(10);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9});
    }

    @Override  // U7.c
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10) {
        this.checkArity(11);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10});
    }

    @Override  // U7.d
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11) {
        this.checkArity(12);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11});
    }

    @Override  // U7.e
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12) {
        this.checkArity(13);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12});
    }

    @Override  // U7.f
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13) {
        this.checkArity(14);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13});
    }

    @Override  // U7.g
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14) {
        this.checkArity(15);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14});
    }

    @Override  // U7.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15) {
        this.checkArity(16);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15});
    }

    @Override  // U7.i
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16) {
        this.checkArity(17);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16});
    }

    @Override  // U7.j
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17) {
        this.checkArity(18);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17});
    }

    @Override  // U7.k
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18) {
        this.checkArity(19);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18});
    }

    @Override  // U7.m
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19) {
        this.checkArity(20);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19});
    }

    @Override  // U7.n
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19, Object object20) {
        this.checkArity(21);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19, object20});
    }

    @Override  // U7.o
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19, Object object20, Object object21) {
        this.checkArity(22);
        return this.invokeVararg(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19, object20, object21});
    }

    public Object invokeVararg(Object[] arr_object) {
        throw new UnsupportedOperationException();
    }

    private void throwWrongArity(int v) {
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "Wrong function arity, expected: ", ", actual: ");
        stringBuilder0.append(this.getArity());
        throw new IllegalStateException(stringBuilder0.toString());
    }
}

