package C4;

import android.content.Context;

public final class l implements c {
    @Override  // C4.c
    public final b selectModule(Context context0, String s, a a0) {
        b b0 = new b();
        int v = a0.zzb(context0, s, false);
        b0.remoteVersion = v;
        if(v == 0) {
            b0.selection = 0;
            return b0;
        }
        b0.selection = 1;
        return b0;
    }
}

