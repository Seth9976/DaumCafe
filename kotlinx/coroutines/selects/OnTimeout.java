package kotlinx.coroutines.selects;

import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlinx.coroutines.DelayKt;

public final class OnTimeout {
    public final long a;

    public OnTimeout(long v) {
        super();
        this.a = v;
    }

    public static final void access$register(OnTimeout onTimeout0, n n0, Object object0) {
        long v = onTimeout0.a;
        if(v <= 0L) {
            n0.selectInRegistrationPhase(L.INSTANCE);
            return;
        }
        a a0 = new a(n0, onTimeout0);
        A.checkNotNull(n0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        m m0 = (m)n0;
        kotlin.coroutines.m m1 = n0.getContext();
        n0.disposeOnCompletion(DelayKt.getDelay(m1).invokeOnTimeout(v, a0, m1));
    }

    public final e getSelectClause() {
        A.checkNotNull(kotlinx.coroutines.selects.OnTimeout.selectClause.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new f(this, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.selects.OnTimeout.selectClause.1.INSTANCE, 3)), null, 4, null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.selects.OnTimeout.selectClause.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.selects.OnTimeout.selectClause.1 INSTANCE;

            static {
                kotlinx.coroutines.selects.OnTimeout.selectClause.1.INSTANCE = new kotlinx.coroutines.selects.OnTimeout.selectClause.1();
            }

            public kotlinx.coroutines.selects.OnTimeout.selectClause.1() {
                super(3, OnTimeout.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((OnTimeout)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(OnTimeout onTimeout0, n n0, Object object0) {
                OnTimeout.access$register(onTimeout0, n0, object0);
            }
        }

    }

    public static void getSelectClause$annotations() {
    }
}

