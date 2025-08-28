package androidx.compose.runtime.saveable;

import U7.l;
import java.util.Map;

public final class SaveableStateHolderImpl.RegistryHolder {
    public final Object a;
    public boolean b;
    public final e c;

    public SaveableStateHolderImpl.RegistryHolder(SaveableStateHolderImpl saveableStateHolderImpl0, Object object0) {
        super();
        this.a = object0;
        this.b = true;
        this.c = h.SaveableStateRegistry(((Map)SaveableStateHolderImpl.access$getSavedStates$p(saveableStateHolderImpl0).get(object0)), new l() {
            {
                SaveableStateHolderImpl.this = saveableStateHolderImpl0;
                super(1);
            }

            public final Boolean invoke(Object object0) {
                e e0 = SaveableStateHolderImpl.this.getParentSaveableStateRegistry();
                return e0 == null ? true : Boolean.valueOf(e0.canBeSaved(object0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        });
    }

    public final Object getKey() {
        return this.a;
    }

    public final e getRegistry() {
        return this.c;
    }

    public final boolean getShouldSave() {
        return this.b;
    }

    public final void saveTo(Map map0) {
        if(this.b) {
            Map map1 = this.c.performSave();
            Object object0 = this.a;
            if(map1.isEmpty()) {
                map0.remove(object0);
                return;
            }
            map0.put(object0, map1);
        }
    }

    public final void setShouldSave(boolean z) {
        this.b = z;
    }
}

