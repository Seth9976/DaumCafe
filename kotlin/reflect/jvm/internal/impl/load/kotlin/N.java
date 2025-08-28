package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.h;
import kotlin.reflect.jvm.internal.impl.resolve.constants.v;
import kotlin.reflect.jvm.internal.impl.resolve.constants.x;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.utils.a;

public final class n extends m {
    public final HashMap b;
    public final o c;
    public final f d;
    public final c e;
    public final List f;
    public final o0 g;

    public n(o o0, f f0, c c0, List list0, o0 o00) {
        this.c = o0;
        this.d = f0;
        this.e = c0;
        this.f = list0;
        this.g = o00;
        super(o0);
        this.b = new HashMap();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.m
    public void visitArrayValue(i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "elements");
        if(i0 == null) {
            return;
        }
        z0 z00 = kotlin.reflect.jvm.internal.impl.load.java.components.c.getAnnotationParameterByName(i0, this.d);
        if(z00 != null) {
            List list0 = a.compact(arrayList0);
            L l0 = ((j0)z00).getType();
            A.checkNotNullExpressionValue(l0, "parameter.type");
            b b0 = h.INSTANCE.createArrayValue(list0, l0);
            this.b.put(i0, b0);
            return;
        }
        if(this.c.e(this.e) && A.areEqual(i0.asString(), "value")) {
            ArrayList arrayList1 = new ArrayList();
            for(Object object0: arrayList0) {
                if(object0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.a) {
                    arrayList1.add(object0);
                }
            }
            Collection collection0 = this.f;
            for(Object object1: arrayList1) {
                collection0.add(((d)((kotlin.reflect.jvm.internal.impl.resolve.constants.a)object1).getValue()));
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.m
    public void visitConstantValue(i i0, g g0) {
        A.checkNotNullParameter(g0, "value");
        if(i0 != null) {
            this.b.put(i0, g0);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.m
    public void visitEnd() {
        HashMap hashMap0 = this.b;
        o o0 = this.c;
        o0.getClass();
        c c0 = this.e;
        A.checkNotNullParameter(c0, "annotationClassId");
        A.checkNotNullParameter(hashMap0, "arguments");
        boolean z = false;
        if(A.areEqual(c0, a8.b.INSTANCE.getJAVA_LANG_ANNOTATION_REPEATABLE())) {
            Object object0 = hashMap0.get(i.identifier("value"));
            v v0 = null;
            x x0 = object0 instanceof x ? ((x)object0) : null;
            if(x0 != null) {
                Object object1 = x0.getValue();
                if(object1 instanceof v) {
                    v0 = (v)object1;
                }
                if(v0 != null) {
                    z = o0.e(v0.getClassId());
                }
            }
        }
        if(z) {
            return;
        }
        if(o0.e(c0)) {
            return;
        }
        e e0 = new e(this.d.getDefaultType(), hashMap0, this.g);
        this.f.add(e0);
    }
}

