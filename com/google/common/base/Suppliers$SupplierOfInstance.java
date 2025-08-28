package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Suppliers.SupplierOfInstance implements E0, Serializable {
    final Object instance;
    private static final long serialVersionUID;

    public Suppliers.SupplierOfInstance(Object object0) {
        super();
        this.instance = object0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Suppliers.SupplierOfInstance ? d0.equal(this.instance, ((Suppliers.SupplierOfInstance)object0).instance) : false;
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.instance;
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.instance});
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.instance);
        return a.i(s.length() + 22, "Suppliers.ofInstance(", s, ")");
    }
}

