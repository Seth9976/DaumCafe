package kotlin.jvm.internal;

import T7.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.text.T;

public final class p {
    public p(s s0) {
        super();
    }

    public static String a(String s) {
        switch(s) {
            case "boolean": 
            case "java.lang.Boolean": {
                return "kotlin.Boolean";
            }
            case "byte": 
            case "java.lang.Byte": {
                return "kotlin.Byte";
            }
            case "char": 
            case "java.lang.Character": {
                return "kotlin.Char";
            }
            case "double": 
            case "java.lang.Double": {
                return "kotlin.Double";
            }
            case "float": 
            case "java.lang.Float": {
                return "kotlin.Float";
            }
            case "int": 
            case "java.lang.Integer": {
                return "kotlin.Int";
            }
            case "java.lang.CharSequence": {
                return "kotlin.CharSequence";
            }
            case "java.lang.Cloneable": {
                return "kotlin.Cloneable";
            }
            case "java.lang.Comparable": {
                return "kotlin.Comparable";
            }
            case "java.lang.Enum": {
                return "kotlin.Enum";
            }
            case "java.lang.Iterable": {
                return "kotlin.collections.Iterable";
            }
            case "java.lang.Long": 
            case "long": {
                return "kotlin.Long";
            }
            case "java.lang.Number": {
                return "kotlin.Number";
            }
            case "java.lang.Object": {
                return "kotlin.Any";
            }
            case "java.lang.Short": 
            case "short": {
                return "kotlin.Short";
            }
            case "java.lang.String": {
                return "kotlin.String";
            }
            case "java.lang.Throwable": {
                return "kotlin.Throwable";
            }
            case "java.lang.annotation.Annotation": {
                return "kotlin.Annotation";
            }
            case "java.util.Collection": {
                return "kotlin.collections.Collection";
            }
            case "java.util.Iterator": {
                return "kotlin.collections.Iterator";
            }
            case "java.util.List": {
                return "kotlin.collections.List";
            }
            case "java.util.ListIterator": {
                return "kotlin.collections.ListIterator";
            }
            case "java.util.Map": {
                return "kotlin.collections.Map";
            }
            case "java.util.Map$Entry": {
                return "kotlin.collections.Map.Entry";
            }
            case "java.util.Set": {
                return "kotlin.collections.Set";
            }
            case "kotlin.jvm.functions.Function0": {
                return "kotlin.Function0";
            }
            case "kotlin.jvm.functions.Function1": {
                return "kotlin.Function1";
            }
            case "kotlin.jvm.functions.Function10": {
                return "kotlin.Function10";
            }
            case "kotlin.jvm.functions.Function11": {
                return "kotlin.Function11";
            }
            case "kotlin.jvm.functions.Function12": {
                return "kotlin.Function12";
            }
            case "kotlin.jvm.functions.Function13": {
                return "kotlin.Function13";
            }
            case "kotlin.jvm.functions.Function14": {
                return "kotlin.Function14";
            }
            case "kotlin.jvm.functions.Function15": {
                return "kotlin.Function15";
            }
            case "kotlin.jvm.functions.Function16": {
                return "kotlin.Function16";
            }
            case "kotlin.jvm.functions.Function17": {
                return "kotlin.Function17";
            }
            case "kotlin.jvm.functions.Function18": {
                return "kotlin.Function18";
            }
            case "kotlin.jvm.functions.Function19": {
                return "kotlin.Function19";
            }
            case "kotlin.jvm.functions.Function2": {
                return "kotlin.Function2";
            }
            case "kotlin.jvm.functions.Function20": {
                return "kotlin.Function20";
            }
            case "kotlin.jvm.functions.Function21": {
                return "kotlin.Function21";
            }
            case "kotlin.jvm.functions.Function22": {
                return "kotlin.Function22";
            }
            case "kotlin.jvm.functions.Function3": {
                return "kotlin.Function3";
            }
            case "kotlin.jvm.functions.Function4": {
                return "kotlin.Function4";
            }
            case "kotlin.jvm.functions.Function5": {
                return "kotlin.Function5";
            }
            case "kotlin.jvm.functions.Function6": {
                return "kotlin.Function6";
            }
            case "kotlin.jvm.functions.Function7": {
                return "kotlin.Function7";
            }
            case "kotlin.jvm.functions.Function8": {
                return "kotlin.Function8";
            }
            case "kotlin.jvm.functions.Function9": {
                return "kotlin.Function9";
            }
            case "kotlin.jvm.internal.BooleanCompanionObject": {
                return "kotlin.Boolean.Companion";
            }
            case "kotlin.jvm.internal.ByteCompanionObject": {
                return "kotlin.Byte.Companion";
            }
            case "kotlin.jvm.internal.CharCompanionObject": {
                return "kotlin.Char.Companion";
            }
            case "kotlin.jvm.internal.DoubleCompanionObject": {
                return "kotlin.Double.Companion";
            }
            case "kotlin.jvm.internal.EnumCompanionObject": {
                return "kotlin.Enum.Companion";
            }
            case "kotlin.jvm.internal.FloatCompanionObject": {
                return "kotlin.Float.Companion";
            }
            case "kotlin.jvm.internal.IntCompanionObject": {
                return "kotlin.Int.Companion";
            }
            case "kotlin.jvm.internal.LongCompanionObject": {
                return "kotlin.Long.Companion";
            }
            case "kotlin.jvm.internal.ShortCompanionObject": {
                return "kotlin.Short.Companion";
            }
            case "kotlin.jvm.internal.StringCompanionObject": {
                return "kotlin.String.Companion";
            }
            default: {
                return null;
            }
        }
    }

