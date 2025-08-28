package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.i;
import com.google.gson.v;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import u6.a;
import v6.b;
import v6.c;

public abstract class TypeAdapters {
    public static final TypeAdapter ATOMIC_BOOLEAN;
    public static final v ATOMIC_BOOLEAN_FACTORY;
    public static final TypeAdapter ATOMIC_INTEGER;
    public static final TypeAdapter ATOMIC_INTEGER_ARRAY;
    public static final v ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final v ATOMIC_INTEGER_FACTORY;
    public static final TypeAdapter BIG_DECIMAL;
    public static final TypeAdapter BIG_INTEGER;
    public static final TypeAdapter BIT_SET;
    public static final v BIT_SET_FACTORY;
    public static final TypeAdapter BOOLEAN;
    public static final TypeAdapter BOOLEAN_AS_STRING;
    public static final v BOOLEAN_FACTORY;
    public static final TypeAdapter BYTE;
    public static final v BYTE_FACTORY;
    public static final TypeAdapter CALENDAR;
    public static final v CALENDAR_FACTORY;
    public static final TypeAdapter CHARACTER;
    public static final v CHARACTER_FACTORY;
    public static final TypeAdapter CLASS;
    public static final v CLASS_FACTORY;
    public static final TypeAdapter CURRENCY;
    public static final v CURRENCY_FACTORY;
    public static final TypeAdapter DOUBLE;
    public static final v ENUM_FACTORY;
    public static final TypeAdapter FLOAT;
    public static final TypeAdapter INET_ADDRESS;
    public static final v INET_ADDRESS_FACTORY;
    public static final TypeAdapter INTEGER;
    public static final v INTEGER_FACTORY;
    public static final TypeAdapter JSON_ELEMENT;
    public static final v JSON_ELEMENT_FACTORY;
    public static final TypeAdapter LAZILY_PARSED_NUMBER;
    public static final TypeAdapter LOCALE;
    public static final v LOCALE_FACTORY;
    public static final TypeAdapter LONG;
    public static final TypeAdapter SHORT;
    public static final v SHORT_FACTORY;
    public static final TypeAdapter STRING;
    public static final TypeAdapter STRING_BUFFER;
    public static final v STRING_BUFFER_FACTORY;
    public static final TypeAdapter STRING_BUILDER;
    public static final v STRING_BUILDER_FACTORY;
    public static final v STRING_FACTORY;
    public static final TypeAdapter URI;
    public static final v URI_FACTORY;
    public static final TypeAdapter URL;
    public static final v URL_FACTORY;
    public static final TypeAdapter UUID;
    public static final v UUID_FACTORY;

