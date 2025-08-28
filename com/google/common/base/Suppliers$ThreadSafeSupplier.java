package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Suppliers.ThreadSafeSupplier implements E0, Serializable {
    final E0 delegate;
    private static final long serialVersionUID;

    public Suppliers.ThreadSafeSupplier(E0 e00) {
        super();
        this.delegate = (E0)j0.checkNotNull(e00);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        __monitor_enter(this.delegate);
        __monitor_exit(this.delegate);
        return this.delegate.get();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.delegate);
        return a.i(s.length() + 0x20, "Suppliers.synchronizedSupplier(", s, ")");
    }
}

