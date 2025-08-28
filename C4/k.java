package C4;

import android.content.Context;

public final class k implements c {
    @Override  // C4.c
    public final b selectModule(Context context0, String s, a a0) {
        b b0 = new b();
        int v = a0.zza(context0, s);
        b0.localVersion = v;
        if(v != 0) {
            b0.selection = -1;
            return b0;
        }
        int v1 = a0.zzb(context0, s, true);
        b0.remoteVersion = v1;
        if(v1 != 0) {
            b0.selection = 1;
        }
        return b0;
    }
}

