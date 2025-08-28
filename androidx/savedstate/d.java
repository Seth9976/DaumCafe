package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.s;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class d implements C {
    public static final String CLASSES_KEY = "classes_to_restore";
    public static final String COMPONENT_KEY = "androidx.savedstate.Restarter";
    public static final b Companion;
    public final k b;

    static {
        d.Companion = new b(null);
    }

    public d(k k0) {
        A.checkNotNullParameter(k0, "owner");
        super();
        this.b = k0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        e e0;
        Constructor constructor0;
        Class class0;
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        f0.getLifecycle().removeObserver(this);
        k k0 = this.b;
        Bundle bundle0 = k0.getSavedStateRegistry().consumeRestoredStateForKey("androidx.savedstate.Restarter");
        if(bundle0 == null) {
            return;
        }
        ArrayList arrayList0 = bundle0.getStringArrayList("classes_to_restore");
        if(arrayList0 == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for(Object object0: arrayList0) {
            String s = (String)object0;
            try {
                class0 = Class.forName(s, false, d.class.getClassLoader()).asSubclass(e.class);
                A.checkNotNullExpressionValue(class0, "{\n                Class.…class.java)\n            }");
            }
            catch(ClassNotFoundException classNotFoundException0) {
                throw new RuntimeException("Class " + s + " wasn\'t found", classNotFoundException0);
            }
            try {
                constructor0 = class0.getDeclaredConstructor(null);
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                throw new IllegalStateException("Class " + class0.getSimpleName() + " must have default constructor in order to be automatically recreated", noSuchMethodException0);
            }
            constructor0.setAccessible(true);
            try {
                Object object1 = constructor0.newInstance(null);
                A.checkNotNullExpressionValue(object1, "{\n                constr…wInstance()\n            }");
                e0 = (e)object1;
            }
            catch(Exception exception0) {
                throw new RuntimeException("Failed to instantiate " + s, exception0);
            }
            ((s)e0).onRecreated(k0);
        }
    }
}

