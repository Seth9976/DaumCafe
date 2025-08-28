package com.google.common.reflect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import java.lang.reflect.TypeVariable;

public final class l {
    public final TypeVariable a;

    public l(TypeVariable typeVariable0) {
        super();
        this.a = (TypeVariable)j0.checkNotNull(typeVariable0);
    }

    // 去混淆评级： 低(20)
    public final boolean a(TypeVariable typeVariable0) {
        return this.a.getGenericDeclaration().equals(typeVariable0.getGenericDeclaration()) && this.a.getName().equals(typeVariable0.getName());
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof l ? this.a(((l)object0).a) : false;
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.a.getGenericDeclaration(), this.a.getName()});
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

