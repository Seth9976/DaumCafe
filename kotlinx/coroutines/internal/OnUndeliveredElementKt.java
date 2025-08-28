package kotlinx.coroutines.internal;

import U7.l;
import kotlin.L;
import kotlin.coroutines.m;
import kotlin.g;
import kotlinx.coroutines.P;

public abstract class OnUndeliveredElementKt {
    public static final l bindCancellationFun(l l0, Object object0, m m0) {
        return new l(l0, object0, m0) {
            final m $context;
            final Object $element;
            final l $this_bindCancellationFun;

            {
                this.$this_bindCancellationFun = l0;
                this.$element = object0;
                this.$context = m0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                OnUndeliveredElementKt.callUndeliveredElement(this.$this_bindCancellationFun, this.$element, this.$context);
            }
        };
    }

    public static final void callUndeliveredElement(l l0, Object object0, m m0) {
        UndeliveredElementException undeliveredElementException0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(l0, object0, null);
        if(undeliveredElementException0 != null) {
            P.handleCoroutineException(m0, undeliveredElementException0);
        }
    }

    public static final UndeliveredElementException callUndeliveredElementCatchingException(l l0, Object object0, UndeliveredElementException undeliveredElementException0) {
        try {
            l0.invoke(object0);
            return undeliveredElementException0;
        }
        catch(Throwable throwable0) {
            if(undeliveredElementException0 != null && undeliveredElementException0.getCause() != throwable0) {
                g.addSuppressed(undeliveredElementException0, throwable0);
                return undeliveredElementException0;
            }
            return new UndeliveredElementException("Exception in undelivered element handler for " + object0, throwable0);
        }
    }

    public static UndeliveredElementException callUndeliveredElementCatchingException$default(l l0, Object object0, UndeliveredElementException undeliveredElementException0, int v, Object object1) {
        if((v & 2) != 0) {
            undeliveredElementException0 = null;
        }
        return OnUndeliveredElementKt.callUndeliveredElementCatchingException(l0, object0, undeliveredElementException0);
    }
}