    public static String b(String s) {
        switch(s) {
            case "boolean": 
            case "java.lang.Boolean": {
                return "Boolean";
            }
            case "byte": 
            case "java.lang.Byte": {
                return "Byte";
            }
            case "char": 
            case "java.lang.Character": {
                return "Char";
            }
            case "double": 
            case "java.lang.Double": {
                return "Double";
            }
            case "float": 
            case "java.lang.Float": {
                return "Float";
            }
            case "int": 
            case "java.lang.Integer": {
                return "Int";
            }
            case "java.lang.CharSequence": {
                return "CharSequence";
            }
            case "java.lang.Cloneable": {
                return "Cloneable";
            }
            case "java.lang.Comparable": {
                return "Comparable";
            }
            case "java.lang.Enum": {
                return "Enum";
            }
            case "java.lang.Iterable": {
                return "Iterable";
            }
            case "java.lang.Long": 
            case "long": {
                return "Long";
            }
            case "java.lang.Number": {
                return "Number";
            }
            case "java.lang.Object": {
                return "Any";
            }
            case "java.lang.Short": 
            case "short": {
                return "Short";
            }
            case "java.lang.String": {
                return "String";
            }
            case "java.lang.Throwable": {
                return "Throwable";
            }
            case "java.lang.annotation.Annotation": {
                return "Annotation";
            }
            case "java.util.Collection": {
                return "Collection";
            }
            case "java.util.Iterator": {
                return "Iterator";
            }
            case "java.util.List": {
                return "List";
            }
            case "java.util.ListIterator": {
                return "ListIterator";
            }
            case "java.util.Map": {
                return "Map";
            }
            case "java.util.Map$Entry": {
                return "Entry";
            }
            case "java.util.Set": {
                return "Set";
            }
            case "kotlin.jvm.functions.Function0": {
                return "Function0";
            }
            case "kotlin.jvm.functions.Function1": {
                return "Function1";
            }
            case "kotlin.jvm.functions.Function10": {
                return "Function10";
            }
            case "kotlin.jvm.functions.Function11": {
                return "Function11";
            }
            case "kotlin.jvm.functions.Function12": {
                return "Function12";
            }
            case "kotlin.jvm.functions.Function13": {
                return "Function13";
            }
            case "kotlin.jvm.functions.Function14": {
                return "Function14";
            }
            case "kotlin.jvm.functions.Function15": {
                return "Function15";
            }
            case "kotlin.jvm.functions.Function16": {
                return "Function16";
            }
            case "kotlin.jvm.functions.Function17": {
                return "Function17";
            }
            case "kotlin.jvm.functions.Function18": {
                return "Function18";
            }
            case "kotlin.jvm.functions.Function19": {
                return "Function19";
            }
            case "kotlin.jvm.functions.Function2": {
                return "Function2";
            }
            case "kotlin.jvm.functions.Function20": {
                return "Function20";
            }
            case "kotlin.jvm.functions.Function21": {
                return "Function21";
            }
            case "kotlin.jvm.functions.Function22": {
                return "Function22";
            }
            case "kotlin.jvm.functions.Function3": {
                return "Function3";
            }
            case "kotlin.jvm.functions.Function4": {
                return "Function4";
            }
            case "kotlin.jvm.functions.Function5": {
                return "Function5";
            }
            case "kotlin.jvm.functions.Function6": {
                return "Function6";
            }
            case "kotlin.jvm.functions.Function7": {
                return "Function7";
            }
            case "kotlin.jvm.functions.Function8": {
                return "Function8";
            }
            case "kotlin.jvm.functions.Function9": {
                return "Function9";
            }
            case "kotlin.jvm.internal.BooleanCompanionObject": 
            case "kotlin.jvm.internal.ByteCompanionObject": 
            case "kotlin.jvm.internal.CharCompanionObject": 
            case "kotlin.jvm.internal.DoubleCompanionObject": 
            case "kotlin.jvm.internal.EnumCompanionObject": 
            case "kotlin.jvm.internal.FloatCompanionObject": 
            case "kotlin.jvm.internal.IntCompanionObject": 
            case "kotlin.jvm.internal.LongCompanionObject": 
            case "kotlin.jvm.internal.ShortCompanionObject": 
            case "kotlin.jvm.internal.StringCompanionObject": {
                return "Companion";
            }
            default: {
                return null;
            }
        }
    }

