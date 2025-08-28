package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.Edition extends Enum implements c1 {
    private static final DescriptorProtos.Edition[] $VALUES = null;
    public static final enum DescriptorProtos.Edition EDITION_1_TEST_ONLY = null;
    public static final int EDITION_1_TEST_ONLY_VALUE = 1;
    public static final enum DescriptorProtos.Edition EDITION_2023 = null;
    public static final int EDITION_2023_VALUE = 1000;
    public static final enum DescriptorProtos.Edition EDITION_2024 = null;
    public static final int EDITION_2024_VALUE = 1001;
    public static final enum DescriptorProtos.Edition EDITION_2_TEST_ONLY = null;
    public static final int EDITION_2_TEST_ONLY_VALUE = 2;
    public static final enum DescriptorProtos.Edition EDITION_99997_TEST_ONLY = null;
    public static final int EDITION_99997_TEST_ONLY_VALUE = 99997;
    public static final enum DescriptorProtos.Edition EDITION_99998_TEST_ONLY = null;
    public static final int EDITION_99998_TEST_ONLY_VALUE = 99998;
    public static final enum DescriptorProtos.Edition EDITION_99999_TEST_ONLY = null;
    public static final int EDITION_99999_TEST_ONLY_VALUE = 0x1869F;
    public static final enum DescriptorProtos.Edition EDITION_LEGACY = null;
    public static final int EDITION_LEGACY_VALUE = 900;
    public static final enum DescriptorProtos.Edition EDITION_MAX = null;
    public static final int EDITION_MAX_VALUE = 0x7FFFFFFF;
    public static final enum DescriptorProtos.Edition EDITION_PROTO2 = null;
    public static final int EDITION_PROTO2_VALUE = 998;
    public static final enum DescriptorProtos.Edition EDITION_PROTO3 = null;
    public static final int EDITION_PROTO3_VALUE = 999;
    public static final enum DescriptorProtos.Edition EDITION_UNKNOWN;
    public static final int EDITION_UNKNOWN_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.Edition.EDITION_UNKNOWN = new DescriptorProtos.Edition("EDITION_UNKNOWN", 0, 0);
        DescriptorProtos.Edition.EDITION_LEGACY = new DescriptorProtos.Edition("EDITION_LEGACY", 1, 900);
        DescriptorProtos.Edition.EDITION_PROTO2 = new DescriptorProtos.Edition("EDITION_PROTO2", 2, 998);
        DescriptorProtos.Edition.EDITION_PROTO3 = new DescriptorProtos.Edition("EDITION_PROTO3", 3, 999);
        DescriptorProtos.Edition.EDITION_2023 = new DescriptorProtos.Edition("EDITION_2023", 4, 1000);
        DescriptorProtos.Edition.EDITION_2024 = new DescriptorProtos.Edition("EDITION_2024", 5, 1001);
        DescriptorProtos.Edition.EDITION_1_TEST_ONLY = new DescriptorProtos.Edition("EDITION_1_TEST_ONLY", 6, 1);
        DescriptorProtos.Edition.EDITION_2_TEST_ONLY = new DescriptorProtos.Edition("EDITION_2_TEST_ONLY", 7, 2);
        DescriptorProtos.Edition.EDITION_99997_TEST_ONLY = new DescriptorProtos.Edition("EDITION_99997_TEST_ONLY", 8, 99997);
        DescriptorProtos.Edition.EDITION_99998_TEST_ONLY = new DescriptorProtos.Edition("EDITION_99998_TEST_ONLY", 9, 99998);
        DescriptorProtos.Edition.EDITION_99999_TEST_ONLY = new DescriptorProtos.Edition("EDITION_99999_TEST_ONLY", 10, 0x1869F);
        DescriptorProtos.Edition.EDITION_MAX = new DescriptorProtos.Edition("EDITION_MAX", 11, 0x7FFFFFFF);
        DescriptorProtos.Edition.$VALUES = new DescriptorProtos.Edition[]{DescriptorProtos.Edition.EDITION_UNKNOWN, DescriptorProtos.Edition.EDITION_LEGACY, DescriptorProtos.Edition.EDITION_PROTO2, DescriptorProtos.Edition.EDITION_PROTO3, DescriptorProtos.Edition.EDITION_2023, DescriptorProtos.Edition.EDITION_2024, DescriptorProtos.Edition.EDITION_1_TEST_ONLY, DescriptorProtos.Edition.EDITION_2_TEST_ONLY, DescriptorProtos.Edition.EDITION_99997_TEST_ONLY, DescriptorProtos.Edition.EDITION_99998_TEST_ONLY, DescriptorProtos.Edition.EDITION_99999_TEST_ONLY, DescriptorProtos.Edition.EDITION_MAX};
        DescriptorProtos.Edition.internalValueMap = new M();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.Edition(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.Edition forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.Edition.EDITION_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.Edition.EDITION_1_TEST_ONLY;
            }
            case 2: {
                return DescriptorProtos.Edition.EDITION_2_TEST_ONLY;
            }
            case 900: {
                return DescriptorProtos.Edition.EDITION_LEGACY;
            }
            case 998: {
                return DescriptorProtos.Edition.EDITION_PROTO2;
            }
            case 999: {
                return DescriptorProtos.Edition.EDITION_PROTO3;
            }
            case 1000: {
                return DescriptorProtos.Edition.EDITION_2023;
            }
            case 1001: {
                return DescriptorProtos.Edition.EDITION_2024;
            }
            case 99997: {
                return DescriptorProtos.Edition.EDITION_99997_TEST_ONLY;
            }
            case 99998: {
                return DescriptorProtos.Edition.EDITION_99998_TEST_ONLY;
            }
            case 0x1869F: {
                return DescriptorProtos.Edition.EDITION_99999_TEST_ONLY;
            }
            case 0x7FFFFFFF: {
                return DescriptorProtos.Edition.EDITION_MAX;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return DescriptorProtos.Edition.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return N.a;
    }

    @Deprecated
    public static DescriptorProtos.Edition valueOf(int v) {
        return DescriptorProtos.Edition.forNumber(v);
    }

    public static DescriptorProtos.Edition valueOf(String s) {
        return (DescriptorProtos.Edition)Enum.valueOf(DescriptorProtos.Edition.class, s);
    }

    public static DescriptorProtos.Edition[] values() {
        return (DescriptorProtos.Edition[])DescriptorProtos.Edition.$VALUES.clone();
    }
}

