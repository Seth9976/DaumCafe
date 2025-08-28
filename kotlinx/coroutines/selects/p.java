package kotlinx.coroutines.selects;

import U7.l;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.r;

public abstract class p {
    public static final q a;
    public static final N b;
    public static final N c;
    public static final N d;
    public static final N e;
    public static final N f;

    static {
        p.a = SelectKt.DUMMY_PROCESS_RESULT_FUNCTION.1.INSTANCE;
        p.b = new N("STATE_REG");
        p.c = new N("STATE_COMPLETED");
        p.d = new N("STATE_CANCELLED");
        p.e = new N("NO_RESULT");
        p.f = new N("PARAM_CLAUSE_0");
    }

    public static void OnCancellationConstructor$annotations() {
    }

    public static void ProcessResultFunction$annotations() {
    }

    public static void RegistrationFunction$annotations() {
    }

    public static final TrySelectDetailedResult access$TrySelectDetailedResult(int v) {
        switch(v) {
            case 0: {
                return TrySelectDetailedResult.SUCCESSFUL;
            }
            case 1: {
                return TrySelectDetailedResult.REREGISTER;
            }
            case 2: {
                return TrySelectDetailedResult.CANCELLED;
            }
            case 3: {
                return TrySelectDetailedResult.ALREADY_SELECTED;
            }
            default: {
                throw new IllegalStateException(("Unexpected internal result: " + v).toString());
            }
        }
    }

    public static final q access$getDUMMY_PROCESS_RESULT_FUNCTION$p() {
        return p.a;
    }

    public static final N access$getNO_RESULT$p() {
        return p.e;
    }

    public static final N access$getSTATE_CANCELLED$p() {
        return p.d;
    }

    public static final N access$getSTATE_COMPLETED$p() {
        return p.c;
    }

    public static final N access$getSTATE_REG$p() {
        return p.b;
    }

    public static final boolean access$tryResume(r r0, l l0) {
        Object object0 = r0.tryResume(L.INSTANCE, null, l0);
        if(object0 == null) {
            return false;
        }
        r0.completeResume(object0);
        return true;
    }

    public static final N getPARAM_CLAUSE_0() {
        return p.f;
    }

    public static final Object select(l l0, d d0) {
        m m0 = new m(d0.getContext());
        l0.invoke(m0);
        return m0.doSelect(d0);
    }
}

