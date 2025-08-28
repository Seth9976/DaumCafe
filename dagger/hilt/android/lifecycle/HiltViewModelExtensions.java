package dagger.hilt.android.lifecycle;

import U7.l;
import androidx.lifecycle.D0;
import kotlin.jvm.internal.A;
import n1.c;
import n1.f;
import o7.i;

public abstract class HiltViewModelExtensions {
    public static final c addCreationCallback(f f0, l l0) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(l0, "callback");
        A.checkNotNullExpressionValue(i.CREATION_CALLBACK_KEY, "CREATION_CALLBACK_KEY");
        dagger.hilt.android.lifecycle.HiltViewModelExtensions.addCreationCallback.1.1 hiltViewModelExtensions$addCreationCallback$1$10 = new l(l0) {
            final l $callback;

            {
                this.$callback = l0;
                super(1);
            }

            public final D0 invoke(Object object0) {
                return (D0)this.$callback.invoke(object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        };
        f0.set(i.CREATION_CALLBACK_KEY, hiltViewModelExtensions$addCreationCallback$1$10);
        return f0;
    }

    public static final c withCreationCallback(c c0, l l0) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(l0, "callback");
        return HiltViewModelExtensions.addCreationCallback(new f(c0), l0);
    }
}

