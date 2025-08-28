package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.G;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KotlinTarget extends Enum {
    private static final KotlinTarget[] $VALUES;
    private static final Set ALL_TARGET_SET;
    public static final enum KotlinTarget ANNOTATION_CLASS;
    private static final List ANNOTATION_CLASS_LIST;
    public static final enum KotlinTarget ANONYMOUS_FUNCTION;
    public static final enum KotlinTarget BACKING_FIELD;
    public static final enum KotlinTarget CLASS;
    private static final List CLASS_LIST;
    public static final enum KotlinTarget CLASS_ONLY;
    public static final enum KotlinTarget COMPANION_OBJECT;
    private static final List COMPANION_OBJECT_LIST;
    public static final enum KotlinTarget CONSTRUCTOR;
    public static final m Companion;
    private static final Set DEFAULT_TARGET_SET;
    public static final enum KotlinTarget DESTRUCTURING_DECLARATION;
    public static final enum KotlinTarget ENUM_CLASS;
    public static final enum KotlinTarget ENUM_ENTRY;
    private static final List ENUM_ENTRY_LIST;
    private static final List ENUM_LIST;
    public static final enum KotlinTarget EXPRESSION;
    public static final enum KotlinTarget FIELD;
    public static final enum KotlinTarget FILE;
    private static final List FILE_LIST;
    public static final enum KotlinTarget FUNCTION;
    private static final List FUNCTION_LIST;
    public static final enum KotlinTarget INITIALIZER;
    public static final enum KotlinTarget INTERFACE;
    private static final List INTERFACE_LIST;
    public static final enum KotlinTarget LAMBDA_EXPRESSION;
    public static final enum KotlinTarget LOCAL_CLASS;
    private static final List LOCAL_CLASS_LIST;
    public static final enum KotlinTarget LOCAL_FUNCTION;
    public static final enum KotlinTarget LOCAL_VARIABLE;
    public static final enum KotlinTarget MEMBER_FUNCTION;
    public static final enum KotlinTarget MEMBER_PROPERTY;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITH_BACKING_FIELD;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITH_DELEGATE;
    public static final enum KotlinTarget OBJECT;
    private static final List OBJECT_LIST;
    public static final enum KotlinTarget OBJECT_LITERAL;
    public static final enum KotlinTarget PROPERTY;
    public static final enum KotlinTarget PROPERTY_GETTER;
    private static final List PROPERTY_GETTER_LIST;
    public static final enum KotlinTarget PROPERTY_PARAMETER;
    public static final enum KotlinTarget PROPERTY_SETTER;
    private static final List PROPERTY_SETTER_LIST;
    public static final enum KotlinTarget STANDALONE_OBJECT;
    public static final enum KotlinTarget STAR_PROJECTION;
    public static final enum KotlinTarget TOP_LEVEL_FUNCTION;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITH_DELEGATE;
    public static final enum KotlinTarget TYPE;
    public static final enum KotlinTarget TYPEALIAS;
    public static final enum KotlinTarget TYPE_PARAMETER;
    public static final enum KotlinTarget TYPE_PROJECTION;
    private static final Map USE_SITE_MAPPING;
    public static final enum KotlinTarget VALUE_PARAMETER;
    private final String description;
    private final boolean isDefault;
    private static final HashMap map;

    private static final KotlinTarget[] $values() [...] // Inlined contents

    static {
        Set set3;
        Set set2;
        Set set0;
        KotlinTarget.CLASS = new KotlinTarget("CLASS", 0, "class", false, 2, null);
        KotlinTarget.ANNOTATION_CLASS = new KotlinTarget("ANNOTATION_CLASS", 1, "annotation class", false, 2, null);
        KotlinTarget.TYPE_PARAMETER = new KotlinTarget("TYPE_PARAMETER", 2, "type parameter", false);
        KotlinTarget.PROPERTY = new KotlinTarget("PROPERTY", 3, "property", false, 2, null);
        KotlinTarget.FIELD = new KotlinTarget("FIELD", 4, "field", false, 2, null);
        KotlinTarget.LOCAL_VARIABLE = new KotlinTarget("LOCAL_VARIABLE", 5, "local variable", false, 2, null);
        KotlinTarget.VALUE_PARAMETER = new KotlinTarget("VALUE_PARAMETER", 6, "value parameter", false, 2, null);
        KotlinTarget.CONSTRUCTOR = new KotlinTarget("CONSTRUCTOR", 7, "constructor", false, 2, null);
        KotlinTarget.FUNCTION = new KotlinTarget("FUNCTION", 8, "function", false, 2, null);
        KotlinTarget.PROPERTY_GETTER = new KotlinTarget("PROPERTY_GETTER", 9, "getter", false, 2, null);
        KotlinTarget.PROPERTY_SETTER = new KotlinTarget("PROPERTY_SETTER", 10, "setter", false, 2, null);
        KotlinTarget.TYPE = new KotlinTarget("TYPE", 11, "type usage", false);
        KotlinTarget.EXPRESSION = new KotlinTarget("EXPRESSION", 12, "expression", false);
        KotlinTarget.FILE = new KotlinTarget("FILE", 13, "file", false);
        KotlinTarget.TYPEALIAS = new KotlinTarget("TYPEALIAS", 14, "typealias", false);
        KotlinTarget.TYPE_PROJECTION = new KotlinTarget("TYPE_PROJECTION", 15, "type projection", false);
        KotlinTarget.STAR_PROJECTION = new KotlinTarget("STAR_PROJECTION", 16, "star projection", false);
        KotlinTarget.PROPERTY_PARAMETER = new KotlinTarget("PROPERTY_PARAMETER", 17, "property constructor parameter", false);
        KotlinTarget.CLASS_ONLY = new KotlinTarget("CLASS_ONLY", 18, "class", false);
        KotlinTarget.OBJECT = new KotlinTarget("OBJECT", 19, "object", false);
        KotlinTarget.STANDALONE_OBJECT = new KotlinTarget("STANDALONE_OBJECT", 20, "standalone object", false);
        KotlinTarget.COMPANION_OBJECT = new KotlinTarget("COMPANION_OBJECT", 21, "companion object", false);
        KotlinTarget.INTERFACE = new KotlinTarget("INTERFACE", 22, "interface", false);
        KotlinTarget.ENUM_CLASS = new KotlinTarget("ENUM_CLASS", 23, "enum class", false);
        KotlinTarget.ENUM_ENTRY = new KotlinTarget("ENUM_ENTRY", 24, "enum entry", false);
        KotlinTarget.LOCAL_CLASS = new KotlinTarget("LOCAL_CLASS", 25, "local class", false);
        KotlinTarget.LOCAL_FUNCTION = new KotlinTarget("LOCAL_FUNCTION", 26, "local function", false);
        KotlinTarget.MEMBER_FUNCTION = new KotlinTarget("MEMBER_FUNCTION", 27, "member function", false);
        KotlinTarget.TOP_LEVEL_FUNCTION = new KotlinTarget("TOP_LEVEL_FUNCTION", 28, "top level function", false);
        KotlinTarget.MEMBER_PROPERTY = new KotlinTarget("MEMBER_PROPERTY", 29, "member property", false);
        KotlinTarget.MEMBER_PROPERTY_WITH_BACKING_FIELD = new KotlinTarget("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, "member property with backing field", false);
        KotlinTarget.MEMBER_PROPERTY_WITH_DELEGATE = new KotlinTarget("MEMBER_PROPERTY_WITH_DELEGATE", 0x1F, "member property with delegate", false);
        KotlinTarget.MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE = new KotlinTarget("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 0x20, "member property without backing field or delegate", false);
        KotlinTarget.TOP_LEVEL_PROPERTY = new KotlinTarget("TOP_LEVEL_PROPERTY", 33, "top level property", false);
        KotlinTarget.TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD = new KotlinTarget("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, "top level property with backing field", false);
        KotlinTarget.TOP_LEVEL_PROPERTY_WITH_DELEGATE = new KotlinTarget("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, "top level property with delegate", false);
        KotlinTarget.TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE = new KotlinTarget("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, "top level property without backing field or delegate", false);
        KotlinTarget.BACKING_FIELD = new KotlinTarget("BACKING_FIELD", 37, "backing field", false, 2, null);
        KotlinTarget.INITIALIZER = new KotlinTarget("INITIALIZER", 38, "initializer", false);
        KotlinTarget.DESTRUCTURING_DECLARATION = new KotlinTarget("DESTRUCTURING_DECLARATION", 39, "destructuring declaration", false);
        KotlinTarget.LAMBDA_EXPRESSION = new KotlinTarget("LAMBDA_EXPRESSION", 40, "lambda expression", false);
        KotlinTarget.ANONYMOUS_FUNCTION = new KotlinTarget("ANONYMOUS_FUNCTION", 41, "anonymous function", false);
        KotlinTarget.OBJECT_LITERAL = new KotlinTarget("OBJECT_LITERAL", 42, "object literal", false);
        KotlinTarget.$VALUES = new KotlinTarget[]{KotlinTarget.CLASS, KotlinTarget.ANNOTATION_CLASS, KotlinTarget.TYPE_PARAMETER, KotlinTarget.PROPERTY, KotlinTarget.FIELD, KotlinTarget.LOCAL_VARIABLE, KotlinTarget.VALUE_PARAMETER, KotlinTarget.CONSTRUCTOR, KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER, KotlinTarget.TYPE, KotlinTarget.EXPRESSION, KotlinTarget.FILE, KotlinTarget.TYPEALIAS, KotlinTarget.TYPE_PROJECTION, KotlinTarget.STAR_PROJECTION, KotlinTarget.PROPERTY_PARAMETER, KotlinTarget.CLASS_ONLY, KotlinTarget.OBJECT, KotlinTarget.STANDALONE_OBJECT, KotlinTarget.COMPANION_OBJECT, KotlinTarget.INTERFACE, KotlinTarget.ENUM_CLASS, KotlinTarget.ENUM_ENTRY, KotlinTarget.LOCAL_CLASS, KotlinTarget.LOCAL_FUNCTION, KotlinTarget.MEMBER_FUNCTION, KotlinTarget.TOP_LEVEL_FUNCTION, KotlinTarget.MEMBER_PROPERTY, KotlinTarget.MEMBER_PROPERTY_WITH_BACKING_FIELD, KotlinTarget.MEMBER_PROPERTY_WITH_DELEGATE, KotlinTarget.MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, KotlinTarget.TOP_LEVEL_PROPERTY, KotlinTarget.TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD, KotlinTarget.TOP_LEVEL_PROPERTY_WITH_DELEGATE, KotlinTarget.TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, KotlinTarget.BACKING_FIELD, KotlinTarget.INITIALIZER, KotlinTarget.DESTRUCTURING_DECLARATION, KotlinTarget.LAMBDA_EXPRESSION, KotlinTarget.ANONYMOUS_FUNCTION, KotlinTarget.OBJECT_LITERAL};
        KotlinTarget.Companion = new m(null);
        KotlinTarget.map = new HashMap();
        KotlinTarget[] arr_kotlinTarget = (KotlinTarget[])KotlinTarget.$VALUES.clone();
        for(int v1 = 0; v1 < arr_kotlinTarget.length; ++v1) {
            KotlinTarget kotlinTarget0 = arr_kotlinTarget[v1];
            KotlinTarget.map.put(kotlinTarget0.name(), kotlinTarget0);
        }
        KotlinTarget[] arr_kotlinTarget1 = (KotlinTarget[])KotlinTarget.$VALUES.clone();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_kotlinTarget1.length; ++v) {
            KotlinTarget kotlinTarget1 = arr_kotlinTarget1[v];
            if(kotlinTarget1.isDefault) {
                arrayList0.add(kotlinTarget1);
            }
        }
        if(arrayList0 instanceof Collection) {
            switch(arrayList0.size()) {
                case 0: {
                    set0 = EmptySet.INSTANCE;
                    break;
                }
                case 1: {
                    Set set1 = Collections.singleton((arrayList0 instanceof List ? arrayList0.get(0) : arrayList0.iterator().next()));
                    A.checkNotNullExpressionValue(set1, "singleton(...)");
                    set0 = set1;
                    break;
                }
                default: {
                    int v2 = arrayList0.size();
                    if(v2 >= 0) {
                        if(v2 < 3) {
                            ++v2;
                        }
                        else {
                            v2 = v2 >= 0x40000000 ? 0x7FFFFFFF : ((int)(((float)v2) / 0.75f + 1.0f));
                        }
                    }
                    set0 = (Set)s0.toCollection(arrayList0, new LinkedHashSet(v2));
                }
            }
            set2 = set0;
        }
        else {
            Collection collection0 = new LinkedHashSet();
            A.checkNotNullParameter(arrayList0, "<this>");
            A.checkNotNullParameter(collection0, "destination");
            for(Object object0: arrayList0) {
                collection0.add(object0);
            }
            set2 = T0.optimizeReadOnlySet(((Set)collection0));
        }
        KotlinTarget.DEFAULT_TARGET_SET = set2;
        Object[] arr_object = (KotlinTarget[])KotlinTarget.$VALUES.clone();
        A.checkNotNullParameter(arr_object, "<this>");
        switch(arr_object.length) {
            case 0: {
                set3 = T0.emptySet();
                break;
            }
            case 1: {
                set3 = S0.setOf(arr_object[0]);
                break;
            }
            default: {
                set3 = (Set)b0.toCollection(arr_object, new LinkedHashSet(F0.mapCapacity(arr_object.length)));
            }
        }
        KotlinTarget.ALL_TARGET_SET = set3;
        Object[] arr_object1 = {KotlinTarget.ANNOTATION_CLASS, KotlinTarget.CLASS};
        A.checkNotNullParameter(arr_object1, "<this>");
        List list0 = Arrays.asList(arr_object1);
        A.checkNotNullExpressionValue(list0, "asList(...)");
        KotlinTarget.ANNOTATION_CLASS_LIST = list0;
        Object[] arr_object2 = {KotlinTarget.LOCAL_CLASS, KotlinTarget.CLASS};
        A.checkNotNullParameter(arr_object2, "<this>");
        List list1 = Arrays.asList(arr_object2);
        A.checkNotNullExpressionValue(list1, "asList(...)");
        KotlinTarget.LOCAL_CLASS_LIST = list1;
        Object[] arr_object3 = {KotlinTarget.CLASS_ONLY, KotlinTarget.CLASS};
        A.checkNotNullParameter(arr_object3, "elements");
        KotlinTarget.CLASS_LIST = G.asList(arr_object3);
        Object[] arr_object4 = {KotlinTarget.COMPANION_OBJECT, KotlinTarget.OBJECT, KotlinTarget.CLASS};
        A.checkNotNullParameter(arr_object4, "elements");
        KotlinTarget.COMPANION_OBJECT_LIST = G.asList(arr_object4);
        Object[] arr_object5 = {KotlinTarget.STANDALONE_OBJECT, KotlinTarget.OBJECT, KotlinTarget.CLASS};
        A.checkNotNullParameter(arr_object5, "elements");
        KotlinTarget.OBJECT_LIST = G.asList(arr_object5);
        KotlinTarget.INTERFACE_LIST = h0.listOf(new KotlinTarget[]{KotlinTarget.INTERFACE, KotlinTarget.CLASS});
        KotlinTarget.ENUM_LIST = h0.listOf(new KotlinTarget[]{KotlinTarget.ENUM_CLASS, KotlinTarget.CLASS});
        KotlinTarget.ENUM_ENTRY_LIST = h0.listOf(new KotlinTarget[]{KotlinTarget.ENUM_ENTRY, KotlinTarget.PROPERTY, KotlinTarget.FIELD});
        KotlinTarget.PROPERTY_SETTER_LIST = f0.listOf(KotlinTarget.PROPERTY_SETTER);
        KotlinTarget.PROPERTY_GETTER_LIST = f0.listOf(KotlinTarget.PROPERTY_GETTER);
        KotlinTarget.FUNCTION_LIST = f0.listOf(KotlinTarget.FUNCTION);
        KotlinTarget.FILE_LIST = f0.listOf(KotlinTarget.FILE);
        KotlinTarget.USE_SITE_MAPPING = G0.mapOf(new Pair[]{t.to(AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER, KotlinTarget.VALUE_PARAMETER), t.to(AnnotationUseSiteTarget.FIELD, KotlinTarget.FIELD), t.to(AnnotationUseSiteTarget.PROPERTY, KotlinTarget.PROPERTY), t.to(AnnotationUseSiteTarget.FILE, KotlinTarget.FILE), t.to(AnnotationUseSiteTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_GETTER), t.to(AnnotationUseSiteTarget.PROPERTY_SETTER, KotlinTarget.PROPERTY_SETTER), t.to(AnnotationUseSiteTarget.RECEIVER, KotlinTarget.VALUE_PARAMETER), t.to(AnnotationUseSiteTarget.SETTER_PARAMETER, KotlinTarget.VALUE_PARAMETER), t.to(AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD, KotlinTarget.FIELD)});
    }

    private KotlinTarget(String s, int v, String s1, boolean z) {
        super(s, v);
        this.description = s1;
        this.isDefault = z;
    }

    public KotlinTarget(String s, int v, String s1, boolean z, int v1, s s2) {
        if((v1 & 2) != 0) {
            z = true;
        }
        this(s, v, s1, z);
    }

    public static KotlinTarget valueOf(String s) {
        return (KotlinTarget)Enum.valueOf(KotlinTarget.class, s);
    }

    public static KotlinTarget[] values() [...] // Inlined contents
}

