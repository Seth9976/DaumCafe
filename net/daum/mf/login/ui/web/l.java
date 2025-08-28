package net.daum.mf.login.ui.web;

import kotlin.jvm.internal.A;
import net.daum.mf.login.model.DaumLoginMailCreationResult;

public final class l implements m {
    public final DaumLoginMailCreationResult a;

    public l(DaumLoginMailCreationResult daumLoginMailCreationResult0) {
        A.checkNotNullParameter(daumLoginMailCreationResult0, "result");
        super();
        this.a = daumLoginMailCreationResult0;
    }

    public final DaumLoginMailCreationResult component1() {
        return this.a;
    }

    public final l copy(DaumLoginMailCreationResult daumLoginMailCreationResult0) {
        A.checkNotNullParameter(daumLoginMailCreationResult0, "result");
        return new l(daumLoginMailCreationResult0);
    }

    public static l copy$default(l l0, DaumLoginMailCreationResult daumLoginMailCreationResult0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginMailCreationResult0 = l0.a;
        }
        return l0.copy(daumLoginMailCreationResult0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? A.areEqual(this.a, ((l)object0).a) : false;
    }

    public final DaumLoginMailCreationResult getResult() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Success(result=" + this.a + ")";
    }
}

