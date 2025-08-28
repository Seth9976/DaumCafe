package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import Z7.q;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.A0;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import kotlin.reflect.jvm.internal.impl.resolve.constants.D;
import kotlin.reflect.jvm.internal.impl.resolve.constants.E;
import kotlin.reflect.jvm.internal.impl.resolve.constants.G;
import kotlin.reflect.jvm.internal.impl.resolve.constants.a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.j;
import kotlin.reflect.jvm.internal.impl.resolve.constants.m;
import kotlin.reflect.jvm.internal.impl.resolve.constants.o;
import kotlin.reflect.jvm.internal.impl.resolve.constants.x;
import kotlin.reflect.jvm.internal.impl.resolve.constants.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import v8.i;

public final class e {
    public final U a;
    public final NotFoundClasses b;

    public e(U u0, NotFoundClasses notFoundClasses0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        super();
        this.a = u0;
        this.b = notFoundClasses0;
    }

    public final boolean a(g g0, L l0, Value protoBuf$Annotation$Argument$Value0) {
        Type protoBuf$Annotation$Argument$Value$Type0 = protoBuf$Annotation$Argument$Value0.getType();
        int v = protoBuf$Annotation$Argument$Value$Type0 == null ? -1 : d.$EnumSwitchMapping$0[protoBuf$Annotation$Argument$Value$Type0.ordinal()];
        if(v != 10) {
            U u0 = this.a;
            if(v != 13) {
                return A.areEqual(g0.getType(u0), l0);
            }
            if(!(g0 instanceof b) || ((List)((b)g0).getValue()).size() != protoBuf$Annotation$Argument$Value0.getArrayElementList().size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + g0).toString());
            }
            L l1 = u0.getBuiltIns().getArrayElementType(l0);
            A.checkNotNullExpressionValue(l1, "builtIns.getArrayElementType(expectedType)");
            q q0 = h0.getIndices(((Collection)((b)g0).getValue()));
            if(!(q0 instanceof Collection) || !((Collection)q0).isEmpty()) {
                Iterator iterator0 = q0.iterator();
                while(iterator0.hasNext()) {
                    int v1 = ((A0)iterator0).nextInt();
                    g g1 = (g)((List)((b)g0).getValue()).get(v1);
                    Value protoBuf$Annotation$Argument$Value1 = protoBuf$Annotation$Argument$Value0.getArrayElement(v1);
                    A.checkNotNullExpressionValue(protoBuf$Annotation$Argument$Value1, "value.getArrayElement(i)");
                    if(!this.a(g1, l1, protoBuf$Annotation$Argument$Value1)) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return true;
        }
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        f f0 = h0 instanceof f ? ((f)h0) : null;
        return f0 == null || n.isKClass(f0);
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.d deserializeAnnotation(ProtoBuf.Annotation protoBuf$Annotation0, m8.g g0) {
        A.checkNotNullParameter(protoBuf$Annotation0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        c c0 = B.getClassId(g0, protoBuf$Annotation0.getId());
        f f0 = FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.a, c0, this.b);
        Map map0 = G0.emptyMap();
        if(protoBuf$Annotation0.getArgumentCount() != 0 && !i.isError(f0) && kotlin.reflect.jvm.internal.impl.resolve.f.isAnnotationClass(f0)) {
            Collection collection0 = f0.getConstructors();
            A.checkNotNullExpressionValue(collection0, "annotationClass.constructors");
            kotlin.reflect.jvm.internal.impl.descriptors.e e0 = (kotlin.reflect.jvm.internal.impl.descriptors.e)s0.singleOrNull(collection0);
            if(e0 != null) {
                List list0 = ((F)e0).getValueParameters();
                A.checkNotNullExpressionValue(list0, "constructor.valueParameters");
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(list0, 10, 16));
                for(Object object0: list0) {
                    linkedHashMap0.put(((r)(((z0)object0))).getName(), object0);
                }
                List list1 = protoBuf$Annotation0.getArgumentList();
                A.checkNotNullExpressionValue(list1, "proto.argumentList");
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: list1) {
                    Argument protoBuf$Annotation$Argument0 = (Argument)object1;
                    A.checkNotNullExpressionValue(protoBuf$Annotation$Argument0, "it");
                    z0 z00 = (z0)linkedHashMap0.get(B.getName(g0, protoBuf$Annotation$Argument0.getNameId()));
                    g g1 = null;
                    if(z00 != null) {
                        kotlin.reflect.jvm.internal.impl.name.i i0 = B.getName(g0, protoBuf$Annotation$Argument0.getNameId());
                        L l0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.j0)z00).getType();
                        A.checkNotNullExpressionValue(l0, "parameter.type");
                        Value protoBuf$Annotation$Argument$Value0 = protoBuf$Annotation$Argument0.getValue();
                        A.checkNotNullExpressionValue(protoBuf$Annotation$Argument$Value0, "proto.value");
                        g g2 = this.resolveValue(l0, protoBuf$Annotation$Argument$Value0, g0);
                        if(this.a(g2, l0, protoBuf$Annotation$Argument$Value0)) {
                            g1 = g2;
                        }
                        if(g1 == null) {
                            g1 = m.Companion.create("Unexpected argument value: actual type " + protoBuf$Annotation$Argument$Value0.getType() + " != expected type " + l0);
                        }
                        g1 = new Pair(i0, g1);
                    }
                    if(g1 != null) {
                        arrayList0.add(g1);
                    }
                }
                map0 = G0.toMap(arrayList0);
            }
        }
        return new kotlin.reflect.jvm.internal.impl.descriptors.annotations.e(f0.getDefaultType(), map0, o0.NO_SOURCE);
    }

    public final g resolveValue(L l0, Value protoBuf$Annotation$Argument$Value0, m8.g g0) {
        A.checkNotNullParameter(l0, "expectedType");
        A.checkNotNullParameter(protoBuf$Annotation$Argument$Value0, "value");
        A.checkNotNullParameter(g0, "nameResolver");
        Boolean boolean0 = m8.f.IS_UNSIGNED.get(protoBuf$Annotation$Argument$Value0.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_UNSIGNED.get(value.flags)");
        boolean z = boolean0.booleanValue();
        Type protoBuf$Annotation$Argument$Value$Type0 = protoBuf$Annotation$Argument$Value0.getType();
        switch((protoBuf$Annotation$Argument$Value$Type0 == null ? -1 : d.$EnumSwitchMapping$0[protoBuf$Annotation$Argument$Value$Type0.ordinal()])) {
            case 1: {
                int v = (byte)(((int)protoBuf$Annotation$Argument$Value0.getIntValue()));
                return z ? new D(((byte)v)) : new kotlin.reflect.jvm.internal.impl.resolve.constants.d(((byte)v));
            }
            case 2: {
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.e(((char)(((int)protoBuf$Annotation$Argument$Value0.getIntValue()))));
            }
            case 3: {
                int v1 = (short)(((int)protoBuf$Annotation$Argument$Value0.getIntValue()));
                return z ? new G(((short)v1)) : new kotlin.reflect.jvm.internal.impl.resolve.constants.B(((short)v1));
            }
            case 4: {
                int v2 = (int)protoBuf$Annotation$Argument$Value0.getIntValue();
                return z ? new E(v2) : new o(v2);
            }
            case 5: {
                long v3 = protoBuf$Annotation$Argument$Value0.getIntValue();
                return z ? new kotlin.reflect.jvm.internal.impl.resolve.constants.F(v3) : new y(v3);
            }
            case 6: {
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.n(protoBuf$Annotation$Argument$Value0.getFloatValue());
            }
            case 7: {
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.i(protoBuf$Annotation$Argument$Value0.getDoubleValue());
            }
            case 8: {
                return protoBuf$Annotation$Argument$Value0.getIntValue() == 0L ? new kotlin.reflect.jvm.internal.impl.resolve.constants.c(false) : new kotlin.reflect.jvm.internal.impl.resolve.constants.c(true);
            }
            case 9: {
                return new C(g0.getString(protoBuf$Annotation$Argument$Value0.getStringValue()));
            }
            case 10: {
                return new x(B.getClassId(g0, protoBuf$Annotation$Argument$Value0.getClassId()), protoBuf$Annotation$Argument$Value0.getArrayDimensionCount());
            }
            case 11: {
                return new j(B.getClassId(g0, protoBuf$Annotation$Argument$Value0.getClassId()), B.getName(g0, protoBuf$Annotation$Argument$Value0.getEnumValueId()));
            }
            case 12: {
                ProtoBuf.Annotation protoBuf$Annotation0 = protoBuf$Annotation$Argument$Value0.getAnnotation();
                A.checkNotNullExpressionValue(protoBuf$Annotation0, "value.annotation");
                return new a(this.deserializeAnnotation(protoBuf$Annotation0, g0));
            }
            case 13: {
                kotlin.reflect.jvm.internal.impl.resolve.constants.h h0 = kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE;
                List list0 = protoBuf$Annotation$Argument$Value0.getArrayElementList();
                A.checkNotNullExpressionValue(list0, "value.arrayElementList");
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    T t0 = this.a.getBuiltIns().getAnyType();
                    A.checkNotNullExpressionValue(t0, "builtIns.anyType");
                    A.checkNotNullExpressionValue(((Value)object0), "it");
                    arrayList0.add(this.resolveValue(t0, ((Value)object0), g0));
                }
                return h0.createArrayValue(arrayList0, l0);
            }
            default: {
                throw new IllegalStateException(("Unsupported annotation argument type: " + protoBuf$Annotation$Argument$Value0.getType() + " (expected " + l0 + ')').toString());
            }
        }
    }
}

