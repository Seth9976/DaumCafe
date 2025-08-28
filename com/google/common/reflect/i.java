package com.google.common.reflect;

import com.google.common.base.j0;
import com.google.common.base.z;
import com.google.common.collect.T4;
import com.google.common.collect.j2;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

public final class i extends x {
    public final int b;
    public final Object c;

    public i() {
        this.b = 0;
        super();
        this.c = T4.newHashMap();
    }

    public i(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // com.google.common.reflect.x
    public void a(Class class0) {
        switch(this.b) {
            case 0: {
                this.visit(new Type[]{class0.getGenericSuperclass()});
                this.visit(class0.getGenericInterfaces());
                return;
            }
            case 2: {
                ((j2)this.c).add(class0);
            }
        }
    }

    @Override  // com.google.common.reflect.x
    public void b(GenericArrayType genericArrayType0) {
        switch(this.b) {
            case 1: {
                this.visit(new Type[]{genericArrayType0.getGenericComponentType()});
                return;
            }
            case 2: {
                Class class0 = Array.newInstance(TypeToken.of(genericArrayType0.getGenericComponentType()).getRawType(), 0).getClass();
                ((j2)this.c).add(class0);
            }
        }
    }

    @Override  // com.google.common.reflect.x
    public final void c(ParameterizedType parameterizedType0) {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                Class class0 = (Class)parameterizedType0.getRawType();
                TypeVariable[] arr_typeVariable = class0.getTypeParameters();
                Type[] arr_type = parameterizedType0.getActualTypeArguments();
                j0.checkState(arr_typeVariable.length == arr_type.length);
                int v = 0;
                while(v < arr_typeVariable.length) {
                    l l0 = new l(arr_typeVariable[v]);
                    Type type0 = arr_type[v];
                    if(!((HashMap)object0).containsKey(l0)) {
                        Type type1 = type0;
                        while(true) {
                            l l1 = null;
                            if(type1 != null) {
                                if((type1 instanceof TypeVariable ? l0.a(((TypeVariable)type1)) : false)) {
                                    while(type0 != null) {
                                        type0 = (Type)((HashMap)object0).remove((type0 instanceof TypeVariable ? new l(((TypeVariable)type0)) : null));
                                    }
                                    break;
                                }
                                else {
                                    if(type1 instanceof TypeVariable) {
                                        l1 = new l(((TypeVariable)type1));
                                    }
                                    type1 = (Type)((HashMap)object0).get(l1);
                                    continue;
                                }
                            }
                            ((HashMap)object0).put(l0, type0);
                            break;
                        }
                    }
                    ++v;
                }
                this.visit(new Type[]{class0});
                this.visit(new Type[]{parameterizedType0.getOwnerType()});
                return;
            }
            case 1: {
                this.visit(parameterizedType0.getActualTypeArguments());
                this.visit(new Type[]{parameterizedType0.getOwnerType()});
                return;
            }
            default: {
                ((j2)object0).add(((Class)parameterizedType0.getRawType()));
            }
        }
    }

    @Override  // com.google.common.reflect.x
    public final void d(TypeVariable typeVariable0) {
        switch(this.b) {
            case 0: {
                this.visit(typeVariable0.getBounds());
                return;
            }
            case 1: {
                String s = String.valueOf(((TypeToken)this.c).runtimeType);
                throw new IllegalArgumentException(z.k(s.length() + 58, s, "contains a type variable and is not safe for the operation"));
            }
            default: {
                this.visit(typeVariable0.getBounds());
            }
        }
    }

    @Override  // com.google.common.reflect.x
    public final void e(WildcardType wildcardType0) {
        switch(this.b) {
            case 0: {
                this.visit(wildcardType0.getUpperBounds());
                return;
            }
            case 1: {
                this.visit(wildcardType0.getLowerBounds());
                this.visit(wildcardType0.getUpperBounds());
                return;
            }
            default: {
                this.visit(wildcardType0.getUpperBounds());
            }
        }
    }
}

