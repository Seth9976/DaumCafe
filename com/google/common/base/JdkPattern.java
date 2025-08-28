package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Pattern;

final class JdkPattern extends K implements Serializable {
    private final Pattern pattern;
    private static final long serialVersionUID;

    public JdkPattern(Pattern pattern0) {
        super();
        this.pattern = (Pattern)j0.checkNotNull(pattern0);
    }

    @Override  // com.google.common.base.K
    public int flags() {
        return this.pattern.flags();
    }

    @Override  // com.google.common.base.K
    public J matcher(CharSequence charSequence0) {
        return new U(this.pattern.matcher(charSequence0));
    }

    @Override  // com.google.common.base.K
    public String pattern() {
        return this.pattern.pattern();
    }

    @Override  // com.google.common.base.K
    public String toString() {
        return this.pattern.toString();
    }
}

