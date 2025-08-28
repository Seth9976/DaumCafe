package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.util.Collections;
import java.util.Set;

final class Present extends Optional {
    private final Object reference;
    private static final long serialVersionUID;

    public Present(Object object0) {
        super();
        this.reference = object0;
    }

    @Override  // com.google.common.base.Optional
    public Set asSet() {
        return Collections.singleton(this.reference);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.Optional
    public boolean equals(Object object0) {
        return object0 instanceof Present ? this.reference.equals(((Present)object0).reference) : false;
    }

    @Override  // com.google.common.base.Optional
    public Object get() {
        return this.reference;
    }

    @Override  // com.google.common.base.Optional
    public int hashCode() {
        return this.reference.hashCode() + 0x598DF91C;
    }

    @Override  // com.google.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override  // com.google.common.base.Optional
    public Optional or(Optional optional0) {
        j0.checkNotNull(optional0);
        return this;
    }

    @Override  // com.google.common.base.Optional
    public Object or(E0 e00) {
        j0.checkNotNull(e00);
        return this.reference;
    }

    @Override  // com.google.common.base.Optional
    public Object or(Object object0) {
        j0.checkNotNull(object0, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    @Override  // com.google.common.base.Optional
    public Object orNull() {
        return this.reference;
    }

    @Override  // com.google.common.base.Optional
    public String toString() {
        String s = String.valueOf(this.reference);
        return a.i(s.length() + 13, "Optional.of(", s, ")");
    }

    @Override  // com.google.common.base.Optional
    public Optional transform(Q q0) {
        return new Present(j0.checkNotNull(q0.apply(this.reference), "the Function passed to Optional.transform() must not return null."));
    }
}

