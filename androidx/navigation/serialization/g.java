package androidx.navigation.serialization;

import B.e;
import java.io.Serializable;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class g extends k {
    public final Class c;

    public g(Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(class0);
        if(!class0.isEnum()) {
            throw new IllegalArgumentException((class0 + " is not an Enum type.").toString());
        }
        this.c = class0;
    }

    @Override  // androidx.navigation.serialization.k
    public String getName() {
        String s = this.c.getName();
        A.checkNotNullExpressionValue(s, "type.name");
        return s;
    }

    @Override  // androidx.navigation.serialization.k
    public Serializable parseValue(String s) {
        return this.parseValue(s);
    }

    public Enum parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        Enum enum0 = null;
        if(!A.areEqual(s, "null")) {
            Class class0 = this.c;
            Object[] arr_object = class0.getEnumConstants();
            A.checkNotNull(arr_object);
            for(int v = 0; v < arr_object.length; ++v) {
                Object object0 = arr_object[v];
                A.checkNotNull(((Enum)object0));
                if(N.equals(((Enum)object0).name(), s, true)) {
                    enum0 = object0;
                    break;
                }
            }
            if(enum0 == null) {
                StringBuilder stringBuilder0 = e.y("Enum value ", s, " not found for type ");
                stringBuilder0.append(class0.getName());
                stringBuilder0.append('.');
                throw new IllegalArgumentException(stringBuilder0.toString());
            }
        }
        return enum0;
    }

    @Override  // androidx.navigation.serialization.k
    public Object parseValue(String s) {
        return this.parseValue(s);
    }
}

