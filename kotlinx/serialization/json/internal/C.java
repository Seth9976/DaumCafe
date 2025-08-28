package kotlinx.serialization.json.internal;

import B.e;
import J8.f;
import J8.j;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.text.Y;
import kotlinx.serialization.a;
import kotlinx.serialization.descriptors.B;
import kotlinx.serialization.descriptors.C;
import kotlinx.serialization.descriptors.p;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.descriptors.z;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;
import kotlinx.serialization.json.i;
import kotlinx.serialization.json.k;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import kotlinx.serialization.json.u;

public abstract class c extends j0 implements k {
    public final b c;
    public final m d;
    public final i e;

    public c(b b0, m m0, s s0) {
        super();
        this.c = b0;
        this.d = m0;
        this.e = this.getJson().getConfiguration();
    }

    @Override  // kotlinx.serialization.json.k, kotlinx.serialization.internal.TaggedDecoder
    public f beginStructure(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        m m0 = this.g();
        z z0 = r0.getKind();
        boolean z1 = A.areEqual(z0, B.INSTANCE) ? true : z0 instanceof kotlinx.serialization.descriptors.f;
        Class class0 = d.class;
        if(z1) {
            b b0 = this.getJson();
            if(!(m0 instanceof d)) {
                throw w.JsonDecodingException(-1, "Expected " + G.getOrCreateKotlinClass(class0) + " as the serialized body of " + r0.getSerialName() + ", but had " + G.getOrCreateKotlinClass(m0.getClass()));
            }
            return new K(b0, ((d)m0));
        }
        boolean z2 = A.areEqual(z0, C.INSTANCE);
        Class class1 = JsonObject.class;
        if(z2) {
            b b1 = this.getJson();
            r r1 = d0.carrierDescriptor(r0.getElementDescriptor(0), b1.getSerializersModule());
            z z3 = r1.getKind();
            if(!(z3 instanceof p) && !A.areEqual(z3, y.INSTANCE)) {
                if(!b1.getConfiguration().getAllowStructuredMapKeys()) {
                    throw w.InvalidKeyKindException(r1);
                }
                b b2 = this.getJson();
                if(!(m0 instanceof d)) {
                    throw w.JsonDecodingException(-1, "Expected " + G.getOrCreateKotlinClass(class0) + " as the serialized body of " + r0.getSerialName() + ", but had " + G.getOrCreateKotlinClass(m0.getClass()));
                }
                return new K(b2, ((d)m0));
            }
            b b3 = this.getJson();
            if(!(m0 instanceof JsonObject)) {
                throw w.JsonDecodingException(-1, "Expected " + G.getOrCreateKotlinClass(class1) + " as the serialized body of " + r0.getSerialName() + ", but had " + G.getOrCreateKotlinClass(m0.getClass()));
            }
            return new M(b3, ((JsonObject)m0));
        }
        b b4 = this.getJson();
        if(!(m0 instanceof JsonObject)) {
            throw w.JsonDecodingException(-1, "Expected " + G.getOrCreateKotlinClass(class1) + " as the serialized body of " + r0.getSerialName() + ", but had " + G.getOrCreateKotlinClass(m0.getClass()));
        }
        return new I(b4, ((JsonObject)m0), null, null, 12, null);
    }

    @Override  // kotlinx.serialization.internal.j0
    public final String c(String s, String s1) {
        A.checkNotNullParameter(s, "parentName");
        A.checkNotNullParameter(s1, "childName");
        return s1;
    }

    @Override  // kotlinx.serialization.internal.j0, kotlinx.serialization.json.k
    public abstract int decodeElementIndex(r arg1);

    @Override  // kotlinx.serialization.json.k, kotlinx.serialization.internal.TaggedDecoder
    public j decodeInline(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        return s0.lastOrNull(this.a) == null ? new D(this.getJson(), this.getValue()).decodeInline(r0) : super.decodeInline(r0);
    }

    @Override  // kotlinx.serialization.json.k
    public m decodeJsonElement() {
        return this.g();
    }

    @Override  // kotlinx.serialization.json.k, kotlinx.serialization.internal.TaggedDecoder
    public boolean decodeNotNullMark() {
        return !(this.g() instanceof kotlinx.serialization.json.B);
    }

