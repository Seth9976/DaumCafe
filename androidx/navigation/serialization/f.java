package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class f extends androidx.navigation.f {
    public final o0 b;

    public f(Class class0) {
        A.checkNotNullParameter(class0, "type");
        super(true);
        this.b = new o0(class0);
    }

    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public List emptyCollection() {
        return h0.emptyList();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.b, ((f)object0).b) : false;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public List get(Bundle bundle0, String s) {
        Object object0 = a.f(bundle0, "bundle", s, "key", s);
        return object0 instanceof List ? ((List)object0) : null;
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "List<" + this.b.getName() + "}>";
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((List)object0));
    }

    public List parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return f0.listOf(this.b.parseValue(s));
    }

    public List parseValue(String s, List list0) {
        A.checkNotNullParameter(s, "value");
        if(list0 != null) {
            List list1 = s0.plus(list0, this.parseValue(s));
            return list1 == null ? this.parseValue(s) : list1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((List)object0));
    }

    public void put(Bundle bundle0, String s, List list0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putSerializable(s, (list0 == null ? null : new ArrayList(list0)));
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((List)object0));
    }

    public List serializeAsValues(List list0) {
        if(list0 != null) {
            List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(((Enum)object0).toString());
            }
            return list1;
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((List)object0), ((List)object1));
    }

    public boolean valueEquals(List list0, List list1) {
        ArrayList arrayList0 = null;
        ArrayList arrayList1 = list0 == null ? null : new ArrayList(list0);
        if(list1 != null) {
            arrayList0 = new ArrayList(list1);
        }
        return A.areEqual(arrayList1, arrayList0);
    }
}

