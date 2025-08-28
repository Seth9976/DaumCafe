package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.A;

public final class a implements M {
    public final int a;
    public final Bundle b;

    public a(int v) {
        super();
        this.a = v;
        this.b = new Bundle();
    }

    public final int component1() {
        return this.a;
    }

    public final a copy(int v) {
        return new a(v);
    }

    public static a copy$default(a a0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = a0.a;
        }
        return a0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return A.areEqual(a.class, class0) && this.getActionId() == ((a)object0).getActionId();
        }
        return false;
    }

    @Override  // androidx.navigation.M
    public int getActionId() {
        return this.a;
    }

    @Override  // androidx.navigation.M
    public Bundle getArguments() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.getActionId() + 0x1F;
    }

    @Override
    public String toString() {
        return "ActionOnlyNavDirections(actionId=" + this.getActionId() + ')';
    }
}

