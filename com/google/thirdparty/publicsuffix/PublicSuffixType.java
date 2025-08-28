package com.google.thirdparty.publicsuffix;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PublicSuffixType extends Enum {
    private static final PublicSuffixType[] $VALUES;
    public static final enum PublicSuffixType PRIVATE;
    public static final enum PublicSuffixType REGISTRY;
    private final char innerNodeCode;
    private final char leafNodeCode;

    private static PublicSuffixType[] $values() [...] // Inlined contents

    static {
        PublicSuffixType.PRIVATE = new PublicSuffixType("PRIVATE", 0, ':', ',');
        PublicSuffixType.REGISTRY = new PublicSuffixType("REGISTRY", 1, '!', '?');
        PublicSuffixType.$VALUES = new PublicSuffixType[]{PublicSuffixType.PRIVATE, PublicSuffixType.REGISTRY};
    }

    private PublicSuffixType(String s, int v, char c, char c1) {
        super(s, v);
        this.innerNodeCode = c;
        this.leafNodeCode = c1;
    }

    public static PublicSuffixType fromCode(char c) {
        PublicSuffixType[] arr_publicSuffixType = PublicSuffixType.values();
        int v = 0;
        while(v < arr_publicSuffixType.length) {
            PublicSuffixType publicSuffixType0 = arr_publicSuffixType[v];
            if(publicSuffixType0.getInnerNodeCode() != c && publicSuffixType0.getLeafNodeCode() != c) {
                ++v;
                continue;
            }
            return publicSuffixType0;
        }
        throw new IllegalArgumentException("No enum corresponding to given code: " + c);
    }

    public char getInnerNodeCode() {
        return this.innerNodeCode;
    }

    public char getLeafNodeCode() {
        return this.leafNodeCode;
    }

    public static PublicSuffixType valueOf(String s) {
        return (PublicSuffixType)Enum.valueOf(PublicSuffixType.class, s);
    }

    public static PublicSuffixType[] values() {
        return (PublicSuffixType[])PublicSuffixType.$VALUES.clone();
    }
}

