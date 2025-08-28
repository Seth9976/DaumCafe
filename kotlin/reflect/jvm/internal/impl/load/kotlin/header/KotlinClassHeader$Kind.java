package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import j8.a;
import java.util.LinkedHashMap;
import java.util.Map;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KotlinClassHeader.Kind extends Enum {
    private static final KotlinClassHeader.Kind[] $VALUES;
    public static final enum KotlinClassHeader.Kind CLASS;
    public static final a Companion;
    public static final enum KotlinClassHeader.Kind FILE_FACADE;
    public static final enum KotlinClassHeader.Kind MULTIFILE_CLASS;
    public static final enum KotlinClassHeader.Kind MULTIFILE_CLASS_PART;
    public static final enum KotlinClassHeader.Kind SYNTHETIC_CLASS;
    public static final enum KotlinClassHeader.Kind UNKNOWN;
    private static final Map entryById;
    private final int id;

    private static final KotlinClassHeader.Kind[] $values() [...] // Inlined contents

    static {
        KotlinClassHeader.Kind.UNKNOWN = new KotlinClassHeader.Kind("UNKNOWN", 0, 0);
        KotlinClassHeader.Kind.CLASS = new KotlinClassHeader.Kind("CLASS", 1, 1);
        KotlinClassHeader.Kind.FILE_FACADE = new KotlinClassHeader.Kind("FILE_FACADE", 2, 2);
        KotlinClassHeader.Kind.SYNTHETIC_CLASS = new KotlinClassHeader.Kind("SYNTHETIC_CLASS", 3, 3);
        KotlinClassHeader.Kind.MULTIFILE_CLASS = new KotlinClassHeader.Kind("MULTIFILE_CLASS", 4, 4);
        KotlinClassHeader.Kind.MULTIFILE_CLASS_PART = new KotlinClassHeader.Kind("MULTIFILE_CLASS_PART", 5, 5);
        KotlinClassHeader.Kind.$VALUES = new KotlinClassHeader.Kind[]{KotlinClassHeader.Kind.UNKNOWN, KotlinClassHeader.Kind.CLASS, KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.SYNTHETIC_CLASS, KotlinClassHeader.Kind.MULTIFILE_CLASS, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART};
        KotlinClassHeader.Kind.Companion = new a(null);
        KotlinClassHeader.Kind[] arr_kotlinClassHeader$Kind = (KotlinClassHeader.Kind[])KotlinClassHeader.Kind.$VALUES.clone();
        int v1 = arr_kotlinClassHeader$Kind.length;
        if(v1 >= 0) {
            if(v1 < 3) {
                ++v1;
            }
            else if(v1 < 0x40000000) {
                v1 = (int)(((float)v1) / 0.75f + 1.0f);
            }
            else {
                v1 = 0x7FFFFFFF;
            }
        }
        int v2 = v1;
        if(v2 < 16) {
            v2 = 16;
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(v2);
        for(int v = 0; v < arr_kotlinClassHeader$Kind.length; ++v) {
            KotlinClassHeader.Kind kotlinClassHeader$Kind0 = arr_kotlinClassHeader$Kind[v];
            linkedHashMap0.put(kotlinClassHeader$Kind0.id, kotlinClassHeader$Kind0);
        }
        KotlinClassHeader.Kind.entryById = linkedHashMap0;
    }

    private KotlinClassHeader.Kind(String s, int v, int v1) {
        super(s, v);
        this.id = v1;
    }

    public static final Map access$getEntryById$cp() {
        return KotlinClassHeader.Kind.entryById;
    }

    public static final KotlinClassHeader.Kind getById(int v) {
        return KotlinClassHeader.Kind.Companion.getById(v);
    }

    public static KotlinClassHeader.Kind valueOf(String s) {
        return (KotlinClassHeader.Kind)Enum.valueOf(KotlinClassHeader.Kind.class, s);
    }

    public static KotlinClassHeader.Kind[] values() [...] // Inlined contents
}

