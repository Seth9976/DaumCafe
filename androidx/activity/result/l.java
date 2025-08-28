package androidx.activity.result;

import j.b;
import s0.r;

public final class l extends f {
    public final m a;
    public final String b;
    public final b c;

    public l(m m0, String s, b b0) {
        this.a = m0;
        this.b = s;
        this.c = b0;
        super();
    }

    @Override  // androidx.activity.result.f
    public b getContract() {
        return this.c;
    }

    @Override  // androidx.activity.result.f
    public void launch(Object object0, r r0) {
        m m0 = this.a;
        String s = this.b;
        Object object1 = m0.b.get(s);
        b b0 = this.c;
        if(object1 != null) {
            int v = ((Number)object1).intValue();
            m0.d.add(s);
            try {
                m0.onLaunch(v, b0, object0, r0);
                return;
            }
            catch(Exception exception0) {
                m0.d.remove(s);
                throw exception0;
            }
        }
        throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + b0 + " and input " + object0 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
    }

    @Override  // androidx.activity.result.f
    public void unregister() {
        this.a.unregister$activity_release(this.b);
    }
}

