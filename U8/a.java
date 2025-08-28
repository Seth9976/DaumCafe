package u8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.u;

public class a {
    public final k a;
    public final u b;
    public final u c;
    public final u d;
    public final u e;
    public final u f;
    public final u g;
    public final u h;
    public final u i;
    public final u j;
    public final u k;
    public final u l;
    public final u m;
    public final u n;
    public final u o;
    public final u p;

    public a(k k0, u u0, u u1, u u2, u u3, u u4, u u5, u u6, u u7, u u8, u u9, u u10, u u11, u u12, u u13, u u14, u u15) {
        A.checkNotNullParameter(k0, "extensionRegistry");
        A.checkNotNullParameter(u0, "packageFqName");
        A.checkNotNullParameter(u1, "constructorAnnotation");
        A.checkNotNullParameter(u2, "classAnnotation");
        A.checkNotNullParameter(u3, "functionAnnotation");
        A.checkNotNullParameter(u5, "propertyAnnotation");
        A.checkNotNullParameter(u6, "propertyGetterAnnotation");
        A.checkNotNullParameter(u7, "propertySetterAnnotation");
        A.checkNotNullParameter(u11, "enumEntryAnnotation");
        A.checkNotNullParameter(u12, "compileTimeValue");
        A.checkNotNullParameter(u13, "parameterAnnotation");
        A.checkNotNullParameter(u14, "typeAnnotation");
        A.checkNotNullParameter(u15, "typeParameterAnnotation");
        super();
        this.a = k0;
        this.b = u1;
        this.c = u2;
        this.d = u3;
        this.e = u4;
        this.f = u5;
        this.g = u6;
        this.h = u7;
        this.i = u8;
        this.j = u9;
        this.k = u10;
        this.l = u11;
        this.m = u12;
        this.n = u13;
        this.o = u14;
        this.p = u15;
    }

    public final u getClassAnnotation() {
        return this.c;
    }

    public final u getCompileTimeValue() {
        return this.m;
    }

    public final u getConstructorAnnotation() {
        return this.b;
    }

    public final u getEnumEntryAnnotation() {
        return this.l;
    }

    public final k getExtensionRegistry() {
        return this.a;
    }

    public final u getFunctionAnnotation() {
        return this.d;
    }

    public final u getFunctionExtensionReceiverAnnotation() {
        return this.e;
    }

    public final u getParameterAnnotation() {
        return this.n;
    }

    public final u getPropertyAnnotation() {
        return this.f;
    }

    public final u getPropertyBackingFieldAnnotation() {
        return this.j;
    }

    public final u getPropertyDelegatedFieldAnnotation() {
        return this.k;
    }

    public final u getPropertyExtensionReceiverAnnotation() {
        return this.i;
    }

    public final u getPropertyGetterAnnotation() {
        return this.g;
    }

    public final u getPropertySetterAnnotation() {
        return this.h;
    }

    public final u getTypeAnnotation() {
        return this.o;
    }

    public final u getTypeParameterAnnotation() {
        return this.p;
    }
}

