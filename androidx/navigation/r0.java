package androidx.navigation;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.collections.x;
import kotlin.jvm.internal.A;

public final class r0 extends t0 {
    public final Class b;

    public r0(Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(true);
        if(Serializable.class.isAssignableFrom(class0)) {
            try {
                Class class1 = Class.forName(("[L" + class0.getName() + ';'));
                A.checkNotNull(class1, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                this.b = class1;
                return;
            }
            catch(ClassNotFoundException classNotFoundException0) {
                throw new RuntimeException(classNotFoundException0);
            }
        }
        throw new IllegalArgumentException((class0 + " does not implement Serializable.").toString());
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return A.areEqual(r0.class, class0) ? A.areEqual(this.b, ((r0)object0).b) : false;
        }
        return false;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public Serializable[] get(Bundle bundle0, String s) {
        return (Serializable[])a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        String s = this.b.getName();
        A.checkNotNullExpressionValue(s, "arrayType.name");
        return s;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public Serializable[] parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        throw new UnsupportedOperationException("Arrays don\'t support default values.");
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Serializable[])object0));
    }

    public void put(Bundle bundle0, String s, Serializable[] arr_serializable) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        this.b.cast(arr_serializable);
        bundle0.putSerializable(s, ((Serializable)arr_serializable));
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((Serializable[])object0), ((Serializable[])object1));
    }

    public boolean valueEquals(Serializable[] arr_serializable, Serializable[] arr_serializable1) {
        return x.contentDeepEquals(arr_serializable, arr_serializable1);
    }
}

