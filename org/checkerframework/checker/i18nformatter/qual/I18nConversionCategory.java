package org.checkerframework.checker.i18nformatter.qual;

import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class I18nConversionCategory extends Enum {
    private static final I18nConversionCategory[] $VALUES;
    public static final enum I18nConversionCategory DATE;
    public static final enum I18nConversionCategory GENERAL;
    public static final enum I18nConversionCategory NUMBER;
    public static final enum I18nConversionCategory UNUSED;
    static I18nConversionCategory[] namedCategories;
    public final String[] strings;
    public final Class[] types;

    static {
        I18nConversionCategory.UNUSED = new I18nConversionCategory("UNUSED", 0, null, null);
        I18nConversionCategory.GENERAL = new I18nConversionCategory("GENERAL", 1, null, null);
        I18nConversionCategory.DATE = new I18nConversionCategory("DATE", 2, new Class[]{Date.class, Number.class}, new String[]{"date", "time"});
        I18nConversionCategory.NUMBER = new I18nConversionCategory("NUMBER", 3, new Class[]{Number.class}, new String[]{"number", "choice"});
        I18nConversionCategory.$VALUES = new I18nConversionCategory[]{I18nConversionCategory.UNUSED, I18nConversionCategory.GENERAL, I18nConversionCategory.DATE, I18nConversionCategory.NUMBER};
        I18nConversionCategory.namedCategories = new I18nConversionCategory[]{I18nConversionCategory.DATE, I18nConversionCategory.NUMBER};
    }

    private I18nConversionCategory(String s, int v, Class[] arr_class, String[] arr_s) {
        super(s, v);
        this.types = arr_class;
        this.strings = arr_s;
    }

    private static Set arrayToSet(Object[] arr_object) {
        return new HashSet(Arrays.asList(arr_object));
    }

    public static I18nConversionCategory intersect(I18nConversionCategory i18nConversionCategory0, I18nConversionCategory i18nConversionCategory1) {
        I18nConversionCategory i18nConversionCategory2 = I18nConversionCategory.UNUSED;
        if(i18nConversionCategory0 == i18nConversionCategory2) {
            return i18nConversionCategory1;
        }
        if(i18nConversionCategory1 == i18nConversionCategory2) {
            return i18nConversionCategory0;
        }
        I18nConversionCategory i18nConversionCategory3 = I18nConversionCategory.GENERAL;
        if(i18nConversionCategory0 == i18nConversionCategory3) {
            return i18nConversionCategory1;
        }
        if(i18nConversionCategory1 == i18nConversionCategory3) {
            return i18nConversionCategory0;
        }
        Set set0 = I18nConversionCategory.arrayToSet(i18nConversionCategory0.types);
        set0.retainAll(I18nConversionCategory.arrayToSet(i18nConversionCategory1.types));
        I18nConversionCategory[] arr_i18nConversionCategory = {I18nConversionCategory.DATE, I18nConversionCategory.NUMBER};
        for(int v = 0; v < 2; ++v) {
            I18nConversionCategory i18nConversionCategory4 = arr_i18nConversionCategory[v];
            if(I18nConversionCategory.arrayToSet(i18nConversionCategory4.types).equals(set0)) {
                return i18nConversionCategory4;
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

    public static boolean isSubsetOf(I18nConversionCategory i18nConversionCategory0, I18nConversionCategory i18nConversionCategory1) {
        return I18nConversionCategory.intersect(i18nConversionCategory0, i18nConversionCategory1) == i18nConversionCategory0;
    }

    public static I18nConversionCategory stringToI18nConversionCategory(String s) {
        String s1 = s.toLowerCase();
        I18nConversionCategory[] arr_i18nConversionCategory = I18nConversionCategory.namedCategories;
        for(int v = 0; v < arr_i18nConversionCategory.length; ++v) {
            I18nConversionCategory i18nConversionCategory0 = arr_i18nConversionCategory[v];
            String[] arr_s = i18nConversionCategory0.strings;
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                if(arr_s[v1].equals(s1)) {
                    return i18nConversionCategory0;
                }
            }
        }
        throw new IllegalArgumentException("Invalid format type " + s1);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.name());
        if(this.types == null) {
            stringBuilder0.append(" conversion category (all types)");
            return stringBuilder0.toString();
        }
        StringJoiner stringJoiner0 = new StringJoiner(", ", " conversion category (one of: ", ")");
        Class[] arr_class = this.types;
        for(int v = 0; v < arr_class.length; ++v) {
            stringJoiner0.add(arr_class[v].getCanonicalName());
        }
        stringBuilder0.append(stringJoiner0);
        return stringBuilder0.toString();
    }

    public static I18nConversionCategory union(I18nConversionCategory i18nConversionCategory0, I18nConversionCategory i18nConversionCategory1) {
        I18nConversionCategory i18nConversionCategory2 = I18nConversionCategory.UNUSED;
        if(i18nConversionCategory0 != i18nConversionCategory2 && i18nConversionCategory1 != i18nConversionCategory2) {
            i18nConversionCategory2 = I18nConversionCategory.GENERAL;
            if(i18nConversionCategory0 != i18nConversionCategory2 && i18nConversionCategory1 != i18nConversionCategory2) {
                return i18nConversionCategory0 == I18nConversionCategory.DATE || i18nConversionCategory1 == I18nConversionCategory.DATE ? I18nConversionCategory.DATE : I18nConversionCategory.NUMBER;
            }
        }
        return i18nConversionCategory2;
    }

    public static I18nConversionCategory valueOf(String s) {
        return (I18nConversionCategory)Enum.valueOf(I18nConversionCategory.class, s);
    }

    public static I18nConversionCategory[] values() {
        return (I18nConversionCategory[])I18nConversionCategory.$VALUES.clone();
    }
}

