package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.u;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.types.L;
import m8.j;

public final class c implements a {
    public final u8.a a;
    public final e b;

    public c(U u0, NotFoundClasses notFoundClasses0, u8.a a0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(a0, "protocol");
        super();
        this.a = a0;
        this.b = new e(u0, notFoundClasses0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public Object loadAnnotationDefaultValue(F f0, ProtoBuf.Property protoBuf$Property0, L l0) {
        return this.loadAnnotationDefaultValue(f0, protoBuf$Property0, l0);
    }

    public g loadAnnotationDefaultValue(F f0, ProtoBuf.Property protoBuf$Property0, L l0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(l0, "expectedType");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadCallableAnnotations(F f0, E e0, AnnotatedCallableKind annotatedCallableKind0) {
        List list0;
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(e0, "proto");
        A.checkNotNullParameter(annotatedCallableKind0, "kind");
        u8.a a0 = this.a;
        if(e0 instanceof ProtoBuf.Constructor) {
            list0 = (List)((ProtoBuf.Constructor)e0).getExtension(a0.getConstructorAnnotation());
        }
        else if(e0 instanceof ProtoBuf.Function) {
            list0 = (List)((ProtoBuf.Function)e0).getExtension(a0.getFunctionAnnotation());
        }
        else if(e0 instanceof ProtoBuf.Property) {
            switch(b.$EnumSwitchMapping$0[annotatedCallableKind0.ordinal()]) {
                case 1: {
                    list0 = (List)((ProtoBuf.Property)e0).getExtension(a0.getPropertyAnnotation());
                    break;
                }
                case 2: {
                    list0 = (List)((ProtoBuf.Property)e0).getExtension(a0.getPropertyGetterAnnotation());
                    break;
                }
                case 3: {
                    list0 = (List)((ProtoBuf.Property)e0).getExtension(a0.getPropertySetterAnnotation());
                    break;
                }
                default: {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
            }
        }
        else {
            throw new IllegalStateException(("Unknown message: " + e0).toString());
        }
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), f0.getNameResolver()));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadClassAnnotations(D d0) {
        A.checkNotNullParameter(d0, "container");
        List list0 = (List)d0.getClassProto().getExtension(this.a.getClassAnnotation());
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), d0.getNameResolver()));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadEnumEntryAnnotations(F f0, ProtoBuf.EnumEntry protoBuf$EnumEntry0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$EnumEntry0, "proto");
        List list0 = (List)protoBuf$EnumEntry0.getExtension(this.a.getEnumEntryAnnotation());
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), f0.getNameResolver()));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadExtensionReceiverParameterAnnotations(F f0, E e0, AnnotatedCallableKind annotatedCallableKind0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(e0, "proto");
        A.checkNotNullParameter(annotatedCallableKind0, "kind");
        List list0 = null;
        u8.a a0 = this.a;
        if(e0 instanceof ProtoBuf.Function) {
            u u0 = a0.getFunctionExtensionReceiverAnnotation();
            if(u0 == null) {
                goto label_16;
            }
            list0 = (List)((ProtoBuf.Function)e0).getExtension(u0);
        }
        else if(e0 instanceof ProtoBuf.Property) {
            switch(b.$EnumSwitchMapping$0[annotatedCallableKind0.ordinal()]) {
                case 1: 
                case 2: 
                case 3: {
                    u u1 = a0.getPropertyExtensionReceiverAnnotation();
                    if(u1 != null) {
                        list0 = (List)((ProtoBuf.Property)e0).getExtension(u1);
                    }
                    break;
                }
                default: {
                    throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + annotatedCallableKind0).toString());
                }
            }
        }
        else {
            throw new IllegalStateException(("Unknown message: " + e0).toString());
        }
    label_16:
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), f0.getNameResolver()));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadPropertyBackingFieldAnnotations(F f0, ProtoBuf.Property protoBuf$Property0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        u u0 = this.a.getPropertyBackingFieldAnnotation();
        List list0 = u0 == null ? null : ((List)protoBuf$Property0.getExtension(u0));
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), f0.getNameResolver()));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public Object loadPropertyConstant(F f0, ProtoBuf.Property protoBuf$Property0, L l0) {
        return this.loadPropertyConstant(f0, protoBuf$Property0, l0);
    }

    public g loadPropertyConstant(F f0, ProtoBuf.Property protoBuf$Property0, L l0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(l0, "expectedType");
        Value protoBuf$Annotation$Argument$Value0 = (Value)j.getExtensionOrNull(protoBuf$Property0, this.a.getCompileTimeValue());
        return protoBuf$Annotation$Argument$Value0 == null ? null : this.b.resolveValue(l0, protoBuf$Annotation$Argument$Value0, f0.getNameResolver());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadPropertyDelegateFieldAnnotations(F f0, ProtoBuf.Property protoBuf$Property0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        u u0 = this.a.getPropertyDelegatedFieldAnnotation();
        List list0 = u0 == null ? null : ((List)protoBuf$Property0.getExtension(u0));
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), f0.getNameResolver()));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadTypeAnnotations(ProtoBuf.Type protoBuf$Type0, m8.g g0) {
        A.checkNotNullParameter(protoBuf$Type0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        List list0 = (List)protoBuf$Type0.getExtension(this.a.getTypeAnnotation());
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), g0));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadTypeParameterAnnotations(ProtoBuf.TypeParameter protoBuf$TypeParameter0, m8.g g0) {
        A.checkNotNullParameter(protoBuf$TypeParameter0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        List list0 = (List)protoBuf$TypeParameter0.getExtension(this.a.getTypeParameterAnnotation());
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), g0));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public List loadValueParameterAnnotations(F f0, E e0, AnnotatedCallableKind annotatedCallableKind0, int v, ProtoBuf.ValueParameter protoBuf$ValueParameter0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(e0, "callableProto");
        A.checkNotNullParameter(annotatedCallableKind0, "kind");
        A.checkNotNullParameter(protoBuf$ValueParameter0, "proto");
        List list0 = (List)protoBuf$ValueParameter0.getExtension(this.a.getParameterAnnotation());
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), f0.getNameResolver()));
        }
        return list1;
    }
}

