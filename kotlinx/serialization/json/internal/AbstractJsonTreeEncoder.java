package kotlinx.serialization.json.internal;

import J8.h;
import U7.l;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.d;
import kotlinx.serialization.descriptors.B;
import kotlinx.serialization.descriptors.C;
import kotlinx.serialization.descriptors.D;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.p;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.descriptors.z;
import kotlinx.serialization.internal.k0;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.i;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import kotlinx.serialization.json.o;
import kotlinx.serialization.json.r;

public abstract class AbstractJsonTreeEncoder extends k0 implements r {
    public final b b;
    public final l c;
    public final i d;
    public String e;

    public AbstractJsonTreeEncoder(b b0, l l0, s s0) {
        super();
        this.b = b0;
        this.c = l0;
        this.d = b0.getConfiguration();
    }

    @Override  // kotlinx.serialization.internal.J0
    public final void a(kotlinx.serialization.descriptors.r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        m m0 = this.getCurrent();
        this.c.invoke(m0);
    }

    public static final String access$getCurrentTag(AbstractJsonTreeEncoder abstractJsonTreeEncoder0) {
        return (String)s0.last(abstractJsonTreeEncoder0.a);
    }

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public h beginStructure(kotlinx.serialization.descriptors.r r0) {
        h h0;
        A.checkNotNullParameter(r0, "descriptor");
        l l0 = s0.lastOrNull(this.a) == null ? this.c : new l() {
            {
                AbstractJsonTreeEncoder.this = abstractJsonTreeEncoder0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((m)object0));
                return L.INSTANCE;
            }

            public final void invoke(m m0) {
                A.checkNotNullParameter(m0, "node");
                String s = AbstractJsonTreeEncoder.access$getCurrentTag(AbstractJsonTreeEncoder.this);
                AbstractJsonTreeEncoder.this.putElement(s, m0);
            }
        };
        z z0 = r0.getKind();
        boolean z1 = A.areEqual(z0, B.INSTANCE) ? true : z0 instanceof f;
        b b0 = this.b;
        if(z1) {
            h0 = new kotlinx.serialization.json.internal.L(b0, l0);
        }
        else if(A.areEqual(z0, C.INSTANCE)) {
            kotlinx.serialization.descriptors.r r1 = d0.carrierDescriptor(r0.getElementDescriptor(0), b0.getSerializersModule());
            z z2 = r1.getKind();
            if(z2 instanceof p || A.areEqual(z2, y.INSTANCE)) {
                h0 = new N(b0, l0);
            }
            else {
                if(!b0.getConfiguration().getAllowStructuredMapKeys()) {
                    throw w.InvalidKeyKindException(r1);
                }
                h0 = new kotlinx.serialization.json.internal.L(b0, l0);
            }
        }
        else {
            h0 = new J(b0, l0);
        }
        String s = this.e;
        if(s != null) {
            A.checkNotNull(s);
            ((AbstractJsonTreeEncoder)h0).putElement(s, n.JsonPrimitive(r0.getSerialName()));
            this.e = null;
        }
        return h0;
    }

    @Override  // kotlinx.serialization.internal.k0
    public final String c(String s, String s1) {
        A.checkNotNullParameter(s, "parentName");
        A.checkNotNullParameter(s1, "childName");
        return s1;
    }

    @Override  // kotlinx.serialization.internal.k0
    public String d(kotlinx.serialization.descriptors.r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return JsonNamesMapKt.getJsonElementName(r0, this.b, v);
    }

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public J8.l encodeInline(kotlinx.serialization.descriptors.r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        return s0.lastOrNull(this.a) == null ? new E(this.b, this.c).encodeInline(r0) : super.encodeInline(r0);
    }

    @Override  // kotlinx.serialization.json.r
    public void encodeJsonElement(m m0) {
        A.checkNotNullParameter(m0, "element");
        this.encodeSerializableValue(o.INSTANCE, m0);
    }

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public void encodeNotNullMark() {
    }

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public void encodeNull() {
        String s = (String)s0.lastOrNull(this.a);
        if(s == null) {
            this.c.invoke(kotlinx.serialization.json.B.INSTANCE);
            return;
        }
        A.checkNotNullParameter(s, "tag");
        this.putElement(s, kotlinx.serialization.json.B.INSTANCE);
    }

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public void encodeSerializableValue(kotlinx.serialization.h h0, Object object0) {
        String s;
        A.checkNotNullParameter(h0, "serializer");
        if(s0.lastOrNull(this.a) == null && TreeJsonEncoderKt.access$getRequiresTopLevelTag(d0.carrierDescriptor(h0.getDescriptor(), this.getSerializersModule()))) {
            new E(this.b, this.c).encodeSerializableValue(h0, object0);
            return;
        }
        if(this.getJson().getConfiguration().getUseArrayPolymorphism()) {
            h0.serialize(this, object0);
            return;
        }
        if(!(h0 instanceof kotlinx.serialization.internal.b)) {
            switch(P.$EnumSwitchMapping$0[this.getJson().getConfiguration().getClassDiscriminatorMode().ordinal()]) {
                case 1: 
                case 2: {
                    s = null;
                    break;
                }
                case 3: {
                    z z0 = h0.getDescriptor().getKind();
                    s = !A.areEqual(z0, kotlinx.serialization.descriptors.A.INSTANCE) && !A.areEqual(z0, D.INSTANCE) ? null : Q.classDiscriminator(h0.getDescriptor(), this.getJson());
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        else if(this.getJson().getConfiguration().getClassDiscriminatorMode() != ClassDiscriminatorMode.NONE) {
            s = Q.classDiscriminator(h0.getDescriptor(), this.getJson());
        }
        else {
            s = null;
        }
        if(h0 instanceof kotlinx.serialization.internal.b) {
            if(object0 == null) {
                throw new IllegalArgumentException(("Value for serializer " + h0.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            kotlinx.serialization.h h1 = d.findPolymorphicSerializer(((kotlinx.serialization.internal.b)h0), this, object0);
            if(s != null) {
                Q.access$validateIfSealed(h0, h1, s);
            }
            Q.checkKind(h1.getDescriptor().getKind());
            A.checkNotNull(h1, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            h0 = h1;
        }
        if(s != null) {
            this.e = s;
        }
        h0.serialize(this, object0);
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedBoolean(Object object0, boolean z) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(Boolean.valueOf(z)));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedByte(Object object0, byte b) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(b));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedChar(Object object0, char c) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(String.valueOf(c)));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedDouble(Object object0, double f) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(f));
        if(!this.d.getAllowSpecialFloatingPointValues() && (Double.isInfinite(f) || Double.isNaN(f))) {
            throw w.InvalidFloatingPointEncoded(f, ((String)object0), this.getCurrent().toString());
        }
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedEnum(Object object0, kotlinx.serialization.descriptors.r r0, int v) {
        A.checkNotNullParameter(((String)object0), "tag");
        A.checkNotNullParameter(r0, "enumDescriptor");
        this.putElement(((String)object0), n.JsonPrimitive(r0.getElementName(v)));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedFloat(Object object0, float f) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(f));
        if(!this.d.getAllowSpecialFloatingPointValues() && (Float.isInfinite(f) || Float.isNaN(f))) {
            throw w.InvalidFloatingPointEncoded(f, ((String)object0), this.getCurrent().toString());
        }
    }

    @Override  // kotlinx.serialization.internal.J0
    public J8.l encodeTaggedInline(Object object0, kotlinx.serialization.descriptors.r r0) {
        A.checkNotNullParameter(((String)object0), "tag");
        A.checkNotNullParameter(r0, "inlineDescriptor");
        if(Z.isUnsignedNumber(r0)) {
            return new e(this, ((String)object0));
        }
        if(Z.isUnquotedLiteral(r0)) {
            return new kotlinx.serialization.json.internal.d(this, ((String)object0), r0);
        }
        super.encodeTaggedInline(((String)object0), r0);
        return this;
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedInt(Object object0, int v) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(v));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedLong(Object object0, long v) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(v));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedNull(Object object0) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), kotlinx.serialization.json.B.INSTANCE);
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedShort(Object object0, short v) {
        A.checkNotNullParameter(((String)object0), "tag");
        this.putElement(((String)object0), n.JsonPrimitive(v));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedString(Object object0, String s) {
        A.checkNotNullParameter(((String)object0), "tag");
        A.checkNotNullParameter(s, "value");
        this.putElement(((String)object0), n.JsonPrimitive(s));
    }

    @Override  // kotlinx.serialization.internal.J0
    public void encodeTaggedValue(Object object0, Object object1) {
        A.checkNotNullParameter(((String)object0), "tag");
        A.checkNotNullParameter(object1, "value");
        this.putElement(((String)object0), n.JsonPrimitive(object1.toString()));
    }

    public abstract m getCurrent();

    @Override  // kotlinx.serialization.json.r
    public final b getJson() {
        return this.b;
    }

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public final kotlinx.serialization.modules.f getSerializersModule() {
        return this.b.getSerializersModule();
    }

    public abstract void putElement(String arg1, m arg2);

    @Override  // kotlinx.serialization.json.r, kotlinx.serialization.internal.J0
    public boolean shouldEncodeElementDefault(kotlinx.serialization.descriptors.r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return this.d.getEncodeDefaults();
    }
}

