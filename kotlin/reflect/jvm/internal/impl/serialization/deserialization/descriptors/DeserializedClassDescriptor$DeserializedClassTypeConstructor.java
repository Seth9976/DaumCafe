package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.b;
import m8.k;

public final class DeserializedClassDescriptor.DeserializedClassTypeConstructor extends b {
    public final y c;
    public final DeserializedClassDescriptor d;

    public DeserializedClassDescriptor.DeserializedClassTypeConstructor(DeserializedClassDescriptor deserializedClassDescriptor0) {
        this.d = deserializedClassDescriptor0;
        super(deserializedClassDescriptor0.getC().getStorageManager());
        this.c = ((v)deserializedClassDescriptor0.getC().getStorageManager()).createLazyValue(new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return TypeParameterUtilsKt.computeConstructorTypeParameters(DeserializedClassDescriptor.this);
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final Collection b() {
        String s1;
        DeserializedClassDescriptor deserializedClassDescriptor0 = this.d;
        Iterable iterable0 = k.supertypes(deserializedClassDescriptor0.getClassProto(), deserializedClassDescriptor0.getC().getTypeTable());
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(deserializedClassDescriptor0.getC().getTypeDeserializer().type(((ProtoBuf.Type)object0)));
        }
        Iterable iterable1 = s0.plus(arrayList0, deserializedClassDescriptor0.getC().getComponents().getAdditionalClassPartsProvider().getSupertypes(deserializedClassDescriptor0));
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: iterable1) {
            h h0 = ((L)object1).getConstructor().getDeclarationDescriptor();
            Y y0 = h0 instanceof Y ? ((Y)h0) : null;
            if(y0 != null) {
                arrayList1.add(y0);
            }
        }
        if(!arrayList1.isEmpty()) {
            u u0 = deserializedClassDescriptor0.getC().getComponents().getErrorReporter();
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
            for(Object object2: arrayList1) {
                Y y1 = (Y)object2;
                c c0 = DescriptorUtilsKt.getClassId(y1);
                if(c0 == null) {
                    s1 = y1.getName().asString();
                }
                else {
                    d d0 = c0.asSingleFqName();
                    if(d0 != null) {
                        String s = d0.asString();
                        if(s != null) {
                            s1 = s;
                        }
                    }
                }
                arrayList2.add(s1);
            }
            u0.reportIncompleteHierarchy(deserializedClassDescriptor0, arrayList2);
        }
        return s0.toList(iterable1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final t0 e() {
        return kotlin.reflect.jvm.internal.impl.descriptors.s0.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public f getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public h getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    public DeserializedClassDescriptor getDeclarationDescriptor() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public List getParameters() {
        return (List)this.c.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public boolean isDenotable() {
        return true;
    }

    @Override
    public String toString() {
        String s = this.d.getName().toString();
        A.checkNotNullExpressionValue(s, "name.toString()");
        return s;
    }
}

