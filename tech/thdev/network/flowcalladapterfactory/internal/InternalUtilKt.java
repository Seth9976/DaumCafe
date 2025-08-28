package tech.thdev.network.flowcalladapterfactory.internal;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.r;
import retrofit2.h;

public abstract class InternalUtilKt {
    public static final void registerCallback(h h0, r r0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(r0, "continuation");
        A.checkNotNullParameter(l0, "success");
        h0.enqueue(new a(r0, l0));
    }

    public static final void registerOnCancellation(h h0, r r0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(r0, "continuation");
        r0.invokeOnCancellation(new l(h0) {
            final h $this_registerOnCancellation;

            {
                this.$this_registerOnCancellation = h0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                try {
                    this.$this_registerOnCancellation.cancel();
                }
                catch(Exception unused_ex) {
                }
            }
        });
    }
}

