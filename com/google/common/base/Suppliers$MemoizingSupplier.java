package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Suppliers.MemoizingSupplier implements E0, Serializable {
    final E0 delegate;
    volatile transient boolean initialized;
    private static final long serialVersionUID;
    transient Object value;

    public Suppliers.MemoizingSupplier(E0 e00) {
        super();
        this.delegate = (E0)j0.checkNotNull(e00);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        Object object0;
        if(!this.initialized) {
            __monitor_enter(this);
            try {
                if(!this.initialized) {
                    object0 = this.delegate.get();
                    this.value = object0;
                    this.initialized = true;
                    goto label_10;
                }
                goto label_12;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_10:
            __monitor_exit(this);
            return object0;
        label_12:
            __monitor_exit(this);
        }
        return this.value;
    }

    @Override
    public String toString() {
        String s1;
        if(this.initialized) {
            String s = String.valueOf(this.value);
            s1 = a.i(s.length() + 25, "<supplier that returned ", s, ">");
        }
        else {
            s1 = this.delegate;
        }
        String s2 = String.valueOf(s1);
        return a.i(s2.length() + 19, "Suppliers.memoize(", s2, ")");
    }
}

