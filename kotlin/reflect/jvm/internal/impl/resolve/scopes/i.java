package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import B.e;
import androidx.compose.ui.contentcapture.a;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public static final i ALL;
    public static final i CALLABLES;
    public static final i CLASSIFIERS;
    public static final h Companion;
    public static final i FUNCTIONS;
    public static final i NON_SINGLETON_CLASSIFIERS;
    public static final i PACKAGES;
    public static final i SINGLETON_CLASSIFIERS;
    public static final i TYPE_ALIASES;
    public static final i VALUES;
    public static final i VARIABLES;
    public final List a;
    public final int b;
    public static int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final ArrayList l;
    public static final ArrayList m;

    static {
        g g1;
        g g0;
        h h0 = new h(null);
        i.Companion = h0;
        i.c = 1;
        int v = h.access$nextMask(h0);
        i.d = v;
        int v1 = h.access$nextMask(h0);
        i.e = v1;
        int v2 = h.access$nextMask(h0);
        i.f = v2;
        int v3 = h.access$nextMask(h0);
        i.g = v3;
        int v4 = h.access$nextMask(h0);
        i.h = v4;
        int v5 = h.access$nextMask(h0);
        i.i = v5;
        int v6 = h.access$nextMask(h0);
        i.j = v6 - 1;
        int v7 = v | v1 | v2;
        i.k = v7;
        i.ALL = new i(v6 - 1, null, 2, null);
        i.CALLABLES = new i(v4 | v5, null, 2, null);
        i.NON_SINGLETON_CLASSIFIERS = new i(v, null, 2, null);
        i.SINGLETON_CLASSIFIERS = new i(v1, null, 2, null);
        i.TYPE_ALIASES = new i(v2, null, 2, null);
        i.CLASSIFIERS = new i(v7, null, 2, null);
        i.PACKAGES = new i(v3, null, 2, null);
        i.FUNCTIONS = new i(v4, null, 2, null);
        i.VARIABLES = new i(v5, null, 2, null);
        i.VALUES = new i(v1 | v4 | v5, null, 2, null);
        Class class0 = i.class;
        Field[] arr_field = class0.getFields();
        A.checkNotNullExpressionValue(arr_field, "T::class.java.fields");
        ArrayList arrayList0 = new ArrayList();
        for(int v9 = 0; v9 < arr_field.length; ++v9) {
            Field field0 = arr_field[v9];
            if(Modifier.isStatic(field0.getModifiers())) {
                arrayList0.add(field0);
            }
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: arrayList0) {
            Field field1 = (Field)object0;
            Object object1 = field1.get(null);
            i i0 = object1 instanceof i ? ((i)object1) : null;
            if(i0 == null) {
                g0 = null;
            }
            else {
                String s = field1.getName();
                A.checkNotNullExpressionValue(s, "field.name");
                g0 = new g(i0.b, s);
            }
            if(g0 != null) {
                arrayList1.add(g0);
            }
        }
        i.l = arrayList1;
        Field[] arr_field1 = class0.getFields();
        A.checkNotNullExpressionValue(arr_field1, "T::class.java.fields");
        ArrayList arrayList2 = new ArrayList();
        for(int v8 = 0; v8 < arr_field1.length; ++v8) {
            Field field2 = arr_field1[v8];
            if(Modifier.isStatic(field2.getModifiers())) {
                arrayList2.add(field2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for(Object object2: arrayList2) {
            if(A.areEqual(((Field)object2).getType(), Integer.TYPE)) {
                arrayList3.add(object2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for(Object object3: arrayList3) {
            Field field3 = (Field)object3;
            Object object4 = field3.get(null);
            A.checkNotNull(object4, "null cannot be cast to non-null type kotlin.Int");
            int v10 = (int)(((Integer)object4));
            if(v10 == (-v10 & v10)) {
                String s1 = field3.getName();
                A.checkNotNullExpressionValue(s1, "field.name");
                g1 = new g(v10, s1);
            }
            else {
                g1 = null;
            }
            if(g1 != null) {
                arrayList4.add(g1);
            }
        }
        i.m = arrayList4;
    }

    public i(int v, List list0) {
        A.checkNotNullParameter(list0, "excludes");
        super();
        this.a = list0;
        for(Object object0: list0) {
            v &= ~((f)object0).getFullyExcludedDescriptorKinds();
        }
        this.b = v;
    }

    public i(int v, List list0, int v1, s s0) {
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(v, list0);
    }

    public final boolean acceptsKinds(int v) {
        return (v & this.b) != 0;
    }

    public static final int access$getALL_KINDS_MASK$cp() {
        return i.j;
    }

    public static final int access$getCLASSIFIERS_MASK$cp() {
        return i.k;
    }

    public static final int access$getFUNCTIONS_MASK$cp() {
        return i.h;
    }

    public static final int access$getNON_SINGLETON_CLASSIFIERS_MASK$cp() {
        return i.d;
    }

    public static final int access$getNextMaskValue$cp() {
        return i.c;
    }

    public static final int access$getPACKAGES_MASK$cp() {
        return i.g;
    }

    public static final int access$getSINGLETON_CLASSIFIERS_MASK$cp() {
        return i.e;
    }

    public static final int access$getTYPE_ALIASES_MASK$cp() {
        return i.f;
    }

    public static final int access$getVARIABLES_MASK$cp() {
        return i.i;
    }

    public static final void access$setNextMaskValue$cp(int v) {
        i.c = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(i.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        return A.areEqual(this.a, ((i)object0).a) ? this.b == ((i)object0).b : false;
    }

    public final List getExcludes() {
        return this.a;
    }

    public final int getKindMask() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() * 0x1F + this.b;
    }

    public final i restrictedToKindsOrNull(int v) {
        int v1 = v & this.b;
        return v1 == 0 ? null : new i(v1, this.a);
    }

    @Override
    public String toString() {
        Object object0 = null;
        for(Object object1: i.l) {
            if(((g)object1).getMask() == this.b) {
                object0 = object1;
                break;
            }
        }
        String s = ((g)object0) == null ? null : ((g)object0).getName();
        if(s == null) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object2: i.m) {
                g g0 = (g)object2;
                String s1 = this.acceptsKinds(g0.getMask()) ? g0.getName() : null;
                if(s1 != null) {
                    arrayList0.add(s1);
                }
            }
            s = s0.joinToString$default(arrayList0, " | ", null, null, 0, null, null, 62, null);
        }
        return a.u(e.y("DescriptorKindFilter(", s, ", "), this.a, ')');
    }
}