    static {
        TypeAdapter typeAdapter0 = new TypeAdapters.1().nullSafe();
        TypeAdapters.CLASS = typeAdapter0;
        TypeAdapters.CLASS_FACTORY = TypeAdapters.newFactory(Class.class, typeAdapter0);
        TypeAdapter typeAdapter1 = new TypeAdapters.2().nullSafe();
        TypeAdapters.BIT_SET = typeAdapter1;
        TypeAdapters.BIT_SET_FACTORY = TypeAdapters.newFactory(BitSet.class, typeAdapter1);
        TypeAdapters.3 typeAdapters$30 = new TypeAdapters.3();
        TypeAdapters.BOOLEAN = typeAdapters$30;
        TypeAdapters.BOOLEAN_AS_STRING = new TypeAdapters.4();
        TypeAdapters.BOOLEAN_FACTORY = TypeAdapters.newFactory(Boolean.TYPE, Boolean.class, typeAdapters$30);
        TypeAdapters.5 typeAdapters$50 = new TypeAdapters.5();
        TypeAdapters.BYTE = typeAdapters$50;
        TypeAdapters.BYTE_FACTORY = TypeAdapters.newFactory(Byte.TYPE, Byte.class, typeAdapters$50);
        TypeAdapters.6 typeAdapters$60 = new TypeAdapters.6();
        TypeAdapters.SHORT = typeAdapters$60;
        TypeAdapters.SHORT_FACTORY = TypeAdapters.newFactory(Short.TYPE, Short.class, typeAdapters$60);
        TypeAdapters.7 typeAdapters$70 = new TypeAdapters.7();
        TypeAdapters.INTEGER = typeAdapters$70;
        TypeAdapters.INTEGER_FACTORY = TypeAdapters.newFactory(Integer.TYPE, Integer.class, typeAdapters$70);
        TypeAdapter typeAdapter2 = new TypeAdapters.8().nullSafe();
        TypeAdapters.ATOMIC_INTEGER = typeAdapter2;
        TypeAdapters.ATOMIC_INTEGER_FACTORY = TypeAdapters.newFactory(AtomicInteger.class, typeAdapter2);
        TypeAdapter typeAdapter3 = new TypeAdapters.9().nullSafe();
        TypeAdapters.ATOMIC_BOOLEAN = typeAdapter3;
        TypeAdapters.ATOMIC_BOOLEAN_FACTORY = TypeAdapters.newFactory(AtomicBoolean.class, typeAdapter3);
        TypeAdapter typeAdapter4 = new TypeAdapters.10().nullSafe();
        TypeAdapters.ATOMIC_INTEGER_ARRAY = typeAdapter4;
        TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY = TypeAdapters.newFactory(AtomicIntegerArray.class, typeAdapter4);
        TypeAdapters.LONG = new TypeAdapters.11();
        TypeAdapters.FLOAT = new TypeAdapters.12();
        TypeAdapters.DOUBLE = new TypeAdapters.13();
        TypeAdapters.14 typeAdapters$140 = new TypeAdapters.14();
        TypeAdapters.CHARACTER = typeAdapters$140;
        TypeAdapters.CHARACTER_FACTORY = TypeAdapters.newFactory(Character.TYPE, Character.class, typeAdapters$140);
        TypeAdapters.15 typeAdapters$150 = new TypeAdapters.15();
        TypeAdapters.STRING = typeAdapters$150;
        TypeAdapters.BIG_DECIMAL = new TypeAdapters.16();
        TypeAdapters.BIG_INTEGER = new TypeAdapters.17();
        TypeAdapters.LAZILY_PARSED_NUMBER = new TypeAdapters.18();
        TypeAdapters.STRING_FACTORY = TypeAdapters.newFactory(String.class, typeAdapters$150);
        TypeAdapters.19 typeAdapters$190 = new TypeAdapters.19();
        TypeAdapters.STRING_BUILDER = typeAdapters$190;
        TypeAdapters.STRING_BUILDER_FACTORY = TypeAdapters.newFactory(StringBuilder.class, typeAdapters$190);
        TypeAdapters.20 typeAdapters$200 = new TypeAdapters.20();
        TypeAdapters.STRING_BUFFER = typeAdapters$200;
        TypeAdapters.STRING_BUFFER_FACTORY = TypeAdapters.newFactory(StringBuffer.class, typeAdapters$200);
        TypeAdapters.21 typeAdapters$210 = new TypeAdapters.21();
        TypeAdapters.URL = typeAdapters$210;
        TypeAdapters.URL_FACTORY = TypeAdapters.newFactory(URL.class, typeAdapters$210);
        TypeAdapters.22 typeAdapters$220 = new TypeAdapters.22();
        TypeAdapters.URI = typeAdapters$220;
        TypeAdapters.URI_FACTORY = TypeAdapters.newFactory(URI.class, typeAdapters$220);
        TypeAdapters.23 typeAdapters$230 = new TypeAdapters.23();
        TypeAdapters.INET_ADDRESS = typeAdapters$230;
        TypeAdapters.INET_ADDRESS_FACTORY = TypeAdapters.newTypeHierarchyFactory(InetAddress.class, typeAdapters$230);
        TypeAdapters.24 typeAdapters$240 = new TypeAdapters.24();
        TypeAdapters.UUID = typeAdapters$240;
        TypeAdapters.UUID_FACTORY = TypeAdapters.newFactory(UUID.class, typeAdapters$240);
        TypeAdapter typeAdapter5 = new TypeAdapters.25().nullSafe();
        TypeAdapters.CURRENCY = typeAdapter5;
        TypeAdapters.CURRENCY_FACTORY = TypeAdapters.newFactory(Currency.class, typeAdapter5);
        TypeAdapters.26 typeAdapters$260 = new TypeAdapters.26();
        TypeAdapters.CALENDAR = typeAdapters$260;
        TypeAdapters.CALENDAR_FACTORY = TypeAdapters.newFactoryForMultipleTypes(Calendar.class, GregorianCalendar.class, typeAdapters$260);
        TypeAdapters.27 typeAdapters$270 = new TypeAdapters.27();
        TypeAdapters.LOCALE = typeAdapters$270;
        TypeAdapters.LOCALE_FACTORY = TypeAdapters.newFactory(Locale.class, typeAdapters$270);
        TypeAdapters.28 typeAdapters$280 = new TypeAdapters.28();
        TypeAdapters.JSON_ELEMENT = typeAdapters$280;
        TypeAdapters.JSON_ELEMENT_FACTORY = TypeAdapters.newTypeHierarchyFactory(i.class, typeAdapters$280);
        TypeAdapters.ENUM_FACTORY = new TypeAdapters.29();
    }

