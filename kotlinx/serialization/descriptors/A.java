package kotlinx.serialization.descriptors;

import B.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class a {
    public final String a;
    public boolean b;
    public List c;
    public final ArrayList d;
    public final HashSet e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;

    public a(String s) {
        A.checkNotNullParameter(s, "serialName");
        super();
        this.a = s;
        this.c = h0.emptyList();
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    public final void element(String s, r r0, List list0, boolean z) {
        A.checkNotNullParameter(s, "elementName");
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(list0, "annotations");
        if(this.e.add(s)) {
            this.d.add(s);
            this.f.add(r0);
            this.g.add(list0);
            this.h.add(Boolean.valueOf(z));
            return;
        }
        StringBuilder stringBuilder0 = e.y("Element with name \'", s, "\' is already registered in ");
        stringBuilder0.append(this.a);
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static void element$default(a a0, String s, r r0, List list0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 8) != 0) {
            z = false;
        }
        a0.element(s, r0, list0, z);
    }

    public final List getAnnotations() {
        return this.c;
    }

    public static void getAnnotations$annotations() {
    }

    public final List getElementAnnotations$kotlinx_serialization_core() {
        return this.g;
    }

    public final List getElementDescriptors$kotlinx_serialization_core() {
        return this.f;
    }

    public final List getElementNames$kotlinx_serialization_core() {
        return this.d;
    }

    public final List getElementOptionality$kotlinx_serialization_core() {
        return this.h;
    }

    public final String getSerialName() {
        return this.a;
    }

    public final boolean isNullable() {
        return this.b;
    }

    @f
    public static void isNullable$annotations() {
    }

    public final void setAnnotations(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.c = list0;
    }

    public final void setNullable(boolean z) {
        this.b = z;
    }
}

