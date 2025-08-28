package com.google.common.reflect;

import com.google.common.collect.ImmutableMap;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

public class k {
    public final ImmutableMap a;

    public k() {
        super();
        this.a = ImmutableMap.of();
    }

    public k(ImmutableMap immutableMap0) {
        super();
        this.a = immutableMap0;
    }

    public Type resolveInternal(TypeVariable typeVariable0, k k0) {
        l l0 = new l(typeVariable0);
        Type type0 = (Type)this.a.get(l0);
        if(type0 == null) {
            Type[] arr_type = typeVariable0.getBounds();
            if(arr_type.length == 0) {
                return typeVariable0;
            }
            Type[] arr_type1 = new o(k0).b(arr_type);
            return !B.a || !Arrays.equals(arr_type, arr_type1) ? F.e(typeVariable0.getGenericDeclaration(), typeVariable0.getName(), arr_type1) : typeVariable0;
        }
        return new o(k0).resolveType(type0);
    }
}

