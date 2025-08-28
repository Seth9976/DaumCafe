package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Functions.ConstantFunction implements Q, Serializable {
    private static final long serialVersionUID;
    private final Object value;

    public Functions.ConstantFunction(Object object0) {
        super();
        this.value = object0;
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.value;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.Q
    public boolean equals(Object object0) {
        return object0 instanceof Functions.ConstantFunction ? d0.equal(this.value, ((Functions.ConstantFunction)object0).value) : false;
    }

    @Override
    public int hashCode() {
        return this.value == null ? 0 : this.value.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.value);
        return a.i(s.length() + 20, "Functions.constant(", s, ")");
    }
}

