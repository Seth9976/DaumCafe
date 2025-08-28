package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import U7.l;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.U0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class DeserializedClassDescriptor.EnumEntryClassDescriptors {
    public final LinkedHashMap a;
    public final x b;
    public final y c;
    public final DeserializedClassDescriptor d;

    public DeserializedClassDescriptor.EnumEntryClassDescriptors(DeserializedClassDescriptor deserializedClassDescriptor0) {
        this.d = deserializedClassDescriptor0;
        super();
        List list0 = deserializedClassDescriptor0.getClassProto().getEnumEntryList();
        A.checkNotNullExpressionValue(list0, "classProto.enumEntryList");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(list0, 10, 16));
        for(Object object0: list0) {
            linkedHashMap0.put(B.getName(deserializedClassDescriptor0.getC().getNameResolver(), ((ProtoBuf.EnumEntry)object0).getName()), object0);
        }
        this.a = linkedHashMap0;
        this.b = ((v)this.d.getC().getStorageManager()).createMemoizedFunctionWithNullableValues(new l(this.d) {
            {
                DeserializedClassDescriptor.EnumEntryClassDescriptors.this = deserializedClassDescriptor$EnumEntryClassDescriptors0;
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final f invoke(i i0) {
                A.checkNotNullParameter(i0, "name");
                ProtoBuf.EnumEntry protoBuf$EnumEntry0 = (ProtoBuf.EnumEntry)DeserializedClassDescriptor.EnumEntryClassDescriptors.access$getEnumEntryProtos$p(DeserializedClassDescriptor.EnumEntryClassDescriptors.this).get(i0);
                if(protoBuf$EnumEntry0 != null) {
                    E e0 = DeserializedClassDescriptor.this.getC().getStorageManager();
                    b b0 = new b(DeserializedClassDescriptor.this.getC().getStorageManager(), new a(protoBuf$EnumEntry0) {
                        final ProtoBuf.EnumEntry $proto;

                        {
                            DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                            this.$proto = protoBuf$EnumEntry0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }

                        public final List invoke() {
                            return s0.toList(DeserializedClassDescriptor.this.getC().getComponents().getAnnotationAndConstantLoader().loadEnumEntryAnnotations(DeserializedClassDescriptor.this.getThisAsProtoContainer$deserialization(), this.$proto));
                        }
                    });
                    return kotlin.reflect.jvm.internal.impl.descriptors.impl.A.create(e0, DeserializedClassDescriptor.this, i0, DeserializedClassDescriptor.EnumEntryClassDescriptors.access$getEnumMemberNames$p(DeserializedClassDescriptor.EnumEntryClassDescriptors.this), b0, o0.NO_SOURCE);
                }
                return null;
            }
        });
        this.c = ((v)this.d.getC().getStorageManager()).createLazyValue(new a() {
            {
                DeserializedClassDescriptor.EnumEntryClassDescriptors.this = deserializedClassDescriptor$EnumEntryClassDescriptors0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return DeserializedClassDescriptor.EnumEntryClassDescriptors.access$computeEnumMemberNames(DeserializedClassDescriptor.EnumEntryClassDescriptors.this);
            }
        });
    }

    public static final Set access$computeEnumMemberNames(DeserializedClassDescriptor.EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors0) {
        deserializedClassDescriptor$EnumEntryClassDescriptors0.getClass();
        HashSet hashSet0 = new HashSet();
        DeserializedClassDescriptor deserializedClassDescriptor0 = deserializedClassDescriptor$EnumEntryClassDescriptors0.d;
        for(Object object0: deserializedClassDescriptor0.getTypeConstructor().getSupertypes()) {
            for(Object object1: r.getContributedDescriptors$default(((L)object0).getMemberScope(), null, null, 3, null)) {
                m m0 = (m)object1;
                if(m0 instanceof m0 || m0 instanceof h0) {
                    hashSet0.add(m0.getName());
                }
            }
        }
        List list0 = deserializedClassDescriptor0.getClassProto().getFunctionList();
        A.checkNotNullExpressionValue(list0, "classProto.functionList");
        for(Object object2: list0) {
            hashSet0.add(B.getName(deserializedClassDescriptor0.getC().getNameResolver(), ((ProtoBuf.Function)object2).getName()));
        }
        List list1 = deserializedClassDescriptor0.getClassProto().getPropertyList();
        A.checkNotNullExpressionValue(list1, "classProto.propertyList");
        for(Object object3: list1) {
            hashSet0.add(B.getName(deserializedClassDescriptor0.getC().getNameResolver(), ((ProtoBuf.Property)object3).getName()));
        }
        return U0.plus(hashSet0, hashSet0);
    }

    public static final Map access$getEnumEntryProtos$p(DeserializedClassDescriptor.EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors0) {
        return deserializedClassDescriptor$EnumEntryClassDescriptors0.a;
    }

    public static final y access$getEnumMemberNames$p(DeserializedClassDescriptor.EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors0) {
        return deserializedClassDescriptor$EnumEntryClassDescriptors0.c;
    }

    public final Collection all() {
        Iterable iterable0 = this.a.keySet();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            f f0 = this.findEnumEntry(((i)object0));
            if(f0 != null) {
                ((ArrayList)collection0).add(f0);
            }
        }
        return collection0;
    }

    public final f findEnumEntry(i i0) {
        A.checkNotNullParameter(i0, "name");
        return (f)this.b.invoke(i0);
    }
}

