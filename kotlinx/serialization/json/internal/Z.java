package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlinx.serialization.a;
import kotlinx.serialization.json.DecodeSequenceMode;
import kotlinx.serialization.json.b;

public abstract class z {
    public static final Iterator JsonIterator(DecodeSequenceMode decodeSequenceMode0, b b0, T t0, a a0) {
        DecodeSequenceMode decodeSequenceMode1;
        A.checkNotNullParameter(decodeSequenceMode0, "mode");
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(t0, "lexer");
        A.checkNotNullParameter(a0, "deserializer");
        int[] arr_v = y.$EnumSwitchMapping$0;
        int v = arr_v[decodeSequenceMode0.ordinal()];
        if(v == 1) {
            decodeSequenceMode1 = DecodeSequenceMode.WHITESPACE_SEPARATED;
        }
        else {
            switch(v) {
                case 2: {
                    if(t0.peekNextToken() == 8) {
                        t0.consumeNextToken(8);
                        decodeSequenceMode1 = DecodeSequenceMode.ARRAY_WRAPPED;
                        break;
                    }
                    kotlinx.serialization.json.internal.a.fail$kotlinx_serialization_json$default(t0, 8, false, 2, null);
                    throw new KotlinNothingValueException();
                }
                case 3: {
                    if(t0.peekNextToken() == 8) {
                        t0.consumeNextToken(8);
                        decodeSequenceMode1 = DecodeSequenceMode.ARRAY_WRAPPED;
                    }
                    else {
                        decodeSequenceMode1 = DecodeSequenceMode.WHITESPACE_SEPARATED;
                    }
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        switch(arr_v[decodeSequenceMode1.ordinal()]) {
            case 1: {
                return new kotlinx.serialization.json.internal.A(b0, t0, a0);
            }
            case 2: {
                return new x(b0, t0, a0);
            }
            case 3: {
                throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

