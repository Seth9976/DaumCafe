package C5;

import H5.c;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class e implements a {
    public final String a;
    public final f b;

    public e(f f0, String s) {
        super();
        this.a = s;
        this.b = f0;
    }

    @Override  // C5.a
    public void registerEventNames(Set set0) {
        f f0 = this.b;
        String s = this.a;
        if(f0.a(s) && s.equals("fiam") && set0 != null && !set0.isEmpty()) {
            ((D5.a)f0.b.get(s)).zza(set0);
        }
    }

    @Override  // C5.a
    public void unregister() {
        f f0 = this.b;
        String s = this.a;
        if(!f0.a(s)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap0 = f0.b;
        b b0 = ((D5.a)concurrentHashMap0.get(s)).zza();
        if(b0 != null) {
            ((c)b0).onMessageTriggered(0, null);
        }
        concurrentHashMap0.remove(s);
    }

    @Override  // C5.a
    public void unregisterEventNames() {
        f f0 = this.b;
        String s = this.a;
        if(f0.a(s) && s.equals("fiam")) {
            ((D5.a)f0.b.get(s)).zzb();
        }
    }
}

