package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Y;

public final class c implements Y {
    public final SaveableStateHolderImpl.RegistryHolder a;
    public final SaveableStateHolderImpl b;
    public final Object c;

    public c(SaveableStateHolderImpl.RegistryHolder saveableStateHolderImpl$RegistryHolder0, SaveableStateHolderImpl saveableStateHolderImpl0, Object object0) {
        this.a = saveableStateHolderImpl$RegistryHolder0;
        this.b = saveableStateHolderImpl0;
        this.c = object0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.saveTo(this.b.a);
        this.b.b.remove(this.c);
    }
}

