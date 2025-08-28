package com.google.common.reflect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import com.google.common.base.z;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

public final class h extends x {
    public final HashMap b;
    public final Type c;

    public h(HashMap hashMap0, Type type0) {
        this.b = hashMap0;
        this.c = type0;
        super();
    }

    @Override  // com.google.common.reflect.x
    public final void a(Class class0) {
        Type type0 = this.c;
        if(type0 instanceof WildcardType) {
            return;
        }
        String s = String.valueOf(class0);
        String s1 = String.valueOf(type0);
        throw new IllegalArgumentException(a.n("No type mapping from ", s1.length() + (s.length() + 25), s, " to ", s1));
    }

    @Override  // com.google.common.reflect.x
    public final void b(GenericArrayType genericArrayType0) {
        Type type0 = this.c;
        if(type0 instanceof WildcardType) {
            return;
        }
        Type type1 = F.c(type0);
        j0.checkArgument(type1 != null, "%s is not an array type.", type0);
        Type type2 = genericArrayType0.getGenericComponentType();
        o.a(this.b, type2, type1);
    }

    @Override  // com.google.common.reflect.x
    public final void c(ParameterizedType parameterizedType0) {
        Object object0;
        Type type0 = this.c;
        if(type0 instanceof WildcardType) {
            return;
        }
        try {
            object0 = ParameterizedType.class.cast(type0);
        }
        catch(ClassCastException unused_ex) {
            String s = String.valueOf(type0);
            throw new IllegalArgumentException(z.k(s.length() + 27, s, " is not a ParameterizedType"));
        }
        Type type1 = parameterizedType0.getOwnerType();
        HashMap hashMap0 = this.b;
        if(type1 != null && ((ParameterizedType)object0).getOwnerType() != null) {
            o.a(hashMap0, parameterizedType0.getOwnerType(), ((ParameterizedType)object0).getOwnerType());
        }
        j0.checkArgument(parameterizedType0.getRawType().equals(((ParameterizedType)object0).getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType0, type0);
        Type[] arr_type = parameterizedType0.getActualTypeArguments();
        Type[] arr_type1 = ((ParameterizedType)object0).getActualTypeArguments();
        j0.checkArgument(arr_type.length == arr_type1.length, "%s not compatible with %s", parameterizedType0, ((ParameterizedType)object0));
        for(int v = 0; v < arr_type.length; ++v) {
            o.a(hashMap0, arr_type[v], arr_type1[v]);
        }
    }

    @Override  // com.google.common.reflect.x
    public final void d(TypeVariable typeVariable0) {
        l l0 = new l(typeVariable0);
        this.b.put(l0, this.c);
    }

    @Override  // com.google.common.reflect.x
    public final void e(WildcardType wildcardType0) {
        HashMap hashMap0;
        Type type0 = this.c;
        if(!(type0 instanceof WildcardType)) {
            return;
        }
        Type[] arr_type = wildcardType0.getUpperBounds();
        Type[] arr_type1 = ((WildcardType)type0).getUpperBounds();
        Type[] arr_type2 = wildcardType0.getLowerBounds();
        Type[] arr_type3 = ((WildcardType)type0).getLowerBounds();
        j0.checkArgument(arr_type.length == arr_type1.length && arr_type2.length == arr_type3.length, "Incompatible type: %s vs. %s", wildcardType0, type0);
        for(int v1 = 0; true; ++v1) {
            hashMap0 = this.b;
            if(v1 >= arr_type.length) {
                break;
            }
            o.a(hashMap0, arr_type[v1], arr_type1[v1]);
        }
        for(int v = 0; v < arr_type2.length; ++v) {
            o.a(hashMap0, arr_type2[v], arr_type3[v]);
        }
    }
}

