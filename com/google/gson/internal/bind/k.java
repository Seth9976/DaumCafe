package com.google.gson.internal.bind;

import com.google.gson.g;
import com.google.gson.i;
import com.google.gson.n;
import java.lang.reflect.Type;

public final class k implements g, n {
    public final TreeTypeAdapter a;

    public k(TreeTypeAdapter treeTypeAdapter0) {
        super();
        this.a = treeTypeAdapter0;
    }

    @Override  // com.google.gson.g
    public Object deserialize(i i0, Type type0) {
        return this.a.b.fromJson(i0, type0);
    }

    @Override  // com.google.gson.n
    public i serialize(Object object0) {
        return this.a.b.toJsonTree(object0);
    }

    @Override  // com.google.gson.n
    public i serialize(Object object0, Type type0) {
        return this.a.b.toJsonTree(object0, type0);
    }
}

