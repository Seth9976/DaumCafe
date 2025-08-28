package kotlinx.serialization.json;

import I8.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.L;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.O;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.JsonEncodingException;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.internal.b0;

public abstract class n {
    public static final r a;

    static {
        n.a = O.InlinePrimitiveDescriptor("kotlinx.serialization.json.JsonUnquotedLiteral", a.serializer(L.INSTANCE));
    }

    public static final B JsonPrimitive(Void void0) {
        return B.INSTANCE;
    }

    public static final H JsonPrimitive(Boolean boolean0) {
        return boolean0 == null ? B.INSTANCE : new u(boolean0, false, null, 4, null);
    }

    public static final H JsonPrimitive(Number number0) {
        return number0 == null ? B.INSTANCE : new u(number0, false, null, 4, null);
    }

    public static final H JsonPrimitive(String s) {
        return s == null ? B.INSTANCE : new u(s, true, null, 4, null);
    }

    public static final H JsonPrimitive-7apg3OU(byte b) {
        return n.JsonPrimitive-VKZWuLQ(((long)b) & 0xFFL);
    }

    public static final H JsonPrimitive-VKZWuLQ(long v) {
        return n.JsonUnquotedLiteral(Long.toUnsignedString(v));
    }

    public static final H JsonPrimitive-WZ4Q5Ns(int v) {
        return n.JsonPrimitive-VKZWuLQ(((long)v) & 0xFFFFFFFFL);
    }

    public static final H JsonPrimitive-xj2QHRw(short v) {
        return n.JsonPrimitive-VKZWuLQ(((long)v) & 0xFFFFL);
    }

    public static final H JsonUnquotedLiteral(String s) {
        if(s == null) {
            return B.INSTANCE;
        }
        if(A.areEqual(s, B.INSTANCE.getContent())) {
            throw new JsonEncodingException("Creating a literal unquoted value of \'null\' is forbidden. If you want to create JSON null literal, use JsonNull object, otherwise, use JsonPrimitive");
        }
        return new u(s, false, n.a);
    }

    public static final void a(String s, m m0) {
        throw new IllegalArgumentException("Element " + G.getOrCreateKotlinClass(m0.getClass()) + " is not a " + s);
    }

    public static final boolean getBoolean(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        Boolean boolean0 = b0.toBooleanStrictOrNull(h0.getContent());
        if(boolean0 == null) {
            throw new IllegalStateException(h0 + " does not represent a Boolean");
        }
        return boolean0.booleanValue();
    }

    public static final Boolean getBooleanOrNull(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        return b0.toBooleanStrictOrNull(h0.getContent());
    }

    public static final String getContentOrNull(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        return h0 instanceof B ? null : h0.getContent();
    }

    public static final double getDouble(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        return Double.parseDouble(h0.getContent());
    }

    public static final Double getDoubleOrNull(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        return kotlin.text.L.toDoubleOrNull(h0.getContent());
    }

    public static final float getFloat(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        return Float.parseFloat(h0.getContent());
    }

    public static final Float getFloatOrNull(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        return kotlin.text.L.toFloatOrNull(h0.getContent());
    }

    public static final int getInt(H h0) {
        long v;
        A.checkNotNullParameter(h0, "<this>");
        try {
            v = new a0(h0.getContent()).consumeNumericLiteral();
        }
        catch(JsonDecodingException jsonDecodingException0) {
            throw new NumberFormatException(jsonDecodingException0.getMessage());
        }
        if(0xFFFFFFFF80000000L > v || v > 0x7FFFFFFFL) {
            throw new NumberFormatException(h0.getContent() + " is not an Int");
        }
        return (int)v;
    }

    public static final Integer getIntOrNull(H h0) {
        Long long0;
        A.checkNotNullParameter(h0, "<this>");
        try {
            long0 = null;
            long0 = new a0(h0.getContent()).consumeNumericLiteral();
        }
        catch(JsonDecodingException unused_ex) {
        }
        if(long0 != null) {
            long v = (long)long0;
            return 0xFFFFFFFF80000000L > v || v > 0x7FFFFFFFL ? null : ((int)v);
        }
        return null;
    }

    public static final d getJsonArray(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        d d0 = m0 instanceof d ? ((d)m0) : null;
        if(d0 != null) {
            return d0;
        }
        n.a("JsonArray", m0);
        throw null;
    }

    public static final B getJsonNull(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        B b0 = m0 instanceof B ? ((B)m0) : null;
        if(b0 != null) {
            return b0;
        }
        n.a("JsonNull", m0);
        throw null;
    }

    public static final JsonObject getJsonObject(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        JsonObject jsonObject0 = m0 instanceof JsonObject ? ((JsonObject)m0) : null;
        if(jsonObject0 != null) {
            return jsonObject0;
        }
        n.a("JsonObject", m0);
        throw null;
    }

    public static final H getJsonPrimitive(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        H h0 = m0 instanceof H ? ((H)m0) : null;
        if(h0 != null) {
            return h0;
        }
        n.a("JsonPrimitive", m0);
        throw null;
    }

    public static final r getJsonUnquotedLiteralDescriptor() {
        return n.a;
    }

    public static final long getLong(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        try {
            return new a0(h0.getContent()).consumeNumericLiteral();
        }
        catch(JsonDecodingException jsonDecodingException0) {
            throw new NumberFormatException(jsonDecodingException0.getMessage());
        }
    }

    public static final Long getLongOrNull(H h0) {
        A.checkNotNullParameter(h0, "<this>");
        try {
            return new a0(h0.getContent()).consumeNumericLiteral();
        }
        catch(JsonDecodingException unused_ex) {
            return null;
        }
    }

    public static final Void unexpectedJson(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "expected");
        throw new IllegalArgumentException("Element " + s + " is not a " + s1);
    }
}

