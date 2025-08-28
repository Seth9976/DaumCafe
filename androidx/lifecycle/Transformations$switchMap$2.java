package androidx.lifecycle;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import u.a;

public final class Transformations.switchMap.2 implements Y {
    public S b;
    public final a c;
    public final V d;

    public Transformations.switchMap.2(V v0, a a0) {
        super();
        this.c = a0;
        this.d = v0;
    }

    public final S getLiveData() {
        return this.b;
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        S s0 = (S)this.c.apply(object0);
        S s1 = this.b;
        if(s1 == s0) {
            return;
        }
        V v0 = this.d;
        if(s1 != null) {
            A.checkNotNull(s1);
            v0.removeSource(s1);
        }
        this.b = s0;
        if(s0 != null) {
            A.checkNotNull(s0);
            v0.addSource(s0, new C0(new l() {
                final V $result;

                {
                    this.$result = v0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(object0);
                    return L.INSTANCE;
                }

                public final void invoke(Object object0) {
                    this.$result.setValue(object0);
                }
            }));
        }
    }

    public final void setLiveData(S s0) {
        this.b = s0;
    }
}

