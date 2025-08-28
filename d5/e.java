package D5;

import C5.b;
import J4.c;
import java.util.HashSet;
import java.util.Set;
import u4.s;

public final class e implements a {
    public final HashSet a;
    public final b b;

    public e(c c0, b b0) {
        super();
        this.b = b0;
        c0.registerOnMeasurementEventListener(new d(this));
        this.a = new HashSet();
    }

    @Override  // D5.a
    public final b zza() {
        return this.b;
    }

    @Override  // D5.a
    public final void zza(Set set0) {
        HashSet hashSet0 = this.a;
        hashSet0.clear();
        HashSet hashSet1 = new HashSet();
        for(Object object0: set0) {
            String s = (String)object0;
            if(hashSet1.size() >= 50) {
                break;
            }
            if(D5.b.zzc(s) && D5.b.zzd(s)) {
                String s1 = D5.b.zzb(s);
                s.checkNotNull(s1);
                hashSet1.add(s1);
            }
        }
        hashSet0.addAll(hashSet1);
    }

    @Override  // D5.a
    public final void zzb() {
        this.a.clear();
    }
}