    public final String getClassQualifiedName(Class class0) {
        A.checkNotNullParameter(class0, "jClass");
        String s = null;
        if(!class0.isAnonymousClass() && !class0.isLocalClass()) {
            if(class0.isArray()) {
                Class class1 = class0.getComponentType();
                if(class1.isPrimitive()) {
                    String s1 = class1.getName();
                    A.checkNotNullExpressionValue(s1, "getName(...)");
                    String s2 = p.a(s1);
                    if(s2 != null) {
                        s = s2 + "Array";
                    }
                }
                return s == null ? "kotlin.Array" : s;
            }
            String s3 = class0.getName();
            A.checkNotNullExpressionValue(s3, "getName(...)");
            s = p.a(s3);
            return s == null ? class0.getCanonicalName() : s;
        }
        return null;
    }

    public final String getClassSimpleName(Class class0) {
        A.checkNotNullParameter(class0, "jClass");
        String s = null;
        if(!class0.isAnonymousClass()) {
            if(class0.isLocalClass()) {
                String s1 = class0.getSimpleName();
                Method method0 = class0.getEnclosingMethod();
                if(method0 != null) {
                    A.checkNotNull(s1);
                    String s2 = T.substringAfter$default(s1, method0.getName() + '$', null, 2, null);
                    if(s2 != null) {
                        return s2;
                    }
                }
                Constructor constructor0 = class0.getEnclosingConstructor();
                if(constructor0 != null) {
                    A.checkNotNull(s1);
                    return T.substringAfter$default(s1, constructor0.getName() + '$', null, 2, null);
                }
                A.checkNotNull(s1);
                return T.substringAfter$default(s1, '$', null, 2, null);
            }
            if(class0.isArray()) {
                Class class1 = class0.getComponentType();
                if(class1.isPrimitive()) {
                    String s3 = class1.getName();
                    A.checkNotNullExpressionValue(s3, "getName(...)");
                    String s4 = p.b(s3);
                    if(s4 != null) {
                        s = s4 + "Array";
                    }
                }
                return s == null ? "Array" : s;
            }
            String s5 = class0.getName();
            A.checkNotNullExpressionValue(s5, "getName(...)");
            s = p.b(s5);
            return s == null ? class0.getSimpleName() : s;
        }
        return null;
    }

    public final boolean isInstance(Object object0, Class class0) {
        A.checkNotNullParameter(class0, "jClass");
        Map map0 = q.access$getFUNCTION_CLASSES$cp();
        A.checkNotNull(map0, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer integer0 = (Integer)map0.get(class0);
        if(integer0 != null) {
            return M.isFunctionOfArity(object0, integer0.intValue());
        }
        if(class0.isPrimitive()) {
            class0 = a.getJavaObjectType(a.getKotlinClass(class0));
        }
        return class0.isInstance(object0);
    }
}

