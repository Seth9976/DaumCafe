package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

public final class m extends i {
    public final Serializable b;

    public m(Boolean boolean0) {
        super();
        Objects.requireNonNull(boolean0);
        this.b = boolean0;
    }

    public m(Character character0) {
        super();
        Objects.requireNonNull(character0);
        this.b = character0.toString();
    }

    public m(Number number0) {
        super();
        Objects.requireNonNull(number0);
        this.b = number0;
    }

    public m(String s) {
        super();
        Objects.requireNonNull(s);
        this.b = s;
    }

    // 去混淆评级： 中等(60)
    public static boolean a(m m0) {
        return m0.b instanceof Number && (((Number)m0.b) instanceof BigInteger || ((Number)m0.b) instanceof Long || ((Number)m0.b) instanceof Integer || ((Number)m0.b) instanceof Short || ((Number)m0.b) instanceof Byte);
    }

    @Override  // com.google.gson.i
    public i deepCopy() {
        return this;
    }

    public m deepCopy() [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(m.class == class0) {
                Serializable serializable0 = this.b;
                Serializable serializable1 = ((m)object0).b;
                if(serializable0 == null) {
                    return serializable1 == null;
                }
                if(m.a(this) && m.a(((m)object0))) {
                    return this.getAsNumber().longValue() == ((m)object0).getAsNumber().longValue();
                }
                if(serializable0 instanceof Number && serializable1 instanceof Number) {
                    double f = this.getAsNumber().doubleValue();
                    double f1 = ((m)object0).getAsNumber().doubleValue();
                    return f == f1 || Double.isNaN(f) && Double.isNaN(f1);
                }
                return serializable0.equals(serializable1);
            }
        }
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public BigDecimal getAsBigDecimal() {
        return this.b instanceof BigDecimal ? ((BigDecimal)this.b) : new BigDecimal(this.getAsString());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public BigInteger getAsBigInteger() {
        return this.b instanceof BigInteger ? ((BigInteger)this.b) : new BigInteger(this.getAsString());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public boolean getAsBoolean() {
        return this.isBoolean() ? ((Boolean)this.b).booleanValue() : Boolean.parseBoolean(this.getAsString());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public byte getAsByte() {
        return this.isNumber() ? this.getAsNumber().byteValue() : Byte.parseByte(this.getAsString());
    }

    @Override  // com.google.gson.i
    @Deprecated
    public char getAsCharacter() {
        String s = this.getAsString();
        if(s.isEmpty()) {
            throw new UnsupportedOperationException("String value is empty");
        }
        return s.charAt(0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public double getAsDouble() {
        return this.isNumber() ? this.getAsNumber().doubleValue() : Double.parseDouble(this.getAsString());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public float getAsFloat() {
        return this.isNumber() ? this.getAsNumber().floatValue() : Float.parseFloat(this.getAsString());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public int getAsInt() {
        return this.isNumber() ? this.getAsNumber().intValue() : Integer.parseInt(this.getAsString());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public long getAsLong() {
        return this.isNumber() ? this.getAsNumber().longValue() : Long.parseLong(this.getAsString());
    }

    @Override  // com.google.gson.i
    public Number getAsNumber() {
        Serializable serializable0 = this.b;
        if(serializable0 instanceof Number) {
            return (Number)serializable0;
        }
        if(!(serializable0 instanceof String)) {
            throw new UnsupportedOperationException("Primitive is neither a number nor a string");
        }
        return new LazilyParsedNumber(((String)serializable0));
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.gson.i
    public short getAsShort() {
        return this.isNumber() ? this.getAsNumber().shortValue() : Short.parseShort(this.getAsString());
    }

    @Override  // com.google.gson.i
    public String getAsString() {
        Serializable serializable0 = this.b;
        if(serializable0 instanceof String) {
            return (String)serializable0;
        }
        if(this.isNumber()) {
            return this.getAsNumber().toString();
        }
        if(!this.isBoolean()) {
            throw new AssertionError("Unexpected value type: " + serializable0.getClass());
        }
        return ((Boolean)serializable0).toString();
    }

    @Override
    public int hashCode() {
        long v;
        Serializable serializable0 = this.b;
        if(serializable0 == null) {
            return 0x1F;
        }
        if(m.a(this)) {
            v = this.getAsNumber().longValue();
            return (int)(v ^ v >>> 0x20);
        }
        if(serializable0 instanceof Number) {
            v = Double.doubleToLongBits(this.getAsNumber().doubleValue());
            return (int)(v ^ v >>> 0x20);
        }
        return serializable0.hashCode();
    }

    public boolean isBoolean() {
        return this.b instanceof Boolean;
    }

    public boolean isNumber() {
        return this.b instanceof Number;
    }

    public boolean isString() {
        return this.b instanceof String;
    }
}

