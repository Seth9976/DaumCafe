package com.google.gson;

import com.google.gson.internal.O;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import v6.b;

public final class l {
    @Deprecated
    public l() {
        super();
    }

    @Deprecated
    public i parse(Reader reader0) {
        return l.parseReader(reader0);
    }

    @Deprecated
    public i parse(String s) {
        return l.parseString(s);
    }

    @Deprecated
    public i parse(b b0) {
        return l.parseReader(b0);
    }

    public static i parseReader(Reader reader0) {
        try {
            b b0 = new b(reader0);
            i i0 = l.parseReader(b0);
            if(!i0.isJsonNull() && b0.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return i0;
        }
        catch(MalformedJsonException malformedJsonException0) {
            throw new JsonSyntaxException(malformedJsonException0);
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
        catch(NumberFormatException numberFormatException0) {
            throw new JsonSyntaxException(numberFormatException0);
        }
    }

    public static i parseReader(b b0) {
        i i0;
        boolean z = b0.isLenient();
        b0.setLenient(true);
        try {
            try {
                i0 = O.parse(b0);
            }
            catch(StackOverflowError stackOverflowError0) {
                throw new JsonParseException("Failed parsing JSON source: " + b0 + " to Json", stackOverflowError0);
            }
            catch(OutOfMemoryError outOfMemoryError0) {
                throw new JsonParseException("Failed parsing JSON source: " + b0 + " to Json", outOfMemoryError0);
            }
        }
        catch(Throwable throwable0) {
            b0.setLenient(z);
            throw throwable0;
        }
        b0.setLenient(z);
        return i0;
    }

    public static i parseString(String s) {
        return l.parseReader(new StringReader(s));
    }
}

