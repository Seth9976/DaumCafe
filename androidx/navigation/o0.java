package androidx.navigation;

import B.e;
import java.io.Serializable;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class o0 extends s0 {
    public final Class c;

    public o0(Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(false, class0);
        if(!class0.isEnum()) {
            throw new IllegalArgumentException((class0 + " is not an Enum type.").toString());
        }
        this.c = class0;
    }

    @Override  // androidx.navigation.s0
    public String getName() {
        String s = this.c.getName();
        A.checkNotNullExpressionValue(s, "type.name");
        return s;
    }

    @Override  // androidx.navigation.s0
    public Serializable parseValue(String s) {
        return this.parseValue(s);
    }

    public Enum parseValue(String s) {
        Object object0;
        A.checkNotNullParameter(s, "value");
        Class class0 = this.c;
        Object[] arr_object = class0.getEnumConstants();
        A.checkNotNullExpressionValue(arr_object, "type.enumConstants");
        for(int v = 0; true; ++v) {
            object0 = null;
            if(v >= arr_object.length) {
                break;
            }
            Object object1 = arr_object[v];
            if(N.equals(((Enum)object1).name(), s, true)) {
                object0 = object1;
                break;
            }
        }
        if(((Enum)object0) != null) {
            return (Enum)object0;
        }
        StringBuilder stringBuilder0 = e.y("Enum value ", s, " not found for type ");
        stringBuilder0.append(class0.getName());
        stringBuilder0.append('.');
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    @Override  // androidx.navigation.s0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }
}

