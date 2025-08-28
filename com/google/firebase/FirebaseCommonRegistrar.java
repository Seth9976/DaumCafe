package com.google.firebase;

import a6.c;
import android.os.Build.VERSION;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import n6.b;
import n6.d;
import n6.h;

public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public FirebaseCommonRegistrar() {
        super();
    }

    public static String a(String s) {
        return s.replace(' ', '_').replace('/', '_');
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        List list0 = new ArrayList();
        ((ArrayList)list0).add(b.component());
        ((ArrayList)list0).add(c.component());
        ((ArrayList)list0).add(h.create("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        ((ArrayList)list0).add(h.create("fire-core", "20.4.2"));
        ((ArrayList)list0).add(h.create("device-name", FirebaseCommonRegistrar.a(Build.PRODUCT)));
        ((ArrayList)list0).add(h.create("device-model", FirebaseCommonRegistrar.a(Build.DEVICE)));
        ((ArrayList)list0).add(h.create("device-brand", FirebaseCommonRegistrar.a(Build.BRAND)));
        ((ArrayList)list0).add(h.fromContext("android-target-sdk", new A3.b(1)));
        ((ArrayList)list0).add(h.fromContext("android-min-sdk", new A3.b(2)));
        ((ArrayList)list0).add(h.fromContext("android-platform", new A3.b(3)));
        ((ArrayList)list0).add(h.fromContext("android-installer", new A3.b(4)));
        String s = d.detectVersion();
        if(s != null) {
            ((ArrayList)list0).add(h.create("kotlin", s));
        }
        return list0;
    }
}

