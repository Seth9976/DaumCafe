package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.B;
import kotlin.reflect.jvm.internal.impl.resolve.constants.D;
import kotlin.reflect.jvm.internal.impl.resolve.constants.F;
import kotlin.reflect.jvm.internal.impl.resolve.constants.G;
import kotlin.reflect.jvm.internal.impl.resolve.constants.d;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.m;
import kotlin.reflect.jvm.internal.impl.resolve.constants.y;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.e;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.text.T;
import o8.h;

public final class o extends AbstractBinaryClassAnnotationAndConstantLoader {
    public final U c;
    public final NotFoundClasses d;
    public final e e;
    public h f;

    public o(U u0, NotFoundClasses notFoundClasses0, E e0, L l0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(l0, "kotlinClassFinder");
        super(e0, l0);
        this.c = u0;
        this.d = notFoundClasses0;
        this.e = new e(u0, notFoundClasses0);
        this.f = h.INSTANCE;
    }

    public static final g access$createConstant(o o0, i i0, Object object0) {
        g g0 = kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createConstantValue(object0, o0.c);
        return g0 == null ? m.Companion.create("Unsupported annotation argument: " + i0) : g0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.h
    public final n f(c c0, o0 o00, List list0) {
        A.checkNotNullParameter(c0, "annotationClassId");
        A.checkNotNullParameter(o00, "source");
        A.checkNotNullParameter(list0, "result");
        return new n(this, FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.c, c0, this.d), c0, list0, o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.h
    public h getJvmMetadataVersion() {
        return this.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader
    public Object loadConstant(String s, Object object0) {
        A.checkNotNullParameter(s, "desc");
        A.checkNotNullParameter(object0, "initializer");
        boolean z = false;
        if(T.contains$default("ZBCS", s, false, 2, null)) {
            int v = (int)(((Integer)object0));
            switch(s) {
                case "B": {
                    return kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createConstantValue(((byte)v), this.c);
                }
                case "C": {
                    return kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createConstantValue(Character.valueOf(((char)v)), this.c);
                }
                case "S": {
                    return kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createConstantValue(((short)v), this.c);
                }
                case "Z": {
                    if(v != 0) {
                        z = true;
                    }
                    return kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createConstantValue(Boolean.valueOf(z), this.c);
                }
                default: {
                    throw new AssertionError(s);
                }
            }
        }
        return kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createConstantValue(object0, this.c);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.h
    public Object loadTypeAnnotation(ProtoBuf.Annotation protoBuf$Annotation0, m8.g g0) {
        A.checkNotNullParameter(protoBuf$Annotation0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        return this.e.deserializeAnnotation(protoBuf$Annotation0, g0);
    }

    public void setJvmMetadataVersion(h h0) {
        A.checkNotNullParameter(h0, "<set-?>");
        this.f = h0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader
    public Object transformToUnsignedConstant(Object object0) {
        A.checkNotNullParameter(((g)object0), "constant");
        if(((g)object0) instanceof d) {
            return new D(((Number)((d)(((g)object0))).getValue()).byteValue());
        }
        if(((g)object0) instanceof B) {
            return new G(((Number)((B)(((g)object0))).getValue()).shortValue());
        }
        if(((g)object0) instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.o) {
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.E(((Number)((kotlin.reflect.jvm.internal.impl.resolve.constants.o)(((g)object0))).getValue()).intValue());
        }
        return ((g)object0) instanceof y ? new F(((Number)((y)(((g)object0))).getValue()).longValue()) : ((g)object0);
    }
}

