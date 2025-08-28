package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.material3.S2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class k {
    public static final S2 BasicTooltipState(boolean z, boolean z1, MutatorMutex mutatorMutex0) {
        return new BasicTooltipStateImpl(z, z1, mutatorMutex0);
    }

    public static S2 BasicTooltipState$default(boolean z, boolean z1, MutatorMutex mutatorMutex0, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            mutatorMutex0 = j.INSTANCE.getGlobalMutatorMutex();
        }
        return k.BasicTooltipState(z, z1, mutatorMutex0);
    }

    public static final S2 rememberBasicTooltipState(boolean z, boolean z1, MutatorMutex mutatorMutex0, o o0, int v, int v1) {
        int v2 = 0;
        if((v1 & 1) != 0) {
            z = false;
        }
        if((v1 & 2) != 0) {
            z1 = true;
        }
        if((v1 & 4) != 0) {
            mutatorMutex0 = j.INSTANCE.getGlobalMutatorMutex();
        }
        int v3 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(z1)) && (v & 0x30) != 0x20 ? 0 : 1;
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(mutatorMutex0) || (v & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v3 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new BasicTooltipStateImpl(z, z1, mutatorMutex0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (BasicTooltipStateImpl)object0;
    }
}

