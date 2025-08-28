package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.N;
import com.google.common.base.j0;
import java.io.Serializable;

final class Maps.BiMapConverter extends N implements Serializable {
    private final f0 bimap;
    private static final long serialVersionUID;

    public Maps.BiMapConverter(f0 f00) {
        super();
        this.bimap = (f0)j0.checkNotNull(f00);
    }

    private static Object convert(f0 f00, Object object0) {
        Object object1 = f00.get(object0);
        j0.checkArgument(object1 != null, "No non-null mapping present for input: %s", object0);
        return object1;
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return Maps.BiMapConverter.convert(this.bimap.inverse(), object0);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return Maps.BiMapConverter.convert(this.bimap, object0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.N
    public boolean equals(Object object0) {
        return object0 instanceof Maps.BiMapConverter ? this.bimap.equals(((Maps.BiMapConverter)object0).bimap) : false;
    }

    @Override
    public int hashCode() {
        return this.bimap.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.bimap);
        return a.i(s.length() + 18, "Maps.asConverter(", s, ")");
    }
}

