package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel.ActionType;

public final class o implements x {
    public static final int $stable;
    public final ActionType a;

    public o(ActionType ocafeLabel$ActionType0) {
        A.checkNotNullParameter(ocafeLabel$ActionType0, "action");
        super();
        this.a = ocafeLabel$ActionType0;
    }

    public final ActionType component1() {
        return this.a;
    }

    public final o copy(ActionType ocafeLabel$ActionType0) {
        A.checkNotNullParameter(ocafeLabel$ActionType0, "action");
        return new o(ocafeLabel$ActionType0);
    }

    public static o copy$default(o o0, ActionType ocafeLabel$ActionType0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeLabel$ActionType0 = o0.a;
        }
        return o0.copy(ocafeLabel$ActionType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? this.a == ((o)object0).a : false;
    }

    public final ActionType getAction() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Label(action=" + this.a + ")";
    }
}

