package C4;

import android.content.Context;

public final class m implements c {
    @Override  // C4.c
    public final b selectModule(Context context0, String s, a a0) {
        b b0 = new b();
        b0.localVersion = a0.zza(context0, s);
        int v = a0.zzb(context0, s, true);
        b0.remoteVersion = v;
        int v1 = b0.localVersion;
        if(v1 == 0 && v == 0) {
            b0.selection = 0;
            return b0;
        }
        if(v1 >= v) {
            b0.selection = -1;
            return b0;
        }
        b0.selection = 1;
        return b0;
    }
}

