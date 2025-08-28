package androidx.navigation.compose;

import androidx.lifecycle.D0;
import androidx.lifecycle.r0;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.jvm.internal.A;

public final class a extends D0 {
    public static final int $stable = 8;
    public final UUID e;
    public WeakReference saveableStateHolderRef;

    public a(r0 r00) {
        super();
        UUID uUID0 = (UUID)r00.get("SaveableStateHolder_BackStackEntryKey");
        if(uUID0 == null) {
            uUID0 = UUID.randomUUID();
            r00.set("SaveableStateHolder_BackStackEntryKey", uUID0);
        }
        this.e = uUID0;
    }

    public final UUID getId() {
        return this.e;
    }

    public final WeakReference getSaveableStateHolderRef() {
        WeakReference weakReference0 = this.saveableStateHolderRef;
        if(weakReference0 != null) {
            return weakReference0;
        }
        A.throwUninitializedPropertyAccessException("saveableStateHolderRef");
        return null;
    }

    @Override  // androidx.lifecycle.D0
    public final void onCleared() {
        super.onCleared();
        androidx.compose.runtime.saveable.a a0 = (androidx.compose.runtime.saveable.a)this.getSaveableStateHolderRef().get();
        if(a0 != null) {
            a0.removeState(this.e);
        }
        this.getSaveableStateHolderRef().clear();
    }

    public final void setSaveableStateHolderRef(WeakReference weakReference0) {
        this.saveableStateHolderRef = weakReference0;
    }
}