    public static v newFactory(Class class0, TypeAdapter typeAdapter0) {
        return new v(class0, typeAdapter0) {
            public final Class b;
            public final TypeAdapter c;

            {
                super();
                this.b = class0;
                this.c = typeAdapter0;
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                return a0.getRawType() == this.b ? this.c : null;
            }

            @Override
            public String toString() {
                return "Factory[type=" + this.b.getName() + ",adapter=" + this.c + "]";
            }
        };
    }

    public static v newFactory(Class class0, Class class1, TypeAdapter typeAdapter0) {
        return new v(class0, class1, typeAdapter0) {
            public final Class b;
            public final Class c;
            public final TypeAdapter d;

            {
                super();
                this.b = class0;
                this.c = class1;
                this.d = typeAdapter0;
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                Class class0 = a0.getRawType();
                return class0 == this.b || class0 == this.c ? this.d : null;
            }

            @Override
            public String toString() {
                return "Factory[type=" + this.c.getName() + "+" + this.b.getName() + ",adapter=" + this.d + "]";
            }
        };
    }

    public static v newFactory(a a0, TypeAdapter typeAdapter0) {
        return new v(a0, typeAdapter0) {
            public final a b;
            public final TypeAdapter c;

            {
                super();
                this.b = a0;
                this.c = typeAdapter0;
            }

            // 去混淆评级： 低(20)
            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                return a0.equals(this.b) ? this.c : null;
            }
        };
    }

    public static v newFactoryForMultipleTypes(Class class0, Class class1, TypeAdapter typeAdapter0) {
        return new v(class0, class1, typeAdapter0) {
            public final Class b;
            public final Class c;
            public final TypeAdapter d;

            {
                super();
                this.b = class0;
                this.c = class1;
                this.d = typeAdapter0;
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                Class class0 = a0.getRawType();
                return class0 == this.b || class0 == this.c ? this.d : null;
            }

            @Override
            public String toString() {
                return "Factory[type=" + this.b.getName() + "+" + this.c.getName() + ",adapter=" + this.d + "]";
            }
        };
    }

    public static v newTypeHierarchyFactory(Class class0, TypeAdapter typeAdapter0) {
        return new v(class0, typeAdapter0) {
            public final Class b;
            public final TypeAdapter c;

            {
                super();
                this.b = class0;
                this.c = typeAdapter0;
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                Class class0 = a0.getRawType();
                return !this.b.isAssignableFrom(class0) ? null : new TypeAdapter(class0) {
                    public final Class a;
                    public final com.google.gson.internal.bind.TypeAdapters.34 b;

                    {
                        this.b = typeAdapters$340;
                        this.a = class0;
                        super();
                    }

                    @Override  // com.google.gson.TypeAdapter
                    public Object read(b b0) {
                        Object object0 = this.b.c.read(b0);
                        if(object0 != null) {
                            Class class0 = this.a;
                            if(!class0.isInstance(object0)) {
                                throw new JsonSyntaxException("Expected a " + class0.getName() + " but was " + object0.getClass().getName() + "; at path " + b0.getPreviousPath());
                            }
                        }
                        return object0;
                    }

                    @Override  // com.google.gson.TypeAdapter
                    public void write(c c0, Object object0) {
                        this.b.c.write(c0, object0);
                    }
                };
            }

            @Override
            public String toString() {
                return "Factory[typeHierarchy=" + this.b.getName() + ",adapter=" + this.c + "]";
            }
        };
    }
}

