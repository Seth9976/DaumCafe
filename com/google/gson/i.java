package com.google.gson;

import com.google.gson.internal.O;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import v6.c;

public abstract class i {
    @Deprecated
    public i() {
        super();
    }

    public abstract i deepCopy();

    public BigDecimal getAsBigDecimal() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public BigInteger getAsBigInteger() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public boolean getAsBoolean() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public byte getAsByte() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    @Deprecated
    public char getAsCharacter() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public double getAsDouble() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public float getAsFloat() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public int getAsInt() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public f getAsJsonArray() {
        if(!this.isJsonArray()) {
            throw new IllegalStateException("Not a JSON Array: " + this);
        }
        return (f)this;
    }

    public j getAsJsonNull() {
        if(!this.isJsonNull()) {
            throw new IllegalStateException("Not a JSON Null: " + this);
        }
        return (j)this;
    }

    public k getAsJsonObject() {
        if(!this.isJsonObject()) {
            throw new IllegalStateException("Not a JSON Object: " + this);
        }
        return (k)this;
    }

    public m getAsJsonPrimitive() {
        if(!this.isJsonPrimitive()) {
            throw new IllegalStateException("Not a JSON Primitive: " + this);
        }
        return (m)this;
    }

    public long getAsLong() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public Number getAsNumber() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public short getAsShort() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public String getAsString() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public boolean isJsonArray() {
        return this instanceof f;
    }

    public boolean isJsonNull() {
        return this instanceof j;
    }

    public boolean isJsonObject() {
        return this instanceof k;
    }

    public boolean isJsonPrimitive() {
        return this instanceof m;
    }

    @Override
    public String toString() {
        try {
            StringWriter stringWriter0 = new StringWriter();
            c c0 = new c(stringWriter0);
            c0.setLenient(true);
            O.write(this, c0);
            return stringWriter0.toString();
        }
        catch(IOException iOException0) {
            throw new AssertionError(iOException0);
        }
    }
}

