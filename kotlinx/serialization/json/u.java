package kotlinx.serialization.json;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.json.internal.b0;

public final class u extends H {
    public final boolean b;
    public final r c;
    public final String d;

    public u(Object object0, boolean z, r r0) {
        A.checkNotNullParameter(object0, "body");
        super(null);
        this.b = z;
        this.c = r0;
        this.d = object0.toString();
        if(r0 != null && !r0.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public u(Object object0, boolean z, r r0, int v, s s0) {
        if((v & 4) != 0) {
            r0 = null;
        }
        this(object0, z, r0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return u.class == class0 && this.isString() == ((u)object0).isString() ? A.areEqual(this.getContent(), ((u)object0).getContent()) : false;
        }
        return false;
    }

    public final r getCoerceToInlineType$kotlinx_serialization_json() {
        return this.c;
    }

    @Override  // kotlinx.serialization.json.H
    public String getContent() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.getContent().hashCode() + Boolean.hashCode(this.isString()) * 0x1F;
    }

    @Override  // kotlinx.serialization.json.H
    public boolean isString() {
        return this.b;
    }

    @Override  // kotlinx.serialization.json.H
    public String toString() {
        if(this.isString()) {
            StringBuilder stringBuilder0 = new StringBuilder();
            b0.printQuoted(stringBuilder0, this.getContent());
            String s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "toString(...)");
            return s;
        }
        return this.getContent();
    }
}

