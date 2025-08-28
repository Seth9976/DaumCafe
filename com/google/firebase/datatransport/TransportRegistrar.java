package com.google.firebase.datatransport;

import G5.c;
import G5.d;
import G5.p;
import T5.a;
import android.content.Context;
import androidx.annotation.Keep;
import c3.h;
import com.google.firebase.components.ComponentRegistrar;
import f3.I;
import java.util.Arrays;
import java.util.List;

@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public TransportRegistrar() {
        super();
    }

    public static h a(d d0) {
        return TransportRegistrar.lambda$getComponents$0(d0);
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(new c[]{c.builder(h.class).name("fire-transport").add(p.required(Context.class)).factory(new a(0)).build(), n6.h.create("fire-transport", "18.1.8")});
    }

    private static h lambda$getComponents$0(d d0) {
        I.initialize(((Context)d0.get(Context.class)));
        return I.getInstance().newFactory(d3.a.LEGACY_INSTANCE);
    }
}

