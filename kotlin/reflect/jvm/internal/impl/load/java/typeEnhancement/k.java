package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;

public abstract class k {
    public static final h a;
    public static final h b;
    public static final h c;
    public static final Map d;

    static {
        k.a = new h(NullabilityQualifier.NULLABLE, null, false, false, 8, null);
        k.b = new h(NullabilityQualifier.NOT_NULL, null, false, false, 8, null);
        k.c = new h(NullabilityQualifier.NOT_NULL, null, true, false, 8, null);
        String s = SignatureBuildingComponents.INSTANCE.javaLang("Object");
        String s1 = SignatureBuildingComponents.INSTANCE.javaFunction("Predicate");
        String s2 = SignatureBuildingComponents.INSTANCE.javaFunction("Function");
        String s3 = SignatureBuildingComponents.INSTANCE.javaFunction("Consumer");
        String s4 = SignatureBuildingComponents.INSTANCE.javaFunction("BiFunction");
        String s5 = SignatureBuildingComponents.INSTANCE.javaFunction("BiConsumer");
        String s6 = SignatureBuildingComponents.INSTANCE.javaFunction("UnaryOperator");
        String s7 = SignatureBuildingComponents.INSTANCE.javaUtil("stream/Stream");
        String s8 = SignatureBuildingComponents.INSTANCE.javaUtil("Optional");
        o o0 = new o();
        new n(o0, SignatureBuildingComponents.INSTANCE.javaUtil("Iterator")).function("forEachRemaining", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.1.1(s3));
        new n(o0, SignatureBuildingComponents.INSTANCE.javaLang("Iterable")).function("spliterator", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.2.1(SignatureBuildingComponents.INSTANCE));
        n n0 = new n(o0, SignatureBuildingComponents.INSTANCE.javaUtil("Collection"));
        n0.function("removeIf", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.3.1(s1));
        n0.function("stream", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.3.2(s7));
        n0.function("parallelStream", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.3.3(s7));
        new n(o0, SignatureBuildingComponents.INSTANCE.javaUtil("List")).function("replaceAll", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.4.1(s6));
        n n1 = new n(o0, SignatureBuildingComponents.INSTANCE.javaUtil("Map"));
        n1.function("forEach", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.1(s5));
        n1.function("putIfAbsent", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.2(s));
        n1.function("replace", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.3(s));
        n1.function("replace", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.4(s));
        n1.function("replaceAll", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.5(s4));
        n1.function("compute", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.6(s, s4));
        n1.function("computeIfAbsent", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.7(s, s2));
        n1.function("computeIfPresent", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.8(s, s4));
        n1.function("merge", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.5.9(s, s4));
        n n2 = new n(o0, s8);
        n2.function("empty", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.1(s8));
        n2.function("of", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.2(s, s8));
        n2.function("ofNullable", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.3(s, s8));
        n2.function("get", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.4(s));
        n2.function("ifPresent", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.5(s3));
        new n(o0, SignatureBuildingComponents.INSTANCE.javaLang("ref/Reference")).function("get", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.7.1(s));
        new n(o0, s1).function("test", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.8.1(s));
        new n(o0, SignatureBuildingComponents.INSTANCE.javaFunction("BiPredicate")).function("test", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.9.1(s));
        new n(o0, s3).function("accept", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.10.1(s));
        new n(o0, s5).function("accept", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.11.1(s));
        new n(o0, s2).function("apply", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.12.1(s));
        new n(o0, s4).function("apply", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.13.1(s));
        new n(o0, SignatureBuildingComponents.INSTANCE.javaFunction("Supplier")).function("get", new PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.14.1(s));
        k.d = o0.build();
    }

    public static final h access$getNOT_NULLABLE$p() {
        return k.c;
    }

    public static final h access$getNOT_PLATFORM$p() {
        return k.b;
    }

    public static final h access$getNULLABLE$p() {
        return k.a;
    }

    public static final Map getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
        return k.d;
    }
}

