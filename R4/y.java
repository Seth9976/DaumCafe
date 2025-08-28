package r4;

import N4.i;
import N4.j;
import N4.m;
import android.os.Bundle;

public final class y implements i {
    public static final y zza;

    static {
        y.zza = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // N4.i
    public final j then(Object object0) {
        return ((Bundle)object0) == null || !((Bundle)object0).containsKey("google.messenger") ? m.forResult(((Bundle)object0)) : m.forResult(null);
    }
}

