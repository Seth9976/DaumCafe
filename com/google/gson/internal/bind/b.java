package com.google.gson.internal.bind;

import com.google.gson.v;
import java.util.Date;

public abstract class b {
    public static final b DATE;
    public final Class a;

    static {
        b.DATE = new a(Date.class);  // 初始化器: Lcom/google/gson/internal/bind/b;-><init>(Ljava/lang/Class;)V
    }

    public b(Class class0) {
        super();
        this.a = class0;
    }

    public abstract Date a(Date arg1);

    public final v createAdapterFactory(int v) {
        DefaultDateTypeAdapter defaultDateTypeAdapter0 = new DefaultDateTypeAdapter(this, v);
        return TypeAdapters.newFactory(this.a, defaultDateTypeAdapter0);
    }

    public final v createAdapterFactory(int v, int v1) {
        DefaultDateTypeAdapter defaultDateTypeAdapter0 = new DefaultDateTypeAdapter(this, v, v1);
        return TypeAdapters.newFactory(this.a, defaultDateTypeAdapter0);
    }

    public final v createAdapterFactory(String s) {
        DefaultDateTypeAdapter defaultDateTypeAdapter0 = new DefaultDateTypeAdapter(this, s);
        return TypeAdapters.newFactory(this.a, defaultDateTypeAdapter0);
    }

    public final v createDefaultsAdapterFactory() {
        DefaultDateTypeAdapter defaultDateTypeAdapter0 = new DefaultDateTypeAdapter(this, 2, 2);
        return TypeAdapters.newFactory(this.a, defaultDateTypeAdapter0);
    }
}

