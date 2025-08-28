package com.squareup.moshi;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Set;

public final class e extends f {
    public C h;
    public final Type[] i;
    public final Type j;
    public final Set k;
    public final Set l;

    public e(Type type0, Set set0, Object object0, Method method0, int v, boolean z, Type[] arr_type, Type type1, Set set1, Set set2) {
        this.i = arr_type;
        this.j = type1;
        this.k = set1;
        this.l = set2;
        super(type0, set0, object0, method0, v, 1, z);
    }

    @Override  // com.squareup.moshi.f
    public void bind(h0 h00, B b0) {
        super.bind(h00, b0);
        this.h = !y0.equals(this.i[0], this.j) || !this.k.equals(this.l) ? h00.adapter(this.i[0], this.k) : h00.nextAdapter(b0, this.i[0], this.k);
    }

    @Override  // com.squareup.moshi.f
    public Object fromJson(h0 h00, H h0) {
        return this.a(this.h.fromJson(h0));
    }
}

