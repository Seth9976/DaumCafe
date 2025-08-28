package com.google.common.base;

import java.io.Serializable;

class Suppliers.SupplierComposition implements E0, Serializable {
    final Q function;
    private static final long serialVersionUID;
    final E0 supplier;

    public Suppliers.SupplierComposition(Q q0, E0 e00) {
        super();
        this.function = (Q)j0.checkNotNull(q0);
        this.supplier = (E0)j0.checkNotNull(e00);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Suppliers.SupplierComposition && this.function.equals(((Suppliers.SupplierComposition)object0).function) && this.supplier.equals(((Suppliers.SupplierComposition)object0).supplier);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        Object object0 = this.supplier.get();
        return this.function.apply(object0);
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.function, this.supplier});
    }

    @Override
    public String toString() {
        return "Suppliers.compose(" + this.function + ", " + this.supplier + ")";
    }
}

