package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Functions.SupplierFunction implements Q, Serializable {
    private static final long serialVersionUID;
    private final E0 supplier;

    private Functions.SupplierFunction(E0 e00) {
        super();
        this.supplier = (E0)j0.checkNotNull(e00);
    }

    public Functions.SupplierFunction(E0 e00, S s0) {
        this(e00);
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.supplier.get();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.Q
    public boolean equals(Object object0) {
        return object0 instanceof Functions.SupplierFunction ? this.supplier.equals(((Functions.SupplierFunction)object0).supplier) : false;
    }

    @Override
    public int hashCode() {
        return this.supplier.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.supplier);
        return a.i(s.length() + 23, "Functions.forSupplier(", s, ")");
    }
}