    @Override  // kotlinx.serialization.json.k, kotlinx.serialization.internal.TaggedDecoder
    public Object decodeSerializableValue(a a0) {
        A.checkNotNullParameter(a0, "deserializer");
        return Q.decodeSerializableValuePolymorphic(this, a0);
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public boolean decodeTaggedBoolean(Object object0) {
        Boolean boolean0;
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            boolean0 = n.getBooleanOrNull(h0);
            if(boolean0 == null) {
                this.i("boolean");
                throw null;
            }
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("boolean");
            throw null;
        }
        return boolean0.booleanValue();
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public byte decodeTaggedByte(Object object0) {
        Byte byte0;
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            int v = n.getInt(h0);
            byte0 = 0xFFFFFF80 > v || v > 0x7F ? null : ((byte)v);
            if(byte0 == null) {
                this.i("byte");
                throw null;
            }
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("byte");
            throw null;
        }
        return byte0.byteValue();
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public char decodeTaggedChar(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            return Y.single(h0.getContent());
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("char");
            throw null;
        }
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public double decodeTaggedDouble(Object object0) {
        double f;
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            f = n.getDouble(h0);
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("double");
            throw null;
        }
        if(!this.getJson().getConfiguration().getAllowSpecialFloatingPointValues() && (Double.isInfinite(f) || Double.isNaN(f))) {
            throw w.InvalidFloatingPointDecoded(f, ((String)object0), this.g().toString());
        }
        return f;
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public int decodeTaggedEnum(Object object0, r r0) {
        A.checkNotNullParameter(((String)object0), "tag");
        A.checkNotNullParameter(r0, "enumDescriptor");
        return JsonNamesMapKt.getJsonNameIndexOrThrow$default(r0, this.getJson(), this.h(((String)object0)).getContent(), null, 4, null);
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public float decodeTaggedFloat(Object object0) {
        float f;
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            f = n.getFloat(h0);
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("float");
            throw null;
        }
        if(!this.getJson().getConfiguration().getAllowSpecialFloatingPointValues() && (Float.isInfinite(f) || Float.isNaN(f))) {
            throw w.InvalidFloatingPointDecoded(f, ((String)object0), this.g().toString());
        }
        return f;
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public j decodeTaggedInline(Object object0, r r0) {
        A.checkNotNullParameter(((String)object0), "tag");
        A.checkNotNullParameter(r0, "inlineDescriptor");
        if(Z.isUnsignedNumber(r0)) {
            return new v(new a0(this.h(((String)object0)).getContent()), this.getJson());
        }
        super.decodeTaggedInline(((String)object0), r0);
        return this;
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public int decodeTaggedInt(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            return n.getInt(h0);
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("int");
            throw null;
        }
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public long decodeTaggedLong(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            return n.getLong(h0);
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("long");
            throw null;
        }
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public boolean decodeTaggedNotNullMark(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        return this.f(((String)object0)) != kotlinx.serialization.json.B.INSTANCE;
    }

    public Void decodeTaggedNull(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        return null;
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public short decodeTaggedShort(Object object0) {
        Short short0;
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        try {
            int v = n.getInt(h0);
            short0 = 0xFFFF8000 > v || v > 0x7FFF ? null : ((short)v);
            if(short0 == null) {
                this.i("short");
                throw null;
            }
        }
        catch(IllegalArgumentException unused_ex) {
            this.i("short");
            throw null;
        }
        return short0.shortValue();
    }

    @Override  // kotlinx.serialization.internal.TaggedDecoder
    public String decodeTaggedString(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        H h0 = this.h(((String)object0));
        if(!this.getJson().getConfiguration().isLenient()) {
            u u0 = h0 instanceof u ? ((u)h0) : null;
            if(u0 == null) {
                throw w.JsonDecodingException(-1, "Unexpected \'null\' literal when non-nullable string was expected");
            }
            if(!u0.isString()) {
                throw w.JsonDecodingException(-1, e.o("String literal for key \'", ((String)object0), "\' should be quoted.\nUse \'isLenient = true\' in \'Json {}\' builder to accept non-compliant JSON."), this.g().toString());
            }
        }
        if(h0 instanceof kotlinx.serialization.json.B) {
            throw w.JsonDecodingException(-1, "Unexpected \'null\' value instead of string literal", this.g().toString());
        }
        return h0.getContent();
    }

    @Override  // kotlinx.serialization.json.k, kotlinx.serialization.internal.TaggedDecoder
    public void endStructure(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
    }

    public abstract m f(String arg1);

    public final m g() {
        String s = (String)s0.lastOrNull(this.a);
        if(s != null) {
            m m0 = this.f(s);
            return m0 == null ? this.getValue() : m0;
        }
        return this.getValue();
    }

    @Override  // kotlinx.serialization.json.k
    public b getJson() {
        return this.c;
    }

    @Override  // kotlinx.serialization.json.k, kotlinx.serialization.internal.TaggedDecoder
    public kotlinx.serialization.modules.f getSerializersModule() {
        return this.getJson().getSerializersModule();
    }

    public m getValue() {
        return this.d;
    }

    public final H h(String s) {
        A.checkNotNullParameter(s, "tag");
        m m0 = this.f(s);
        H h0 = m0 instanceof H ? ((H)m0) : null;
        if(h0 == null) {
            throw w.JsonDecodingException(-1, "Expected JsonPrimitive at " + s + ", found " + m0, this.g().toString());
        }
        return h0;
    }

    public final void i(String s) {
        throw w.JsonDecodingException(-1, "Failed to parse literal as \'" + s + "\' value", this.g().toString());
    }
}

