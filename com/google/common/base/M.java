package com.google.common.base;

import androidx.compose.ui.contentcapture.a;

public final class m extends H {
    public final k0 b;

    public m(k0 k00) {
        super();
        this.b = (k0)j0.checkNotNull(k00);
    }

    @Override  // com.google.common.base.H
    public boolean apply(Character character0) {
        Object object0 = j0.checkNotNull(character0);
        return this.b.apply(object0);
    }

    @Override  // com.google.common.base.H
    public boolean apply(Object object0) {
        return this.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return this.b.apply(Character.valueOf(c));
    }

    @Override  // com.google.common.base.H
    public String toString() {
        String s = String.valueOf(this.b);
        return a.i(s.length() + 26, "CharMatcher.forPredicate(", s, ")");
    }
}

