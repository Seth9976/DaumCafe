package kotlinx.serialization.json.internal;

import U7.l;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import kotlin.text.Y;

public final class a0 extends a {
    public final String c;

    public a0(String s) {
        A.checkNotNullParameter(s, "source");
        super();
        this.c = s;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public boolean canConsumeValue() {
        int v = this.currentPosition;
        int v1 = 0;
        if(v == -1) {
            return false;
        }
        while(true) {
            String s = this.c;
            if(v >= s.length()) {
                break;
            }
            int v2 = s.charAt(v);
            if(v2 != 9 && v2 != 10 && v2 != 13 && v2 != 0x20) {
                this.currentPosition = v;
                if(v2 == 44 || v2 == 58 || v2 == 93 || v2 == 0x7D) {
                    v1 = 1;
                }
                return v1 ^ 1;
            }
            ++v;
        }
        this.currentPosition = v;
        return false;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public String consumeKeyString() {
        String s;
        this.consumeNextToken('\"');
        int v = this.currentPosition;
        int v1 = T.indexOf$default(this.c, '\"', v, false, 4, null);
        if(v1 != -1) {
            for(int v2 = v; true; ++v2) {
                s = this.c;
                if(v2 >= v1) {
                    break;
                }
                if(s.charAt(v2) == 92) {
                    return this.f(s, this.currentPosition, v2);
                }
            }
            this.currentPosition = v1 + 1;
            String s1 = s.substring(v, v1);
            A.checkNotNullExpressionValue(s1, "substring(...)");
            return s1;
        }
        this.consumeStringLenient();
        this.fail$kotlinx_serialization_json(1, false);
        throw new KotlinNothingValueException();
    }

    @Override  // kotlinx.serialization.json.internal.a
    public byte consumeNextToken() {
        int v;
        while((v = this.currentPosition) != -1) {
            String s = this.c;
            if(v >= s.length()) {
                break;
            }
            int v1 = this.currentPosition;
            this.currentPosition = v1 + 1;
            byte b = b.charToTokenClass(s.charAt(v1));
            if(b != 3) {
                return b;
            }
        }
        return 10;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public void consumeNextToken(char c) {
        if(this.currentPosition != -1) {
            while(true) {
                String s = this.c;
                if(this.currentPosition >= s.length()) {
                    break;
                }
                int v = this.currentPosition;
                this.currentPosition = v + 1;
                int v1 = s.charAt(v);
                if(v1 != 9 && v1 != 10 && v1 != 13 && v1 != 0x20) {
                    if(v1 == c) {
                        return;
                    }
                    this.i(c);
                    throw null;
                }
            }
            this.currentPosition = -1;
            this.i(c);
            throw null;
        }
        this.i(c);
        throw null;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public void consumeStringChunked(boolean z, l l0) {
        A.checkNotNullParameter(l0, "consumeChunk");
        for(Object object0: Y.chunked((z ? this.consumeStringLenient() : this.consumeString()), 0x4000)) {
            l0.invoke(object0);
        }
    }

    @Override  // kotlinx.serialization.json.internal.a
    public CharSequence getSource() {
        return this.c;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public String peekLeadingMatchingValue(String s, boolean z) {
        String s1;
        A.checkNotNullParameter(s, "keyToMatch");
        int v = this.currentPosition;
        try {
            if(this.consumeNextToken() == 6 && A.areEqual(this.peekString(z), s)) {
                this.discardPeeked();
                if(this.consumeNextToken() == 5) {
                    s1 = this.peekString(z);
                    goto label_11;
                }
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            this.currentPosition = v;
            this.discardPeeked();
            throw throwable0;
        }
    label_11:
        this.currentPosition = v;
        this.discardPeeked();
        return s1;
    label_14:
        this.currentPosition = v;
        this.discardPeeked();
        return null;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public int prefetchOrEof(int v) {
        return v < this.c.length() ? v : -1;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public int skipWhitespaces() {
        int v = this.currentPosition;
        if(v == -1) {
            return -1;
        }
        while(v < this.c.length() && (this.c.charAt(v) == 9 || this.c.charAt(v) == 10 || this.c.charAt(v) == 13 || this.c.charAt(v) == 0x20)) {
            ++v;
        }
        this.currentPosition = v;
        return v;
    }

    @Override  // kotlinx.serialization.json.internal.a
    public boolean tryConsumeComma() {
        int v = this.skipWhitespaces();
        if(v != this.c.length() && v != -1 && this.c.charAt(v) == 44) {
            ++this.currentPosition;
            return true;
        }
        return false;
    }
}

