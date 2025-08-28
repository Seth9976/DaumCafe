package androidx.compose.foundation.lazy.layout;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface LazyLayoutIntervalContent.Interval {
    default l getKey() {
        return null;
    }

    default l getType() {
        return androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval.type.1.INSTANCE;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Interval", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent$Interval;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval.type.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval.type.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval.type.1.INSTANCE = new androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval.type.1();
            }

            public androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval.type.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final Void invoke(int v) {
                return null;
            }
        }

    }
}

