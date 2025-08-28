package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.jvm.internal.A;

public final class q0 extends t0 {
    public final Class b;

    public q0(Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(true);
        if(!Parcelable.class.isAssignableFrom(class0) && !Serializable.class.isAssignableFrom(class0)) {
            throw new IllegalArgumentException((class0 + " does not implement Parcelable or Serializable.").toString());
        }
        this.b = class0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return A.areEqual(q0.class, class0) ? A.areEqual(this.b, ((q0)object0).b) : false;
        }
        return false;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        String s = this.b.getName();
        A.checkNotNullExpressionValue(s, "type.name");
        return s;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        throw new UnsupportedOperationException("Parcelables don\'t support default values.");
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        this.b.cast(object0);
        if(object0 == null || object0 instanceof Parcelable) {
            bundle0.putParcelable(s, ((Parcelable)object0));
        }
        else if(object0 instanceof Serializable) {
            bundle0.putSerializable(s, ((Serializable)object0));
        }
    }
}

