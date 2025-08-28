package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.y;
import androidx.navigation.v;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import t.d;
import t.g;

public final class h {
    public final g a;
    public boolean b;
    public Bundle c;
    public boolean d;
    public c e;
    public boolean f;

    static {
        new f(null);
    }

    public h() {
        super();
        this.a = new g();
        this.f = true;
    }

    public final Bundle consumeRestoredStateForKey(String s) {
        A.checkNotNullParameter(s, "key");
        if(!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle0 = this.c;
        if(bundle0 != null) {
            Bundle bundle1 = bundle0.getBundle(s);
            Bundle bundle2 = this.c;
            if(bundle2 != null) {
                bundle2.remove(s);
            }
            if(this.c == null || this.c.isEmpty()) {
                this.c = null;
            }
            return bundle1;
        }
        return null;
    }

    public final androidx.savedstate.g getSavedStateProvider(String s) {
        A.checkNotNullParameter(s, "key");
        for(Object object0: this.a) {
            A.checkNotNullExpressionValue(((Map.Entry)object0), "components");
            String s1 = (String)((Map.Entry)object0).getKey();
            androidx.savedstate.g g0 = (androidx.savedstate.g)((Map.Entry)object0).getValue();
            if(A.areEqual(s1, s)) {
                return g0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final boolean isAllowingSavingState$savedstate_release() {
        return this.f;
    }

    public final boolean isRestored() {
        return this.d;
    }

    public final void performAttach$savedstate_release(y y0) {
        A.checkNotNullParameter(y0, "lifecycle");
        if(this.b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        y0.addObserver(new v(this, 1));
        this.b = true;
    }

    public final void performRestore$savedstate_release(Bundle bundle0) {
        if(!this.b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if(this.d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.c = bundle0 == null ? null : bundle0.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        this.d = true;
    }

    public final void performSave(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outBundle");
        Bundle bundle1 = new Bundle();
        Bundle bundle2 = this.c;
        if(bundle2 != null) {
            bundle1.putAll(bundle2);
        }
        d d0 = this.a.iteratorWithAdditions();
        A.checkNotNullExpressionValue(d0, "this.components.iteratorWithAdditions()");
        while(d0.hasNext()) {
            Object object0 = d0.next();
            bundle1.putBundle(((String)((Map.Entry)object0).getKey()), ((androidx.savedstate.g)((Map.Entry)object0).getValue()).saveState());
        }
        if(!bundle1.isEmpty()) {
            bundle0.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle1);
        }
    }

    public final void registerSavedStateProvider(String s, androidx.savedstate.g g0) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(g0, "provider");
        if(((androidx.savedstate.g)this.a.putIfAbsent(s, g0)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void runOnNextRecreation(Class class0) {
        c c1;
        A.checkNotNullParameter(class0, "clazz");
        if(!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        c c0 = this.e == null ? new c(this) : this.e;
        try {
            this.e = c0;
            class0.getDeclaredConstructor(null);
            c1 = this.e;
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new IllegalArgumentException("Class " + class0.getSimpleName() + " must have default constructor in order to be automatically recreated", noSuchMethodException0);
        }
        if(c1 != null) {
            String s = class0.getName();
            A.checkNotNullExpressionValue(s, "clazz.name");
            c1.add(s);
        }
    }

    public final void setAllowingSavingState$savedstate_release(boolean z) {
        this.f = z;
    }

    public final void unregisterSavedStateProvider(String s) {
        A.checkNotNullParameter(s, "key");
        this.a.remove(s);
    }
}

