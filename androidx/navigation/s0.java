package androidx.navigation;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.jvm.internal.A;

public class s0 extends t0 {
    public final Class b;

    public s0(Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(true);
        if(!Serializable.class.isAssignableFrom(class0)) {
            throw new IllegalArgumentException((class0 + " does not implement Serializable.").toString());
        }
        if(class0.isEnum()) {
            throw new IllegalArgumentException((class0 + " is an Enum. You should use EnumType instead.").toString());
        }
        this.b = class0;
    }

    public s0(boolean z, Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(z);
        if(!Serializable.class.isAssignableFrom(class0)) {
            throw new IllegalArgumentException((class0 + " does not implement Serializable.").toString());
        }
        this.b = class0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof s0 ? A.areEqual(this.b, ((s0)object0).b) : false;
    }

    public Serializable get(Bundle bundle0, String s) {
        return (Serializable)a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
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

    public Serializable parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        throw new UnsupportedOperationException("Serializables don\'t support default values.");
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public void put(Bundle bundle0, String s, Serializable serializable0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(serializable0, "value");
        this.b.cast(serializable0);
        bundle0.putSerializable(s, serializable0);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Serializable)object0));
    }
}

