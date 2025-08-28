package kotlinx.serialization.internal;

import J8.e;
import J8.f;
import J8.i;
import J8.j;
import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.a;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

public abstract class TaggedDecoder implements f, j {
    public final ArrayList a;
    public boolean b;

    public TaggedDecoder() {
        super();
        this.a = new ArrayList();
    }

    public final void a() {
        throw new SerializationException(G.getOrCreateKotlinClass(this.getClass()) + " can\'t retrieve untyped values");
    }

    public final Object b() {
        int v = h0.getLastIndex(this.a);
        Object object0 = this.a.remove(v);
        this.b = true;
        return object0;
    }

    @Override  // J8.j
    public f beginStructure(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        return this;
    }

    @Override  // J8.j
    public final boolean decodeBoolean() {
        return this.decodeTaggedBoolean(this.b());
    }

    @Override  // J8.f
    public final boolean decodeBooleanElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedBoolean(this.getTag(r0, v));
    }

    @Override  // J8.j
    public final byte decodeByte() {
        return this.decodeTaggedByte(this.b());
    }

    @Override  // J8.f
    public final byte decodeByteElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedByte(this.getTag(r0, v));
    }

    @Override  // J8.j
    public final char decodeChar() {
        return this.decodeTaggedChar(this.b());
    }

    @Override  // J8.f
    public final char decodeCharElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedChar(this.getTag(r0, v));
    }

    @Override  // J8.f
    public int decodeCollectionSize(r r0) {
        return e.decodeCollectionSize(this, r0);
    }

    @Override  // J8.j
    public final double decodeDouble() {
        return this.decodeTaggedDouble(this.b());
    }

    @Override  // J8.f
    public final double decodeDoubleElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedDouble(this.getTag(r0, v));
    }

    @Override  // J8.f
    public abstract int decodeElementIndex(r arg1);

    @Override  // J8.j
    public final int decodeEnum(r r0) {
        A.checkNotNullParameter(r0, "enumDescriptor");
        return this.decodeTaggedEnum(this.b(), r0);
    }

    @Override  // J8.j
    public final float decodeFloat() {
        return this.decodeTaggedFloat(this.b());
    }

    @Override  // J8.f
    public final float decodeFloatElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedFloat(this.getTag(r0, v));
    }

    @Override  // J8.j
    public j decodeInline(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedInline(this.b(), r0);
    }

    @Override  // J8.f
    public final j decodeInlineElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedInline(this.getTag(r0, v), r0.getElementDescriptor(v));
    }

    @Override  // J8.j
    public final int decodeInt() {
        return this.decodeTaggedInt(this.b());
    }

    @Override  // J8.f
    public final int decodeIntElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedInt(this.getTag(r0, v));
    }

    @Override  // J8.j
    public final long decodeLong() {
        return this.decodeTaggedLong(this.b());
    }

    @Override  // J8.f
    public final long decodeLongElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedLong(this.getTag(r0, v));
    }

    @Override  // J8.j
    public boolean decodeNotNullMark() {
        Object object0 = s0.lastOrNull(this.a);
        return object0 == null ? false : this.decodeTaggedNotNullMark(object0);
    }

    @Override  // J8.j
    public final Void decodeNull() {
        return null;
    }

    @Override  // J8.f
    public final Object decodeNullableSerializableElement(r r0, int v, a a0, Object object0) {
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(a0, "deserializer");
        Object object1 = this.getTag(r0, v);
        kotlinx.serialization.internal.TaggedDecoder.decodeNullableSerializableElement.1 taggedDecoder$decodeNullableSerializableElement$10 = new U7.a(a0, object0) {
            final a $deserializer;
            final Object $previousValue;

            {
                TaggedDecoder.this = taggedDecoder0;
                this.$deserializer = a0;
                this.$previousValue = object0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                TaggedDecoder taggedDecoder0 = TaggedDecoder.this;
                a a0 = this.$deserializer;
                if(!a0.getDescriptor().isNullable() && !taggedDecoder0.decodeNotNullMark()) {
                    return taggedDecoder0.decodeNull();
                }
                taggedDecoder0.getClass();
                A.checkNotNullParameter(a0, "deserializer");
                return taggedDecoder0.decodeSerializableValue(a0);
            }
        };
        this.a.add(object1);
        Object object2 = taggedDecoder$decodeNullableSerializableElement$10.invoke();
        if(!this.b) {
            this.b();
        }
        this.b = false;
        return object2;
    }

    @Override  // J8.j
    public Object decodeNullableSerializableValue(a a0) {
        return i.decodeNullableSerializableValue(this, a0);
    }

    @Override  // J8.f
    public boolean decodeSequentially() {
        return false;
    }

    @Override  // J8.f
    public final Object decodeSerializableElement(r r0, int v, a a0, Object object0) {
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(a0, "deserializer");
        Object object1 = this.getTag(r0, v);
        kotlinx.serialization.internal.TaggedDecoder.decodeSerializableElement.1 taggedDecoder$decodeSerializableElement$10 = new U7.a(a0, object0) {
            final a $deserializer;
            final Object $previousValue;

            {
                TaggedDecoder.this = taggedDecoder0;
                this.$deserializer = a0;
                this.$previousValue = object0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                TaggedDecoder.this.getClass();
                A.checkNotNullParameter(this.$deserializer, "deserializer");
                return TaggedDecoder.this.decodeSerializableValue(this.$deserializer);
            }
        };
        this.a.add(object1);
        Object object2 = taggedDecoder$decodeSerializableElement$10.invoke();
        if(!this.b) {
            this.b();
        }
        this.b = false;
        return object2;
    }

    @Override  // J8.j
    public Object decodeSerializableValue(a a0) {
        return i.decodeSerializableValue(this, a0);
    }

    @Override  // J8.j
    public final short decodeShort() {
        return this.decodeTaggedShort(this.b());
    }

    @Override  // J8.f
    public final short decodeShortElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedShort(this.getTag(r0, v));
    }

    @Override  // J8.j
    public final String decodeString() {
        return this.decodeTaggedString(this.b());
    }

    @Override  // J8.f
    public final String decodeStringElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.decodeTaggedString(this.getTag(r0, v));
    }

    public boolean decodeTaggedBoolean(Object object0) {
        this.a();
        throw null;
    }

    public byte decodeTaggedByte(Object object0) {
        this.a();
        throw null;
    }

    public char decodeTaggedChar(Object object0) {
        this.a();
        throw null;
    }

    public double decodeTaggedDouble(Object object0) {
        this.a();
        throw null;
    }

    public int decodeTaggedEnum(Object object0, r r0) {
        A.checkNotNullParameter(r0, "enumDescriptor");
        this.a();
        throw null;
    }

    public float decodeTaggedFloat(Object object0) {
        this.a();
        throw null;
    }

    public j decodeTaggedInline(Object object0, r r0) {
        A.checkNotNullParameter(r0, "inlineDescriptor");
        this.a.add(object0);
        return this;
    }

    public int decodeTaggedInt(Object object0) {
        this.a();
        throw null;
    }

    public long decodeTaggedLong(Object object0) {
        this.a();
        throw null;
    }

    public boolean decodeTaggedNotNullMark(Object object0) {
        return true;
    }

    public short decodeTaggedShort(Object object0) {
        this.a();
        throw null;
    }

    public String decodeTaggedString(Object object0) {
        this.a();
        throw null;
    }

    @Override  // J8.f
    public void endStructure(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
    }

    @Override  // J8.j, J8.f
    public kotlinx.serialization.modules.f getSerializersModule() {
        return SerializersModuleBuildersKt.EmptySerializersModule();
    }

    public abstract Object getTag(r arg1, int arg2);
}

