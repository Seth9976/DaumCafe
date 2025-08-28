package com.google.firebase.messaging;

import A5.i;
import G5.c;
import G5.d;
import G5.p;
import a6.g;
import androidx.annotation.Keep;
import b6.a;
import c3.h;
import com.google.firebase.components.ComponentRegistrar;
import d6.f;
import java.util.Arrays;
import java.util.List;

@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public FirebaseMessagingRegistrar() {
        super();
    }

    public static FirebaseMessaging a(d d0) {
        return FirebaseMessagingRegistrar.lambda$getComponents$0(d0);
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List getComponents() {
        return Arrays.asList(new c[]{c.builder(FirebaseMessaging.class).name("fire-fcm").add(p.required(i.class)).add(p.optional(a.class)).add(p.optionalProvider(n6.i.class)).add(p.optionalProvider(g.class)).add(p.optional(h.class)).add(p.required(f.class)).add(p.required(Z5.d.class)).factory(new T5.a(6)).alwaysEager().build(), n6.h.create("fire-fcm", "23.4.1")});
    }

    private static FirebaseMessaging lambda$getComponents$0(d d0) {
        Object object0 = d0.get(i.class);
        if(d0.get(a.class) != null) {
            throw new ClassCastException();
        }
        return new FirebaseMessaging(((i)object0), d0.getProvider(n6.i.class), d0.getProvider(g.class), ((f)d0.get(f.class)), ((h)d0.get(h.class)), ((Z5.d)d0.get(Z5.d.class)));
    }
}

