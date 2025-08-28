package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.S0;
import kotlin.collections.U0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.C;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

public final class a extends C {
    public final TypeUsage d;
    public final JavaTypeFlexibility e;
    public final boolean f;
    public final boolean g;
    public final Set h;
    public final T i;

    public a(TypeUsage typeUsage0, JavaTypeFlexibility javaTypeFlexibility0, boolean z, boolean z1, Set set0, T t0) {
        A.checkNotNullParameter(typeUsage0, "howThisTypeIsUsed");
        A.checkNotNullParameter(javaTypeFlexibility0, "flexibility");
        super(typeUsage0, set0, t0);
        this.d = typeUsage0;
        this.e = javaTypeFlexibility0;
        this.f = z;
        this.g = z1;
        this.h = set0;
        this.i = t0;
    }

    public a(TypeUsage typeUsage0, JavaTypeFlexibility javaTypeFlexibility0, boolean z, boolean z1, Set set0, T t0, int v, s s0) {
        if((v & 2) != 0) {
            javaTypeFlexibility0 = JavaTypeFlexibility.INFLEXIBLE;
        }
        this(typeUsage0, javaTypeFlexibility0, ((v & 4) == 0 ? z : false), ((v & 8) == 0 ? z1 : false), ((v & 16) == 0 ? set0 : null), ((v & 0x20) == 0 ? t0 : null));
    }

    public final a copy(TypeUsage typeUsage0, JavaTypeFlexibility javaTypeFlexibility0, boolean z, boolean z1, Set set0, T t0) {
        A.checkNotNullParameter(typeUsage0, "howThisTypeIsUsed");
        A.checkNotNullParameter(javaTypeFlexibility0, "flexibility");
        return new a(typeUsage0, javaTypeFlexibility0, z, z1, set0, t0);
    }

    public static a copy$default(a a0, TypeUsage typeUsage0, JavaTypeFlexibility javaTypeFlexibility0, boolean z, boolean z1, Set set0, T t0, int v, Object object0) {
        if((v & 1) != 0) {
            typeUsage0 = a0.d;
        }
        if((v & 2) != 0) {
            javaTypeFlexibility0 = a0.e;
        }
        if((v & 4) != 0) {
            z = a0.f;
        }
        if((v & 8) != 0) {
            z1 = a0.g;
        }
        if((v & 16) != 0) {
            set0 = a0.h;
        }
        if((v & 0x20) != 0) {
            t0 = a0.i;
        }
        return a0.copy(typeUsage0, javaTypeFlexibility0, z, z1, set0, t0);
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.types.C
    public boolean equals(Object object0) {
        return object0 instanceof a ? A.areEqual(((a)object0).getDefaultType(), this.getDefaultType()) && ((a)object0).getHowThisTypeIsUsed() == this.getHowThisTypeIsUsed() && ((a)object0).e == this.e && ((a)object0).f == this.f && ((a)object0).g == this.g : false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.C
    public T getDefaultType() {
        return this.i;
    }

    public final JavaTypeFlexibility getFlexibility() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.C
    public TypeUsage getHowThisTypeIsUsed() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.C
    public Set getVisitedTypeParameters() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.C
    public int hashCode() {
        T t0 = this.getDefaultType();
        int v = t0 == null ? 0 : t0.hashCode();
        int v1 = this.getHowThisTypeIsUsed().hashCode() + v * 0x1F + v;
        int v2 = 0x400 * v + this.e.hashCode() + 0x20 * this.getHowThisTypeIsUsed().hashCode();
        int v3 = v2 * 0x1F + this.f + v2;
        return v3 * 0x1F + this.g + v3;
    }

    public final boolean isForAnnotationParameter() {
        return this.g;
    }

    public final boolean isRaw() {
        return this.f;
    }

    public final a markIsRaw(boolean z) {
        return a.copy$default(this, null, null, z, false, null, null, 59, null);
    }

    @Override
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.d + ", flexibility=" + this.e + ", isRaw=" + this.f + ", isForAnnotationParameter=" + this.g + ", visitedTypeParameters=" + this.h + ", defaultType=" + this.i + ')';
    }

    public a withDefaultType(T t0) {
        return a.copy$default(this, null, null, false, false, null, t0, 0x1F, null);
    }

    public final a withFlexibility(JavaTypeFlexibility javaTypeFlexibility0) {
        A.checkNotNullParameter(javaTypeFlexibility0, "flexibility");
        return a.copy$default(this, null, javaTypeFlexibility0, false, false, null, null, 61, null);
    }

    public a withNewVisitedTypeParameter(v0 v00) {
        A.checkNotNullParameter(v00, "typeParameter");
        return this.getVisitedTypeParameters() == null ? a.copy$default(this, null, null, false, false, S0.setOf(v00), null, 0x2F, null) : a.copy$default(this, null, null, false, false, U0.plus(this.getVisitedTypeParameters(), v00), null, 0x2F, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.C
    public C withNewVisitedTypeParameter(v0 v00) {
        return this.withNewVisitedTypeParameter(v00);
    }
}

