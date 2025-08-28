package i8;

import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.E;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w;
import kotlin.reflect.jvm.internal.impl.name.d;

public abstract class p {
    public static final boolean isObjectMethodInInterface(q q0) {
        A.checkNotNullParameter(q0, "<this>");
        if(((ReflectJavaClass)((v)q0).getContainingClass()).isInterface() && ((v)q0) instanceof r) {
            switch(((v)(((r)(((v)q0))))).getName().asString()) {
                case "equals": {
                    B b0 = (B)s0.singleOrNull(((w)(((r)(((v)q0))))).getValueParameters());
                    j j0 = null;
                    x x0 = b0 == null ? null : ((E)b0).getType();
                    if(x0 instanceof j) {
                        j0 = (j)x0;
                    }
                    if(j0 != null) {
                        i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p)j0).getClassifier();
                        if(i0 instanceof g) {
                            d d0 = ((ReflectJavaClass)(((g)i0))).getFqName();
                            return d0 != null && A.areEqual(d0.asString(), "java.lang.Object");
                        }
                    }
                    return false;
                }
                case "hashCode": 
                case "toString": {
                    return ((w)(((r)(((v)q0))))).getValueParameters().isEmpty();
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }
}

