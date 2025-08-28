package kotlinx.serialization.internal;

import J8.e;
import J8.f;
import J8.h;
import J8.j;
import U7.l;
import kotlin.L;
import kotlin.Triple;
import kotlin.jvm.internal.A;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.a;
import kotlinx.serialization.descriptors.r;

public final class TripleSerializer implements b {
    public final b a;
    public final b b;
    public final b c;
    public final r d;

    public TripleSerializer(b b0, b b1, b b2) {
        A.checkNotNullParameter(b0, "aSerializer");
        A.checkNotNullParameter(b1, "bSerializer");
        A.checkNotNullParameter(b2, "cSerializer");
        super();
        this.a = b0;
        this.b = b1;
        this.c = b2;
        kotlinx.serialization.internal.TripleSerializer.descriptor.1 tripleSerializer$descriptor$10 = new l() {
            {
                TripleSerializer.this = tripleSerializer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                A.checkNotNullParameter(a0, "$this$buildClassSerialDescriptor");
                a.element$default(a0, "first", TripleSerializer.access$getASerializer$p(TripleSerializer.this).getDescriptor(), null, false, 12, null);
                a.element$default(a0, "second", TripleSerializer.access$getBSerializer$p(TripleSerializer.this).getDescriptor(), null, false, 12, null);
                a.element$default(a0, "third", TripleSerializer.access$getCSerializer$p(TripleSerializer.this).getDescriptor(), null, false, 12, null);
            }
        };
        this.d = SerialDescriptorsKt.buildClassSerialDescriptor("kotlin.Triple", new r[0], tripleSerializer$descriptor$10);
    }

    public static final b access$getASerializer$p(TripleSerializer tripleSerializer0) {
        return tripleSerializer0.a;
    }

    public static final b access$getBSerializer$p(TripleSerializer tripleSerializer0) {
        return tripleSerializer0.b;
    }

    public static final b access$getCSerializer$p(TripleSerializer tripleSerializer0) {
        return tripleSerializer0.c;
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public Triple deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        f f0 = j0.beginStructure(this.getDescriptor());
        boolean z = f0.decodeSequentially();
        b b0 = this.c;
        b b1 = this.b;
        b b2 = this.a;
        if(z) {
            Object object0 = e.decodeSerializableElement$default(f0, this.getDescriptor(), 0, b2, null, 8, null);
            Object object1 = e.decodeSerializableElement$default(f0, this.getDescriptor(), 1, b1, null, 8, null);
            Object object2 = e.decodeSerializableElement$default(f0, this.getDescriptor(), 2, b0, null, 8, null);
            f0.endStructure(this.getDescriptor());
            return new Triple(object0, object1, object2);
        }
        Object object3 = K0.a;
        Object object4 = K0.a;
        Object object5 = K0.a;
        while(true) {
            int v = f0.decodeElementIndex(this.getDescriptor());
            switch(v) {
                case -1: {
                    f0.endStructure(this.getDescriptor());
                    if(object3 == K0.a) {
                        throw new SerializationException("Element \'first\' is missing");
                    }
                    if(object4 == K0.a) {
                        throw new SerializationException("Element \'second\' is missing");
                    }
                    if(object5 == K0.a) {
                        throw new SerializationException("Element \'third\' is missing");
                    }
                    return new Triple(object3, object4, object5);
                }
                case 0: {
                    object3 = e.decodeSerializableElement$default(f0, this.getDescriptor(), 0, b2, null, 8, null);
                    continue;
                }
                case 1: {
                    object4 = e.decodeSerializableElement$default(f0, this.getDescriptor(), 1, b1, null, 8, null);
                    continue;
                }
                case 2: {
                    break;
                }
                default: {
                    throw new SerializationException("Unexpected index " + v);
                }
            }
            object5 = e.decodeSerializableElement$default(f0, this.getDescriptor(), 2, b0, null, 8, null);
        }
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.d;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((Triple)object0));
    }

    public void serialize(J8.l l0, Triple triple0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(triple0, "value");
        h h0 = l0.beginStructure(this.getDescriptor());
        h0.encodeSerializableElement(this.getDescriptor(), 0, this.a, triple0.getFirst());
        h0.encodeSerializableElement(this.getDescriptor(), 1, this.b, triple0.getSecond());
        h0.encodeSerializableElement(this.getDescriptor(), 2, this.c, triple0.getThird());
        h0.endStructure(this.getDescriptor());
    }
}

