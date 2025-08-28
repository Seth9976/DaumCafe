package org.checkerframework.checker.formatter.qual;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ConversionCategory extends Enum {
    private static final ConversionCategory[] $VALUES;
    public static final enum ConversionCategory CHAR;
    public static final enum ConversionCategory CHAR_AND_INT;
    public static final enum ConversionCategory FLOAT;
    public static final enum ConversionCategory GENERAL;
    public static final enum ConversionCategory INT;
    public static final enum ConversionCategory INT_AND_TIME;
    public static final enum ConversionCategory NULL;
    public static final enum ConversionCategory TIME;
    public static final enum ConversionCategory UNUSED;
    public final String chars;
    public final Class[] types;

    static {
        ConversionCategory.GENERAL = new ConversionCategory("GENERAL", 0, "bBhHsS", null);
        ConversionCategory.CHAR = new ConversionCategory("CHAR", 1, "cC", new Class[]{Character.class, Byte.class, Short.class, Integer.class});
        ConversionCategory.INT = new ConversionCategory("INT", 2, "doxX", new Class[]{Byte.class, Short.class, Integer.class, Long.class, BigInteger.class});
        ConversionCategory.FLOAT = new ConversionCategory("FLOAT", 3, "eEfgGaA", new Class[]{Float.class, Double.class, BigDecimal.class});
        ConversionCategory.TIME = new ConversionCategory("TIME", 4, "tT", new Class[]{Long.class, Calendar.class, Date.class});
        ConversionCategory.CHAR_AND_INT = new ConversionCategory("CHAR_AND_INT", 5, null, new Class[]{Byte.class, Short.class, Integer.class});
        ConversionCategory.INT_AND_TIME = new ConversionCategory("INT_AND_TIME", 6, null, new Class[]{Long.class});
        ConversionCategory.NULL = new ConversionCategory("NULL", 7, null, new Class[0]);
        ConversionCategory.UNUSED = new ConversionCategory("UNUSED", 8, null, null);
        ConversionCategory.$VALUES = new ConversionCategory[]{ConversionCategory.GENERAL, ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME, ConversionCategory.CHAR_AND_INT, ConversionCategory.INT_AND_TIME, ConversionCategory.NULL, ConversionCategory.UNUSED};
    }

    private ConversionCategory(String s, int v, String s1, Class[] arr_class) {
        super(s, v);
        this.chars = s1;
        if(arr_class == null) {
            this.types = null;
            return;
        }
        ArrayList arrayList0 = new ArrayList(arr_class.length);
        for(int v1 = 0; v1 < arr_class.length; ++v1) {
            Class class0 = arr_class[v1];
            arrayList0.add(class0);
            Class class1 = ConversionCategory.unwrapPrimitive(class0);
            if(class1 != null) {
                arrayList0.add(class1);
            }
        }
        this.types = (Class[])arrayList0.toArray(new Class[arrayList0.size()]);
    }

    private static Set arrayToSet(Object[] arr_object) {
        return new HashSet(Arrays.asList(arr_object));
    }

    public static ConversionCategory fromConversionChar(char c) {
        ConversionCategory[] arr_conversionCategory = {ConversionCategory.GENERAL, ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME};
        for(int v = 0; v < 5; ++v) {
            ConversionCategory conversionCategory0 = arr_conversionCategory[v];
            if(conversionCategory0.chars.contains(String.valueOf(c))) {
                return conversionCategory0;
            }
        }
        throw new IllegalArgumentException("Bad conversion character " + c);
    }

    public static ConversionCategory intersect(ConversionCategory conversionCategory0, ConversionCategory conversionCategory1) {
        ConversionCategory conversionCategory2 = ConversionCategory.UNUSED;
        if(conversionCategory0 == conversionCategory2) {
            return conversionCategory1;
        }
        if(conversionCategory1 == conversionCategory2) {
            return conversionCategory0;
        }
        ConversionCategory conversionCategory3 = ConversionCategory.GENERAL;
        if(conversionCategory0 == conversionCategory3) {
            return conversionCategory1;
        }
        if(conversionCategory1 == conversionCategory3) {
            return conversionCategory0;
        }
        Set set0 = ConversionCategory.arrayToSet(conversionCategory0.types);
        set0.retainAll(ConversionCategory.arrayToSet(conversionCategory1.types));
        ConversionCategory[] arr_conversionCategory = {ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME, ConversionCategory.CHAR_AND_INT, ConversionCategory.INT_AND_TIME, ConversionCategory.NULL};
        for(int v = 0; v < 7; ++v) {
            ConversionCategory conversionCategory4 = arr_conversionCategory[v];
            if(ConversionCategory.arrayToSet(conversionCategory4.types).equals(set0)) {
                return conversionCategory4;
            }
        }
        throw new RuntimeException();
    }

    public boolean isAssignableFrom(Class class0) {
        Class[] arr_class = this.types;
        if(arr_class == null) {
            return true;
        }
        if(class0 == Void.TYPE) {
            return true;
        }
        for(int v = 0; v < arr_class.length; ++v) {
            if(arr_class[v].isAssignableFrom(class0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSubsetOf(ConversionCategory conversionCategory0, ConversionCategory conversionCategory1) {
        return ConversionCategory.intersect(conversionCategory0, conversionCategory1) == conversionCategory0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.name());
        stringBuilder0.append(" conversion category");
        if(this.types != null && this.types.length != 0) {
            StringJoiner stringJoiner0 = new StringJoiner(", ", "(one of: ", ")");
            Class[] arr_class = this.types;
            for(int v = 0; v < arr_class.length; ++v) {
                stringJoiner0.add(arr_class[v].getSimpleName());
            }
            stringBuilder0.append(" ");
            stringBuilder0.append(stringJoiner0);
            return stringBuilder0.toString();
        }
        return stringBuilder0.toString();
    }

    public static ConversionCategory union(ConversionCategory conversionCategory0, ConversionCategory conversionCategory1) {
        ConversionCategory conversionCategory2 = ConversionCategory.UNUSED;
        if(conversionCategory0 != conversionCategory2 && conversionCategory1 != conversionCategory2) {
            conversionCategory2 = ConversionCategory.GENERAL;
            if(conversionCategory0 != conversionCategory2 && conversionCategory1 != conversionCategory2) {
                ConversionCategory conversionCategory3 = ConversionCategory.CHAR_AND_INT;
                if(conversionCategory0 != conversionCategory3 || conversionCategory1 != ConversionCategory.INT_AND_TIME) {
                    ConversionCategory conversionCategory4 = ConversionCategory.INT_AND_TIME;
                    if(conversionCategory0 != conversionCategory4 || conversionCategory1 != conversionCategory3) {
                        Set set0 = ConversionCategory.arrayToSet(conversionCategory0.types);
                        set0.addAll(ConversionCategory.arrayToSet(conversionCategory1.types));
                        ConversionCategory[] arr_conversionCategory = {ConversionCategory.NULL, conversionCategory3, conversionCategory4, ConversionCategory.CHAR, ConversionCategory.INT, ConversionCategory.FLOAT, ConversionCategory.TIME};
                        for(int v = 0; v < 7; ++v) {
                            ConversionCategory conversionCategory5 = arr_conversionCategory[v];
                            if(ConversionCategory.arrayToSet(conversionCategory5.types).equals(set0)) {
                                return conversionCategory5;
                            }
                        }
                        return ConversionCategory.GENERAL;
                    }
                }
                return ConversionCategory.INT;
            }
        }
        return conversionCategory2;
    }

    private static Class unwrapPrimitive(Class class0) {
        if(class0 == Byte.class) {
            return Byte.TYPE;
        }
        if(class0 == Character.class) {
            return Character.TYPE;
        }
        if(class0 == Short.class) {
            return Short.TYPE;
        }
        if(class0 == Integer.class) {
            return Integer.TYPE;
        }
        if(class0 == Long.class) {
            return Long.TYPE;
        }
        if(class0 == Float.class) {
            return Float.TYPE;
        }
        if(class0 == Double.class) {
            return Double.TYPE;
        }
        return class0 == Boolean.class ? Boolean.TYPE : null;
    }

    public static ConversionCategory valueOf(String s) {
        return (ConversionCategory)Enum.valueOf(ConversionCategory.class, s);
    }

    public static ConversionCategory[] values() {
        return (ConversionCategory[])ConversionCategory.$VALUES.clone();
    }
}

