package coil.util;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class Time {
    public static final Time INSTANCE;
    public static Object a;

    static {
        Time.INSTANCE = new Time();  // 初始化器: Ljava/lang/Object;-><init>()V
        Time.a = Time.provider.1.INSTANCE;
    }

    public final long currentMillis() {
        return ((Number)((a)Time.a).invoke()).longValue();
    }

    public final void reset() {
        Time.a = coil.util.Time.reset.1.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class coil.util.Time.reset.1 extends FunctionReferenceImpl implements a {
            public static final coil.util.Time.reset.1 INSTANCE;

            static {
                coil.util.Time.reset.1.INSTANCE = new coil.util.Time.reset.1();
            }

            public coil.util.Time.reset.1() {
                super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
            }

            public final Long invoke() {
                return System.currentTimeMillis();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final void setCurrentMillis(long v) {
        Time.a = new a() {
            final long $currentMillis;

            {
                this.$currentMillis = v;
                super(0);
            }

            public final Long invoke() {
                return this.$currentMillis;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
    }
}

