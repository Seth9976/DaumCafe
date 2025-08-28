package kotlin.reflect.jvm.internal.impl.builtins;

import U7.a;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class j implements a {
    public final n b;

    public j(n n0) {
        super();
        this.b = n0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public m invoke() {
        EnumMap enumMap0 = new EnumMap(PrimitiveType.class);
        HashMap hashMap0 = new HashMap();
        HashMap hashMap1 = new HashMap();
        PrimitiveType[] arr_primitiveType = PrimitiveType.values();
        int v = 0;
        while(v < arr_primitiveType.length) {
            PrimitiveType primitiveType0 = arr_primitiveType[v];
            String s = primitiveType0.getTypeName().asString();
            n n0 = this.b;
            if(s != null) {
                T t0 = n0.e(s).getDefaultType();
                if(t0 != null) {
                    String s1 = primitiveType0.getArrayTypeName().asString();
                    if(s1 != null) {
                        T t1 = n0.e(s1).getDefaultType();
                        if(t1 != null) {
                            enumMap0.put(primitiveType0, t1);
                            hashMap0.put(t0, t1);
                            hashMap1.put(t1, t0);
                            ++v;
                            continue;
                        }
                        n.a(0x2F);
                        throw null;
                    }
                    n.a(46);
                    throw null;
                }
                n.a(0x2F);
                throw null;
            }
            n0.getClass();
            n.a(46);
            throw null;
        }
        return new m(enumMap0, hashMap0, hashMap1);
    }
}

