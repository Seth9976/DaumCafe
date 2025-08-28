package net.daum.android.cafe.activity.cafe.home;

import U7.l;
import U7.p;
import U7.q;
import Vc.m0;
import android.content.Context;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Ref.ObjectRef;
import ld.e;

public final class m implements l {
    public final n b;
    public final Ref.ObjectRef c;
    public final Ref.ObjectRef d;
    public final int e;
    public final p f;
    public final List g;
    public final r h;
    public final Context i;
    public final l j;
    public final q k;

    public m(n n0, Ref.ObjectRef ref$ObjectRef0, Ref.ObjectRef ref$ObjectRef1, int v, p p0, List list0, r r0, Context context0, l l0, q q0) {
        super();
        this.b = n0;
        this.c = ref$ObjectRef0;
        this.d = ref$ObjectRef1;
        this.e = v;
        this.f = p0;
        this.g = list0;
        this.h = r0;
        this.i = context0;
        this.j = l0;
        this.k = q0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Ref.ObjectRef ref$ObjectRef0 = this.c;
        Ref.ObjectRef ref$ObjectRef1 = this.d;
        switch(o.$EnumSwitchMapping$0[this.b.getType().ordinal()]) {
            case 1: {
                ref$ObjectRef0.element = (String)object0;
                break;
            }
            case 2: {
                ref$ObjectRef1.element = (String)object0;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        int v = this.e;
        p p0 = this.f;
        if(v < 2) {
            p0.invoke(ref$ObjectRef0.element, ref$ObjectRef1.element);
            return L.INSTANCE;
        }
        Object object1 = this.g.get(1);
        e e0 = new e(2, ((n)object1), ref$ObjectRef0, ref$ObjectRef1, p0);
        m0 m00 = new m0(this.j, 5);
        net.daum.android.cafe.activity.cafe.home.l l0 = new net.daum.android.cafe.activity.cafe.home.l(this.k, v, 1);
        this.h.a(this.i, ((n)object1), e0, m00, l0);
        return L.INSTANCE;
    }
}

