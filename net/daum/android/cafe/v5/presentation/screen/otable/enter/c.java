package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;

public final class c extends g {
    public static final int $stable;
    public final TableRestrictedType a;

    public c(TableRestrictedType tableRestrictedType0) {
        A.checkNotNullParameter(tableRestrictedType0, "restrictedType");
        super(null);
        this.a = tableRestrictedType0;
    }

    public final TableRestrictedType component1() {
        return this.a;
    }

    public final c copy(TableRestrictedType tableRestrictedType0) {
        A.checkNotNullParameter(tableRestrictedType0, "restrictedType");
        return new c(tableRestrictedType0);
    }

    public static c copy$default(c c0, TableRestrictedType tableRestrictedType0, int v, Object object0) {
        if((v & 1) != 0) {
            tableRestrictedType0 = c0.a;
        }
        return c0.copy(tableRestrictedType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? this.a == ((c)object0).a : false;
    }

    public final TableRestrictedType getRestrictedType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Restricted(restrictedType=" + this.a + ")";
    }
}

