package com.google.firebase.analytics.connector.internal;

import A5.i;
import C5.d;
import C5.f;
import G5.c;
import G5.p;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import n6.h;

@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public AnalyticsConnectorRegistrar() {
        super();
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    @SuppressLint({"MissingPermission"})
    @Keep
    public List getComponents() {
        return Arrays.asList(new c[]{c.builder(d.class).add(p.required(i.class)).add(p.required(Context.class)).add(p.required(Z5.d.class)).factory(D5.c.zza).eagerInDefaultApp().build(), h.create("fire-analytics", "21.5.1")});
    }

    public static d lambda$getComponents$0(G5.d d0) {
        return f.getInstance(((i)d0.get(i.class)), ((Context)d0.get(Context.class)), ((Z5.d)d0.get(Z5.d.class)));
    }
}

