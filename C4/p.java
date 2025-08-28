package C4;

import android.content.Context;

public final class p implements c {
    @Override  // C4.c
    public final b selectModule(Context context0, String s, a a0) {
        b b0 = new b();
        int v = a0.zza(context0, s);
        b0.localVersion = v;
        int v1 = 0;
        int v2 = v == 0 ? a0.zzb(context0, s, true) : a0.zzb(context0, s, false);
        b0.remoteVersion = v2;
        int v3 = b0.localVersion;
        if(v3 != 0) {
            v1 = v3;
        }
        else if(v2 == 0) {
            b0.selection = 0;
            return b0;
        }
        if(v2 >= v1) {
            b0.selection = 1;
            return b0;
        }
        b0.selection = -1;
        return b0;
    }
}

