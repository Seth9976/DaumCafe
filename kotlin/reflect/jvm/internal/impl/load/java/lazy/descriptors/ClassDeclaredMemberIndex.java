package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import Z7.B;
import i8.g;
import i8.n;
import i8.p;
import i8.r;
import i8.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.F0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public final class ClassDeclaredMemberIndex implements b {
    public final g a;
    public final l b;
    public final l c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public ClassDeclaredMemberIndex(g g0, l l0) {
        A.checkNotNullParameter(g0, "jClass");
        A.checkNotNullParameter(l0, "memberFilter");
        super();
        this.a = g0;
        this.b = l0;
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.ClassDeclaredMemberIndex.methodFilter.1 classDeclaredMemberIndex$methodFilter$10 = new l() {
            {
                ClassDeclaredMemberIndex.this = classDeclaredMemberIndex0;
                super(1);
            }

            public final Boolean invoke(r r0) {
                A.checkNotNullParameter(r0, "m");
                return !((Boolean)ClassDeclaredMemberIndex.access$getMemberFilter$p(ClassDeclaredMemberIndex.this).invoke(r0)).booleanValue() || p.isObjectMethodInInterface(r0) ? false : true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((r)object0));
            }
        };
        this.c = classDeclaredMemberIndex$methodFilter$10;
        t t0 = SequencesKt___SequencesKt.filter(s0.asSequence(((ReflectJavaClass)g0).getMethods()), classDeclaredMemberIndex$methodFilter$10);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: t0) {
            i i0 = ((v)(((r)object0))).getName();
            Object object1 = linkedHashMap0.get(i0);
            if(object1 == null) {
                object1 = new ArrayList();
                linkedHashMap0.put(i0, object1);
            }
            ((List)object1).add(object0);
        }
        this.d = linkedHashMap0;
        t t1 = SequencesKt___SequencesKt.filter(s0.asSequence(((ReflectJavaClass)this.a).getFields()), this.b);
        LinkedHashMap linkedHashMap1 = new LinkedHashMap();
        for(Object object2: t1) {
            linkedHashMap1.put(((v)(((n)object2))).getName(), object2);
        }
        this.e = linkedHashMap1;
        Iterable iterable0 = ((ReflectJavaClass)this.a).getRecordComponents();
        l l1 = this.b;
        ArrayList arrayList0 = new ArrayList();
        for(Object object3: iterable0) {
            if(((Boolean)l1.invoke(object3)).booleanValue()) {
                arrayList0.add(object3);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(arrayList0, 10)), 16));
        for(Object object4: arrayList0) {
            linkedHashMap2.put(((v)(((w)object4))).getName(), object4);
        }
        this.f = linkedHashMap2;
    }

    public static final l access$getMemberFilter$p(ClassDeclaredMemberIndex classDeclaredMemberIndex0) {
        return classDeclaredMemberIndex0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public n findFieldByName(i i0) {
        A.checkNotNullParameter(i0, "name");
        return (n)this.e.get(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Collection findMethodsByName(i i0) {
        A.checkNotNullParameter(i0, "name");
        List list0 = (List)this.d.get(i0);
        return list0 == null ? h0.emptyList() : list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public w findRecordComponentByName(i i0) {
        A.checkNotNullParameter(i0, "name");
        return (w)this.f.get(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Set getFieldNames() {
        t t0 = SequencesKt___SequencesKt.filter(s0.asSequence(((ReflectJavaClass)this.a).getFields()), this.b);
        Set set0 = new LinkedHashSet();
        for(Object object0: t0) {
            set0.add(((v)(((n)object0))).getName());
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Set getMethodNames() {
        t t0 = SequencesKt___SequencesKt.filter(s0.asSequence(((ReflectJavaClass)this.a).getMethods()), this.c);
        Set set0 = new LinkedHashSet();
        for(Object object0: t0) {
            set0.add(((v)(((r)object0))).getName());
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Set getRecordComponentNames() {
        return this.f.keySet();
    }
}

