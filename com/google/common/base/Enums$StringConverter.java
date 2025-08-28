package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

final class Enums.StringConverter extends N implements Serializable {
    private final Class enumClass;
    private static final long serialVersionUID;

    public Enums.StringConverter(Class class0) {
        super();
        this.enumClass = (Class)j0.checkNotNull(class0);
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.doBackward(((Enum)object0));
    }

    public String doBackward(Enum enum0) {
        return enum0.name();
    }

    public Enum doForward(String s) {
        return Enum.valueOf(this.enumClass, s);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.doForward(((String)object0));
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.N
    public boolean equals(Object object0) {
        return object0 instanceof Enums.StringConverter ? this.enumClass.equals(((Enums.StringConverter)object0).enumClass) : false;
    }

    @Override
    public int hashCode() {
        return this.enumClass.hashCode();
    }

    @Override
    public String toString() {
        String s = this.enumClass.getName();
        return a.i(s.length() + 29, "Enums.stringConverter(", s, ".class)");
    }
}

