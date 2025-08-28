package com.google.firebase.crashlytics;

import A5.i;
import C5.d;
import G5.c;
import G5.p;
import H5.h;
import I5.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber.Name;
import d6.f;
import java.util.Arrays;
import java.util.List;

public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final int a;

    static {
        FirebaseSessionsDependencies.addDependency(SessionSubscriber.Name.CRASHLYTICS);
    }

    public CrashlyticsRegistrar() {
        super();
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(new c[]{c.builder(h.class).name("fire-cls").add(p.required(i.class)).add(p.required(f.class)).add(p.deferred(a.class)).add(p.deferred(d.class)).add(p.deferred(o6.a.class)).factory(new G5.a(this, 1)).eagerInDefaultApp().build(), n6.h.create("fire-cls", "18.6.2")});
    }
}

