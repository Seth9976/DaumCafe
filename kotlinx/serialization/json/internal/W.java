package kotlinx.serialization.json.internal;

import Z7.B;
import androidx.compose.animation.j0;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public abstract class w {
    public static final JsonDecodingException InvalidFloatingPointDecoded(Number number0, String s, String s1) {
        A.checkNotNullParameter(number0, "value");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "output");
        return w.JsonDecodingException(-1, w.a(number0, s, s1));
    }

    public static final JsonEncodingException InvalidFloatingPointEncoded(Number number0, String s) {
        A.checkNotNullParameter(number0, "value");
        A.checkNotNullParameter(s, "output");
        return new JsonEncodingException("Unexpected special floating-point value " + number0 + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using \'JsonBuilder.allowSpecialFloatingPointValues = true\'\nCurrent output: " + w.minify$default(s, 0, 1, null));
    }

    public static final JsonEncodingException InvalidFloatingPointEncoded(Number number0, String s, String s1) {
        A.checkNotNullParameter(number0, "value");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "output");
        return new JsonEncodingException(w.a(number0, s, s1));
    }

    public static final JsonEncodingException InvalidKeyKindException(r r0) {
        A.checkNotNullParameter(r0, "keyDescriptor");
        return new JsonEncodingException("Value of type \'" + r0.getSerialName() + "\' can\'t be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is \'" + r0.getKind() + "\'.\nUse \'allowStructuredMapKeys = true\' in \'Json {}\' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final JsonDecodingException JsonDecodingException(int v, String s) {
        A.checkNotNullParameter(s, "message");
        if(v >= 0) {
            s = "Unexpected JSON token at offset " + v + ": " + s;
        }
        return new JsonDecodingException(s);
    }

    public static final JsonDecodingException JsonDecodingException(int v, String s, CharSequence charSequence0) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(charSequence0, "input");
        return w.JsonDecodingException(v, s + "\nJSON input: " + w.minify(charSequence0, v));
    }

    public static final JsonDecodingException UnknownKeyException(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "input");
        return w.JsonDecodingException(-1, "Encountered an unknown key \'" + s + "\'.\nUse \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys.\nCurrent input: " + w.minify$default(s1, 0, 1, null));
    }

    public static final String a(Number number0, String s, String s1) {
        return "Unexpected special floating-point value " + number0 + " with key " + s + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using \'JsonBuilder.allowSpecialFloatingPointValues = true\'\nCurrent output: " + w.minify$default(s1, 0, 1, null);
    }

    public static final Void invalidTrailingComma(a a0, String s) {
        A.checkNotNullParameter(a0, "<this>");
        A.checkNotNullParameter(s, "entity");
        a0.fail("Trailing comma before the end of JSON " + s, a0.currentPosition - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use \'allowTrailingCommas = true\' in \'Json {}\' builder to support them.");
        throw new KotlinNothingValueException();
    }

    public static Void invalidTrailingComma$default(a a0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = "object";
        }
        return w.invalidTrailingComma(a0, s);
    }

    public static final CharSequence minify(CharSequence charSequence0, int v) {
        String s = ".....";
        A.checkNotNullParameter(charSequence0, "<this>");
        if(charSequence0.length() < 200) {
            return charSequence0;
        }
        if(v == -1) {
            int v1 = charSequence0.length();
            return v1 - 60 <= 0 ? charSequence0 : "....." + charSequence0.subSequence(v1 - 60, charSequence0.length()).toString();
        }
        if(v + 30 >= charSequence0.length()) {
            s = "";
        }
        StringBuilder stringBuilder0 = j0.s((v - 30 > 0 ? "....." : ""));
        stringBuilder0.append(charSequence0.subSequence(B.coerceAtLeast(v - 30, 0), B.coerceAtMost(v + 30, charSequence0.length())).toString());
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public static CharSequence minify$default(CharSequence charSequence0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = -1;
        }
        return w.minify(charSequence0, v);
    }

    public static final Void throwInvalidFloatingPointDecoded(a a0, Number number0) {
        A.checkNotNullParameter(a0, "<this>");
        A.checkNotNullParameter(number0, "result");
        a.fail$default(a0, "Unexpected special floating-point value " + number0 + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using \'JsonBuilder.allowSpecialFloatingPointValues = true\'", 2, null);
        throw new KotlinNothingValueException();
    }
}

