package androidx.privacysandbox.ads.adservices.java.internal;

import U7.l;
import androidx.concurrent.futures.i;
import androidx.concurrent.futures.m;
import com.google.common.util.concurrent.l1;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.b0;

public abstract class CoroutineAdapterKt {
    public static final l1 asListenableFuture(b0 b00, Object object0) {
        A.checkNotNullParameter(b00, "<this>");
        l1 l10 = m.getFuture(new a(b00, object0));
        A.checkNotNullExpressionValue(l10, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return l10;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt.asListenableFuture.1.1 extends Lambda implements l {
            final i $completer;
            final b0 $this_asListenableFuture;

            public androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt.asListenableFuture.1.1(i i0, b0 b00) {
                this.$completer = i0;
                this.$this_asListenableFuture = b00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(throwable0 != null) {
                    if(throwable0 instanceof CancellationException) {
                        this.$completer.setCancelled();
                        return;
                    }
                    this.$completer.setException(throwable0);
                    return;
                }
                Object object0 = this.$this_asListenableFuture.getCompleted();
                this.$completer.set(object0);
            }
        }

    }

    public static l1 asListenableFuture$default(b0 b00, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = "Deferred.asListenableFuture";
        }
        return CoroutineAdapterKt.asListenableFuture(b00, object0);
    }
}

