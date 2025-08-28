package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

final class Converter.ConverterComposition extends N implements Serializable {
    final N first;
    final N second;
    private static final long serialVersionUID;

    public Converter.ConverterComposition(N n0, N n1) {
        super();
        this.first = n0;
        this.second = n1;
    }

    @Override  // com.google.common.base.N
    public Object correctedDoBackward(Object object0) {
        Object object1 = this.second.correctedDoBackward(object0);
        return this.first.correctedDoBackward(object1);
    }

    @Override  // com.google.common.base.N
    public Object correctedDoForward(Object object0) {
        Object object1 = this.first.correctedDoForward(object0);
        return this.second.correctedDoForward(object1);
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        throw new AssertionError();
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        throw new AssertionError();
    }

    // 去混淆评级： 低(30)
    @Override  // com.google.common.base.N
    public boolean equals(Object object0) {
        return object0 instanceof Converter.ConverterComposition && this.first.equals(((Converter.ConverterComposition)object0).first) && this.second.equals(((Converter.ConverterComposition)object0).second);
    }

    @Override
    public int hashCode() {
        return this.second.hashCode() + this.first.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.first);
        String s1 = String.valueOf(this.second);
        return a.n(s, s1.length() + (s.length() + 10), ".andThen(", s1, ")");
    }
}

