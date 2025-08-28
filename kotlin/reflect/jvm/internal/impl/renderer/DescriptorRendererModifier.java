package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.F0;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorRendererModifier extends Enum {
    private static final DescriptorRendererModifier[] $VALUES;
    public static final enum DescriptorRendererModifier ACTUAL;
    public static final Set ALL;
    public static final Set ALL_EXCEPT_ANNOTATIONS;
    public static final enum DescriptorRendererModifier ANNOTATIONS;
    public static final enum DescriptorRendererModifier CONST;
    public static final m Companion;
    public static final enum DescriptorRendererModifier DATA;
    public static final enum DescriptorRendererModifier EXPECT;
    public static final enum DescriptorRendererModifier FUN;
    public static final enum DescriptorRendererModifier INLINE;
    public static final enum DescriptorRendererModifier INNER;
    public static final enum DescriptorRendererModifier LATEINIT;
    public static final enum DescriptorRendererModifier MEMBER_KIND;
    public static final enum DescriptorRendererModifier MODALITY;
    public static final enum DescriptorRendererModifier OVERRIDE;
    public static final enum DescriptorRendererModifier VALUE;
    public static final enum DescriptorRendererModifier VISIBILITY;
    private final boolean includeByDefault;

    private static final DescriptorRendererModifier[] $values() [...] // Inlined contents

    static {
        Set set3;
        Set set2;
        Set set0;
        DescriptorRendererModifier.VISIBILITY = new DescriptorRendererModifier("VISIBILITY", 0, true);
        DescriptorRendererModifier.MODALITY = new DescriptorRendererModifier("MODALITY", 1, true);
        DescriptorRendererModifier.OVERRIDE = new DescriptorRendererModifier("OVERRIDE", 2, true);
        DescriptorRendererModifier.ANNOTATIONS = new DescriptorRendererModifier("ANNOTATIONS", 3, false);
        DescriptorRendererModifier.INNER = new DescriptorRendererModifier("INNER", 4, true);
        DescriptorRendererModifier.MEMBER_KIND = new DescriptorRendererModifier("MEMBER_KIND", 5, true);
        DescriptorRendererModifier.DATA = new DescriptorRendererModifier("DATA", 6, true);
        DescriptorRendererModifier.INLINE = new DescriptorRendererModifier("INLINE", 7, true);
        DescriptorRendererModifier.EXPECT = new DescriptorRendererModifier("EXPECT", 8, true);
        DescriptorRendererModifier.ACTUAL = new DescriptorRendererModifier("ACTUAL", 9, true);
        DescriptorRendererModifier.CONST = new DescriptorRendererModifier("CONST", 10, true);
        DescriptorRendererModifier.LATEINIT = new DescriptorRendererModifier("LATEINIT", 11, true);
        DescriptorRendererModifier.FUN = new DescriptorRendererModifier("FUN", 12, true);
        DescriptorRendererModifier.VALUE = new DescriptorRendererModifier("VALUE", 13, true);
        DescriptorRendererModifier.$VALUES = new DescriptorRendererModifier[]{DescriptorRendererModifier.VISIBILITY, DescriptorRendererModifier.MODALITY, DescriptorRendererModifier.OVERRIDE, DescriptorRendererModifier.ANNOTATIONS, DescriptorRendererModifier.INNER, DescriptorRendererModifier.MEMBER_KIND, DescriptorRendererModifier.DATA, DescriptorRendererModifier.INLINE, DescriptorRendererModifier.EXPECT, DescriptorRendererModifier.ACTUAL, DescriptorRendererModifier.CONST, DescriptorRendererModifier.LATEINIT, DescriptorRendererModifier.FUN, DescriptorRendererModifier.VALUE};
        DescriptorRendererModifier.Companion = new m(null);
        DescriptorRendererModifier[] arr_descriptorRendererModifier = (DescriptorRendererModifier[])DescriptorRendererModifier.$VALUES.clone();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_descriptorRendererModifier.length; ++v) {
            DescriptorRendererModifier descriptorRendererModifier0 = arr_descriptorRendererModifier[v];
            if(descriptorRendererModifier0.includeByDefault) {
                arrayList0.add(descriptorRendererModifier0);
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
                    int v1 = arrayList0.size();
                    if(v1 >= 0) {
                        if(v1 < 3) {
                            ++v1;
                        }
                        else {
                            v1 = v1 >= 0x40000000 ? 0x7FFFFFFF : ((int)(((float)v1) / 0.75f + 1.0f));
                        }
                    }
                    set0 = (Set)s0.toCollection(arrayList0, new LinkedHashSet(v1));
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
        DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS = set2;
        Object[] arr_object = (DescriptorRendererModifier[])DescriptorRendererModifier.$VALUES.clone();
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
        DescriptorRendererModifier.ALL = set3;
    }

    private DescriptorRendererModifier(String s, int v, boolean z) {
        super(s, v);
        this.includeByDefault = z;
    }

    public static DescriptorRendererModifier valueOf(String s) {
        return (DescriptorRendererModifier)Enum.valueOf(DescriptorRendererModifier.class, s);
    }

    public static DescriptorRendererModifier[] values() [...] // Inlined contents
}

