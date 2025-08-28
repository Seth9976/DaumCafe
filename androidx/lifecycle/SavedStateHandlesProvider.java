package androidx.lifecycle;

import U7.a;
import android.os.Bundle;
import androidx.savedstate.g;
import androidx.savedstate.h;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class SavedStateHandlesProvider implements g {
    public final h a;
    public boolean b;
    public Bundle c;
    public final l d;

    public SavedStateHandlesProvider(h h0, P0 p00) {
        A.checkNotNullParameter(h0, "savedStateRegistry");
        A.checkNotNullParameter(p00, "viewModelStoreOwner");
        super();
        this.a = h0;
        this.d = n.lazy(new a() {
            final P0 $viewModelStoreOwner;

            {
                this.$viewModelStoreOwner = p00;
                super(0);
            }

            public final w0 invoke() {
                return v0.getSavedStateHandlesVM(this.$viewModelStoreOwner);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final Bundle consumeRestoredStateForKey(String s) {
        A.checkNotNullParameter(s, "key");
        this.performRestore();
        Bundle bundle0 = this.c == null ? null : this.c.getBundle(s);
        Bundle bundle1 = this.c;
        if(bundle1 != null) {
            bundle1.remove(s);
        }
        if(this.c != null && this.c.isEmpty()) {
            this.c = null;
        }
        return bundle0;
    }

    public final void performRestore() {
        if(!this.b) {
            Bundle bundle0 = this.a.consumeRestoredStateForKey("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle1 = new Bundle();
            Bundle bundle2 = this.c;
            if(bundle2 != null) {
                bundle1.putAll(bundle2);
            }
            if(bundle0 != null) {
                bundle1.putAll(bundle0);
            }
            this.c = bundle1;
            this.b = true;
            w0 w00 = (w0)this.d.getValue();
        }
    }

    @Override  // androidx.savedstate.g
    public Bundle saveState() {
        Bundle bundle0 = new Bundle();
        Bundle bundle1 = this.c;
        if(bundle1 != null) {
            bundle0.putAll(bundle1);
        }
        for(Object object0: ((w0)this.d.getValue()).getHandles().entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            Bundle bundle2 = ((r0)((Map.Entry)object0).getValue()).savedStateProvider().saveState();
            if(!A.areEqual(bundle2, Bundle.EMPTY)) {
                bundle0.putBundle(s, bundle2);
            }
        }
        this.b = false;
        return bundle0;
    }
}

