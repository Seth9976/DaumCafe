package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.l;
import java.util.Set;
import kotlin.collections.S0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import m8.b;

public final class ClassDeserializer {
    public static final j Companion;
    public final n a;
    public final x b;
    public static final Set c;

    static {
        ClassDeserializer.Companion = new j(null);
        ClassDeserializer.c = S0.setOf(c.topLevel(r.cloneable.toSafe()));
    }

    public ClassDeserializer(n n0) {
        A.checkNotNullParameter(n0, "components");
        super();
        this.a = n0;
        this.b = ((v)n0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                ClassDeserializer.this = classDeserializer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final f invoke(i i0) {
                A.checkNotNullParameter(i0, "key");
                return ClassDeserializer.access$createClass(ClassDeserializer.this, i0);
            }
        });
    }

    public static final f access$createClass(ClassDeserializer classDeserializer0, i i0) {
        classDeserializer0.getClass();
        c c0 = i0.getClassId();
        n n0 = classDeserializer0.a;
        for(Object object0: n0.getFictitiousClassDescriptorFactories()) {
            f f0 = ((c8.c)object0).createClass(c0);
            if(f0 != null) {
                return f0;
            }
            if(false) {
                break;
            }
        }
        if(!ClassDeserializer.c.contains(c0)) {
            g g0 = i0.getClassData();
            if(g0 == null) {
                g0 = n0.getClassDataFinder().findClassData(c0);
                if(g0 != null) {
                    goto label_15;
                }
            }
            else {
            label_15:
                m8.g g1 = g0.component1();
                ProtoBuf.Class protoBuf$Class0 = g0.component2();
                b b0 = g0.component3();
                o0 o00 = g0.component4();
                c c1 = c0.getOuterClassId();
                if(c1 == null) {
                    d d0 = c0.getPackageFqName();
                    A.checkNotNullExpressionValue(d0, "classId.packageFqName");
                    for(Object object1: b0.packageFragments(n0.getPackageFragmentProvider(), d0)) {
                        if(!(((Z)object1) instanceof s)) {
                            goto label_39;
                        }
                        kotlin.reflect.jvm.internal.impl.name.i i2 = c0.getShortClassName();
                        A.checkNotNullExpressionValue(i2, "classId.shortClassName");
                        if(!((s)(((Z)object1))).hasTopLevelClass(i2)) {
                            continue;
                        }
                        goto label_39;
                    }
                    object1 = null;
                label_39:
                    if(((Z)object1) != null) {
                        ProtoBuf.TypeTable protoBuf$TypeTable0 = protoBuf$Class0.getTypeTable();
                        A.checkNotNullExpressionValue(protoBuf$TypeTable0, "classProto.typeTable");
                        m8.l l0 = new m8.l(protoBuf$TypeTable0);
                        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = protoBuf$Class0.getVersionRequirementTable();
                        A.checkNotNullExpressionValue(protoBuf$VersionRequirementTable0, "classProto.versionRequirementTable");
                        m8.n n1 = m8.n.Companion.create(protoBuf$VersionRequirementTable0);
                        return new DeserializedClassDescriptor(classDeserializer0.a.createContext(((Z)object1), g1, l0, n1, b0, null), protoBuf$Class0, g1, b0, o00);
                    }
                }
                else {
                    f f1 = ClassDeserializer.deserializeClass$default(classDeserializer0, c1, null, 2, null);
                    DeserializedClassDescriptor deserializedClassDescriptor0 = f1 instanceof DeserializedClassDescriptor ? ((DeserializedClassDescriptor)f1) : null;
                    if(deserializedClassDescriptor0 != null) {
                        kotlin.reflect.jvm.internal.impl.name.i i1 = c0.getShortClassName();
                        A.checkNotNullExpressionValue(i1, "classId.shortClassName");
                        if(deserializedClassDescriptor0.hasNestedClass$deserialization(i1)) {
                            return new DeserializedClassDescriptor(deserializedClassDescriptor0.getC(), protoBuf$Class0, g1, b0, o00);
                        }
                    }
                }
            }
        }
        return null;
    }

    public final f deserializeClass(c c0, g g0) {
        A.checkNotNullParameter(c0, "classId");
        i i0 = new i(c0, g0);
        return (f)this.b.invoke(i0);
    }

    public static f deserializeClass$default(ClassDeserializer classDeserializer0, c c0, g g0, int v, Object object0) {
        if((v & 2) != 0) {
            g0 = null;
        }
        return classDeserializer0.deserializeClass(c0, g0);
    }
}

