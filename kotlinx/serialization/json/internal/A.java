package kotlinx.serialization.json.internal;

import B.e;
import U7.l;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public abstract class a {
    public String a;
    public final StringBuilder b;
    public int currentPosition;
    public final C path;

    public a() {
        super();
        this.path = new C();
        this.b = new StringBuilder();
    }

    public final int a(int v, int v1) {
        this.c(v, v1);
        int v2 = this.prefetchOrEof(v1 + 1);
        if(v2 != -1) {
            int v3 = this.getSource().charAt(v2);
            if(v3 == 0x75) {
                return this.b(v2 + 1, this.getSource());
            }
            int v4 = b.escapeToChar(v3);
            if(v4 != 0) {
                this.b.append(((char)v4));
                return v2 + 1;
            }
            a.fail$default(this, "Invalid escaped char \'" + ((char)v3) + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        a.fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final int b(int v, CharSequence charSequence0) {
        if(v + 4 >= charSequence0.length()) {
            this.currentPosition = v;
            this.ensureHaveChars();
            if(this.currentPosition + 4 < charSequence0.length()) {
                return this.b(this.currentPosition, charSequence0);
            }
            a.fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int v1 = this.h(v, charSequence0);
        int v2 = this.h(v + 1, charSequence0);
        int v3 = this.h(v + 2, charSequence0);
        int v4 = this.h(v + 3, charSequence0);
        this.b.append(((char)(v4 + ((v1 << 12) + (v2 << 8) + (v3 << 4)))));
        return v + 4;
    }

    public void c(int v, int v1) {
        CharSequence charSequence0 = this.getSource();
        this.b.append(charSequence0, v, v1);
    }

    public abstract boolean canConsumeValue();

    public final boolean consumeBoolean() {
        return this.d(this.skipWhitespaces());
    }

    public final boolean consumeBooleanLenient() {
        boolean z;
        int v = this.skipWhitespaces();
        if(v != this.getSource().length()) {
            if(this.getSource().charAt(v) == 34) {
                ++v;
                z = true;
            }
            else {
                z = false;
            }
            boolean z1 = this.d(v);
            if(z) {
                if(this.currentPosition != this.getSource().length()) {
                    if(this.getSource().charAt(this.currentPosition) == 34) {
                        ++this.currentPosition;
                        return z1;
                    }
                    a.fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                a.fail$default(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return z1;
        }
        a.fail$default(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract String consumeKeyString();

    public abstract byte consumeNextToken();

    public final byte consumeNextToken(byte b) {
        byte b1 = this.consumeNextToken();
        if(b1 == b) {
            return b1;
        }
        a.fail$kotlinx_serialization_json$default(this, b, false, 2, null);
        throw new KotlinNothingValueException();
    }

    public void consumeNextToken(char c) {
        this.ensureHaveChars();
        CharSequence charSequence0 = this.getSource();
        int v = this.currentPosition;
        int v1;
        while((v1 = this.prefetchOrEof(v)) != -1) {
            int v2 = charSequence0.charAt(v1);
            if(v2 != 9 && v2 != 10 && v2 != 13 && v2 != 0x20) {
                this.currentPosition = v1 + 1;
                if(v2 == c) {
                    return;
                }
                this.i(c);
                throw null;
            }
            v = v1 + 1;
        }
        this.currentPosition = -1;
        this.i(c);
        throw null;
    }

    public final long consumeNumericLiteral() {
        double f;
        int v5;
        int v4;
        boolean z;
        int v = this.prefetchOrEof(this.skipWhitespaces());
        if(v < this.getSource().length() && v != -1) {
            if(this.getSource().charAt(v) == 34) {
                ++v;
                if(v != this.getSource().length()) {
                    z = true;
                    goto label_10;
                }
                a.fail$default(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            else {
                z = false;
            }
        label_10:
            int v1 = v;
            long v2 = 0L;
            long v3 = 0L;
            boolean z1 = false;
            boolean z2 = false;
            while(true) {
                v4 = 0;
            label_16:
                if(v1 == this.getSource().length()) {
                    goto label_58;
                }
                v5 = this.getSource().charAt(v1);
                if((v5 == 69 || v5 == 101) && !z1) {
                    if(v1 != v) {
                        ++v1;
                        z1 = true;
                        v4 = 1;
                        goto label_16;
                    }
                    a.fail$default(this, "Unexpected symbol " + ((char)v5) + " in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                if(v5 != 45 || !z1) {
                    goto label_32;
                }
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
            a.fail$default(this, "Unexpected symbol \'-\' in numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        label_32:
            if(v5 == 43 && z1) {
                if(v1 != v) {
                    ++v1;
                    v4 = 1;
                    goto label_16;
                }
                a.fail$default(this, "Unexpected symbol \'+\' in numeric literal", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            else if(v5 == 45) {
                if(v1 == v) {
                    ++v1;
                    z2 = true;
                    goto label_16;
                }
                a.fail$default(this, "Unexpected symbol \'-\' in numeric literal", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            else if(b.charToTokenClass(((char)v5)) == 0) {
                ++v1;
                if(v5 - 0x30 >= 0 && v5 - 0x30 < 10) {
                    if(z1) {
                        v3 = v3 * 10L + ((long)(v5 - 0x30));
                        goto label_16;
                    }
                    else {
                        v2 = v2 * 10L - ((long)(v5 - 0x30));
                        if(v2 <= 0L) {
                            goto label_16;
                        }
                        a.fail$default(this, "Numeric value overflow", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
                a.fail$default(this, "Unexpected symbol \'" + ((char)v5) + "\' in numeric literal", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        label_58:
            if(v != v1 && (!z2 || v != v1 - 1)) {
                if(z) {
                    if(v1 != v) {
                        if(this.getSource().charAt(v1) == 34) {
                            ++v1;
                            goto label_68;
                        }
                        a.fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    a.fail$default(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            label_68:
                this.currentPosition = v1;
                if(z1) {
                    switch(v4) {
                        case 0: {
                            f = Math.pow(10.0, -((double)v3));
                            break;
                        }
                        case 1: {
                            f = Math.pow(10.0, v3);
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    double f1 = ((double)v2) * f;
                    if(f1 <= 9223372036854776000.0 && f1 >= -9223372036854776000.0) {
                        if(Math.floor(f1) == f1) {
                            v2 = (long)f1;
                            goto label_84;
                        }
                        a.fail$default(this, "Can\'t convert " + f1 + " to Long", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    a.fail$default(this, "Numeric value overflow", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            label_84:
                if(!z2) {
                    if(v2 != 0x8000000000000000L) {
                        return -v2;
                    }
                    a.fail$default(this, "Numeric value overflow", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                return v2;
            }
            a.fail$default(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        a.fail$default(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String consumeString() {
        String s = this.a;
        if(s != null) {
            A.checkNotNull(s);
            this.a = null;
            return s;
        }
        return this.consumeKeyString();
    }

    public void consumeStringChunked(boolean z, l l0) {
        int v4;
        int v3;
        A.checkNotNullParameter(l0, "consumeChunk");
        if(z && this.peekNextToken() != 0) {
            return;
        }
        if(!z) {
            this.consumeNextToken('\"');
        }
        int v = this.currentPosition;
        int v1 = this.getSource().charAt(v);
        boolean z1 = false;
        int v2 = v;
        while(true) {
            if(!z) {
                if(v1 != 34) {
                    goto label_13;
                }
                break;
            }
            else if(b.charToTokenClass(((char)v1)) != 0) {
                break;
            }
        label_13:
            if(z || v1 != 92) {
                v4 = v;
                v3 = v2 + 1;
            }
            else {
                v3 = this.prefetchOrEof(this.a(v, v2));
                z1 = true;
                v4 = v3;
            }
            if(v3 >= this.getSource().length()) {
                if(z1) {
                    l0.invoke(this.g(v4, v3));
                }
                else {
                    l0.invoke(this.substring(v4, v3));
                }
                int v5 = this.prefetchOrEof(v3);
                if(v5 != -1) {
                    z1 = false;
                    v = v5;
                    v2 = v;
                    goto label_35;
                }
                a.fail$default(this, "EOF", -1, null, 4, null);
                throw new KotlinNothingValueException();
            }
            else {
                v2 = v3;
                v = v4;
            }
        label_35:
            v1 = this.getSource().charAt(v2);
        }
        if(z1) {
            l0.invoke(this.g(v, v2));
        }
        else {
            l0.invoke(this.substring(v, v2));
        }
        this.currentPosition = v2;
        if(!z) {
            this.consumeNextToken('\"');
        }
    }

    public final String consumeStringLenient() {
        String s = this.a;
        if(s != null) {
            A.checkNotNull(s);
            this.a = null;
            return s;
        }
        int v = this.skipWhitespaces();
        if(v < this.getSource().length() && v != -1) {
            int v1 = b.charToTokenClass(this.getSource().charAt(v));
            if(v1 == 1) {
                return this.consumeString();
            }
            if(v1 == 0) {
                boolean z = false;
                while(b.charToTokenClass(this.getSource().charAt(v)) == 0) {
                    ++v;
                    if(v >= this.getSource().length()) {
                        this.c(this.currentPosition, v);
                        int v2 = this.prefetchOrEof(v);
                        if(v2 == -1) {
                            this.currentPosition = v;
                            return this.g(0, 0);
                        }
                        v = v2;
                        z = true;
                    }
                }
                String s1 = z ? this.g(this.currentPosition, v) : this.substring(this.currentPosition, v);
                this.currentPosition = v;
                return s1;
            }
            a.fail$default(this, "Expected beginning of the string, but got " + this.getSource().charAt(v), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        a.fail$default(this, "EOF", v, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final String consumeStringLenientNotNull() {
        String s = this.consumeStringLenient();
        if(A.areEqual(s, "null") && this.getSource().charAt(this.currentPosition - 1) != 34) {
            a.fail$default(this, "Unexpected \'null\' value instead of string literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return s;
    }

    public final boolean d(int v) {
        int v1 = this.prefetchOrEof(v);
        if(v1 < this.getSource().length() && v1 != -1) {
            switch(this.getSource().charAt(v1) | 0x20) {
                case 102: {
                    this.e(v1 + 1, "alse");
                    return false;
                }
                case 0x74: {
                    this.e(v1 + 1, "rue");
                    return true;
                }
                default: {
                    a.fail$default(this, "Expected valid boolean literal prefix, but had \'" + this.consumeStringLenient() + '\'', 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        a.fail$default(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void discardPeeked() {
        this.a = null;
    }

    public final void e(int v, String s) {
        if(this.getSource().length() - v >= s.length()) {
            int v1 = s.length();
            int v2 = 0;
            while(v2 < v1) {
                if(s.charAt(v2) == (this.getSource().charAt(v + v2) | 0x20)) {
                    ++v2;
                    continue;
                }
                a.fail$default(this, "Expected valid boolean literal prefix, but had \'" + this.consumeStringLenient() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            this.currentPosition = s.length() + v;
            return;
        }
        a.fail$default(this, "Unexpected end of boolean literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public void ensureHaveChars() {
    }

    public final void expectEof() {
        if(this.consumeNextToken() == 10) {
            return;
        }
        a.fail$default(this, "Expected EOF after parsing, but had " + this.getSource().charAt(this.currentPosition - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String f(CharSequence charSequence0, int v, int v1) {
        int v3;
        A.checkNotNullParameter(charSequence0, "source");
        int v2 = charSequence0.charAt(v1);
        boolean z = false;
    alab1:
        while(true) {
            switch(v2) {
                case 34: {
                    String s = z ? this.g(v, v1) : this.substring(v, v1);
                    this.currentPosition = v1 + 1;
                    return s;
                label_8:
                    ++v1;
                    if(v1 >= charSequence0.length()) {
                        this.c(v, v1);
                        v3 = this.prefetchOrEof(v1);
                        if(v3 == -1) {
                            a.fail$default(this, "Unexpected EOF", -1, null, 4, null);
                            throw new KotlinNothingValueException();
                        }
                        z = true;
                        v = v3;
                        v1 = v;
                        break;
                    }
                    break;
                }
                case 92: {
                    v3 = this.prefetchOrEof(this.a(v, v1));
                    if(v3 == -1) {
                        break alab1;
                    }
                    z = true;
                    v = v3;
                    v1 = v;
                    break;
                }
                default: {
                    goto label_8;
                }
            }
            v2 = charSequence0.charAt(v1);
        }
        a.fail$default(this, "Unexpected EOF", -1, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final Void fail(String s, int v, String s1) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(s1, "hint");
        String s2 = s1.length() == 0 ? "" : "\n" + s1;
        StringBuilder stringBuilder0 = e.x(s, " at path: ");
        stringBuilder0.append(this.path.getPath());
        stringBuilder0.append(s2);
        throw w.JsonDecodingException(v, stringBuilder0.toString(), this.getSource());
    }

    public static Void fail$default(a a0, String s, int v, String s1, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if((v1 & 2) != 0) {
            v = a0.currentPosition;
        }
        if((v1 & 4) != 0) {
            s1 = "";
        }
        return a0.fail(s, v, s1);
    }

    public final Void fail$kotlinx_serialization_json(byte b, boolean z) {
        int v = z ? this.currentPosition - 1 : this.currentPosition;
        a.fail$default(this, "Expected " + b.tokenDescription(b) + ", but had \'" + (this.currentPosition == this.getSource().length() || v < 0 ? "EOF" : String.valueOf(this.getSource().charAt(v))) + "\' instead", v, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public static Void fail$kotlinx_serialization_json$default(a a0, byte b, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if((v & 2) != 0) {
            z = true;
        }
        return a0.fail$kotlinx_serialization_json(b, z);
    }

    public final void failOnUnknownKey(String s) {
        A.checkNotNullParameter(s, "key");
        this.fail("Encountered an unknown key \'" + s + '\'', T.lastIndexOf$default(this.substring(0, this.currentPosition), s, 0, false, 6, null), "Use \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    public final String g(int v, int v1) {
        this.c(v, v1);
        String s = this.b.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        this.b.setLength(0);
        return s;
    }

    public abstract CharSequence getSource();

    public final int h(int v, CharSequence charSequence0) {
        int v1 = charSequence0.charAt(v);
        if(0x30 <= v1 && v1 < 58) {
            return v1 - 0x30;
        }
        if(97 <= v1 && v1 < 103) {
            return v1 - 87;
        }
        if(65 <= v1 && v1 < 71) {
            return v1 - 55;
        }
        a.fail$default(this, "Invalid toHexChar char \'" + ((char)v1) + "\' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void i(char c) {
        int v = this.currentPosition;
        if(v > 0 && c == 34) {
            try {
                this.currentPosition = v - 1;
                String s = this.consumeStringLenient();
            }
            catch(Throwable throwable0) {
                this.currentPosition = v;
                throw throwable0;
            }
            this.currentPosition = v;
            if(A.areEqual(s, "null")) {
                this.fail("Expected string literal but \'null\' literal was found", this.currentPosition - 1, "Use \'coerceInputValues = true\' in \'Json {}\' builder to coerce nulls if property has a default value.");
                throw new KotlinNothingValueException();
            }
        }
        a.fail$kotlinx_serialization_json$default(this, b.charToTokenClass(c), false, 2, null);
        throw new KotlinNothingValueException();
    }

    public int indexOf(char c, int v) {
        return T.indexOf$default(this.getSource(), c, v, false, 4, null);
    }

    public final boolean isNotEof() {
        return this.peekNextToken() != 10;
    }

    public abstract String peekLeadingMatchingValue(String arg1, boolean arg2);

    public final byte peekNextToken() {
        CharSequence charSequence0 = this.getSource();
        int v = this.currentPosition;
        int v1;
        while((v1 = this.prefetchOrEof(v)) != -1) {
            int v2 = charSequence0.charAt(v1);
            if(v2 != 10 && v2 != 0x20 && v2 != 13 && v2 != 9) {
                this.currentPosition = v1;
                return b.charToTokenClass(((char)v2));
            }
            v = v1 + 1;
        }
        this.currentPosition = -1;
        return 10;
    }

    public final String peekString(boolean z) {
        String s;
        int v = this.peekNextToken();
        if(z) {
            if(v != 0 && v != 1) {
                return null;
            }
            s = this.consumeStringLenient();
        }
        else {
            if(v != 1) {
                return null;
            }
            s = this.consumeString();
        }
        this.a = s;
        return s;
    }

    public abstract int prefetchOrEof(int arg1);

    public final void require$kotlinx_serialization_json(boolean z, int v, U7.a a0) {
        A.checkNotNullParameter(a0, "message");
        if(z) {
            return;
        }
        a.fail$default(this, ((String)a0.invoke()), v, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public static void require$kotlinx_serialization_json$default(a a0, boolean z, int v, U7.a a1, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: require");
        }
        if((v1 & 2) != 0) {
            v = a0.currentPosition;
        }
        A.checkNotNullParameter(a1, "message");
        if(z) {
            return;
        }
        a.fail$default(a0, ((String)a1.invoke()), v, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final void skipElement(boolean z) {
        ArrayList arrayList0 = new ArrayList();
        int v = this.peekNextToken();
        if(v != 8 && v != 6) {
            this.consumeStringLenient();
            return;
        }
    alab1:
        while(true) {
            int v1 = this.peekNextToken();
            switch(v1) {
                case 7: {
                    if(((Number)s0.last(arrayList0)).byteValue() != 6) {
                        throw w.JsonDecodingException(this.currentPosition, "found } instead of ] at path: " + this.path, this.getSource());
                    }
                    n0.removeLast(arrayList0);
                    break;
                }
                case 6: 
                case 8: {
                    arrayList0.add(((byte)v1));
                    break;
                }
                case 9: {
                    if(((Number)s0.last(arrayList0)).byteValue() != 8) {
                        break alab1;
                    }
                    n0.removeLast(arrayList0);
                    break;
                }
                case 10: {
                    a.fail$default(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            this.consumeNextToken();
            if(arrayList0.size() == 0) {
                return;
            }
        }
        throw w.JsonDecodingException(this.currentPosition, "found ] instead of } at path: " + this.path, this.getSource());
    }

    public int skipWhitespaces() {
        int v = this.currentPosition;
    alab1:
        int v1;
        while((v1 = this.prefetchOrEof(v)) != -1) {
            switch(this.getSource().charAt(v1)) {
                case 9: 
                case 10: 
                case 13: 
                case 0x20: {
                    v = v1 + 1;
                    break;
                }
                default: {
                    break alab1;
                }
            }
        }
        this.currentPosition = v1;
        return v1;
    }

    public String substring(int v, int v1) {
        return this.getSource().subSequence(v, v1).toString();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("JsonReader(source=\'");
        stringBuilder0.append(this.getSource());
        stringBuilder0.append("\', currentPosition=");
        return e.r(stringBuilder0, this.currentPosition, ')');
    }

    public abstract boolean tryConsumeComma();

    public final boolean tryConsumeNull(boolean z) {
        int v = this.prefetchOrEof(this.skipWhitespaces());
        int v1 = this.getSource().length() - v;
        if(v1 >= 4 && v != -1) {
            for(int v2 = 0; v2 < 4; ++v2) {
                if("null".charAt(v2) != this.getSource().charAt(v + v2)) {
                    return false;
                }
            }
            if(v1 > 4 && b.charToTokenClass(this.getSource().charAt(v + 4)) == 0) {
                return false;
            }
            if(z) {
                this.currentPosition = v + 4;
            }
            return true;
        }
        return false;
    }

    public static boolean tryConsumeNull$default(a a0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if((v & 1) != 0) {
            z = true;
        }
        return a0.tryConsumeNull(z);
    }
}

