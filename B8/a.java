package b8;

import c8.c;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.T0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.text.N;
import kotlin.text.T;

public final class a implements c {
    public final E a;
    public final U b;

    public a(E e0, U u0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "module");
        super();
        this.a = e0;
        this.b = u0;
    }

    @Override  // c8.c
    public f createClass(kotlin.reflect.jvm.internal.impl.name.c c0) {
        A.checkNotNullParameter(c0, "classId");
        if(!c0.isLocal() && !c0.isNestedClass()) {
            String s = c0.getRelativeClassName().asString();
            A.checkNotNullExpressionValue(s, "classId.relativeClassName.asString()");
            if(!T.contains$default(s, "Function", false, 2, null)) {
                return null;
            }
            d d0 = c0.getPackageFqName();
            A.checkNotNullExpressionValue(d0, "classId.packageFqName");
            b8.f f0 = FunctionClassKind.Companion.parseClassName(s, d0);
            if(f0 == null) {
                return null;
            }
            FunctionClassKind functionClassKind0 = f0.component1();
            int v = f0.component2();
            Iterable iterable0 = ((LazyPackageViewDescriptorImpl)this.b.getPackage(d0)).getFragments();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: iterable0) {
                if(object0 instanceof kotlin.reflect.jvm.internal.impl.builtins.c) {
                    arrayList0.add(object0);
                }
            }
            ArrayList arrayList1 = new ArrayList();
            Iterator iterator1 = arrayList0.iterator();
            while(iterator1.hasNext()) {
                iterator1.next();
            }
            z.y(s0.firstOrNull(arrayList1));
            kotlin.reflect.jvm.internal.impl.builtins.c c1 = (kotlin.reflect.jvm.internal.impl.builtins.c)s0.first(arrayList0);
            return new e(this.a, c1, functionClassKind0, v);
        }
        return null;
    }

    @Override  // c8.c
    public Collection getAllContributedClassesIfPossible(d d0) {
        A.checkNotNullParameter(d0, "packageFqName");
        return T0.emptySet();
    }

    @Override  // c8.c
    public boolean shouldCreateClass(d d0, i i0) {
        A.checkNotNullParameter(d0, "packageFqName");
        A.checkNotNullParameter(i0, "name");
        String s = i0.asString();
        A.checkNotNullExpressionValue(s, "name.asString()");
        return (N.startsWith$default(s, "Function", false, 2, null) || N.startsWith$default(s, "KFunction", false, 2, null) || N.startsWith$default(s, "SuspendFunction", false, 2, null) || N.startsWith$default(s, "KSuspendFunction", false, 2, null)) && FunctionClassKind.Companion.parseClassName(s, d0) != null;
    }
}

