package kotlinx.serialization.json.internal;

import V7.a;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.json.b;

public final class x implements a, Iterator {
    public final b b;
    public final T c;
    public final kotlinx.serialization.a d;
    public boolean e;
    public boolean f;

    public x(b b0, T t0, kotlinx.serialization.a a0) {
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(t0, "lexer");
        A.checkNotNullParameter(a0, "deserializer");
        super();
        this.b = b0;
        this.c = t0;
        this.d = a0;
        this.e = true;
    }

    @Override
    public boolean hasNext() {
        if(this.f) {
            return false;
        }
        T t0 = this.c;
        if(t0.peekNextToken() == 9) {
            this.f = true;
            t0.consumeNextToken(9);
            if(t0.isNotEof()) {
                if(t0.peekNextToken() != 8) {
                    t0.expectEof();
                    return false;
                }
                kotlinx.serialization.json.internal.a.fail$default(this.c, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn\'t merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return false;
        }
        if(!t0.isNotEof() && !this.f) {
            kotlinx.serialization.json.internal.a.fail$kotlinx_serialization_json$default(t0, 9, false, 2, null);
            throw new KotlinNothingValueException();
        }
        return true;
    }

    @Override
    public Object next() {
        if(this.e) {
            this.e = false;
        }
        else {
            this.c.consumeNextToken(',');
        }
        r r0 = this.d.getDescriptor();
        return new W(this.b, WriteMode.OBJ, this.c, r0, null).decodeSerializableValue(this.d);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

