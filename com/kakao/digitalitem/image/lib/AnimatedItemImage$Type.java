package com.kakao.digitalitem.image.lib;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AnimatedItemImage.Type extends Enum {
    private static final AnimatedItemImage.Type[] $VALUES;
    public static final enum AnimatedItemImage.Type GIF;
    public static final enum AnimatedItemImage.Type NONE;
    public static final enum AnimatedItemImage.Type WEBP;
    private final String type;

    private static AnimatedItemImage.Type[] $values() [...] // Inlined contents

    static {
        AnimatedItemImage.Type.NONE = new AnimatedItemImage.Type("NONE", 0, "");
        AnimatedItemImage.Type.GIF = new AnimatedItemImage.Type("GIF", 1, "gif");
        AnimatedItemImage.Type.WEBP = new AnimatedItemImage.Type("WEBP", 2, "webp");
        AnimatedItemImage.Type.$VALUES = new AnimatedItemImage.Type[]{AnimatedItemImage.Type.NONE, AnimatedItemImage.Type.GIF, AnimatedItemImage.Type.WEBP};
    }

    private AnimatedItemImage.Type(String s, int v, String s1) {
        super(s, v);
        this.type = s1;
    }

    public String getType() {
        return this.type;
    }

    public static AnimatedItemImage.Type toType(String s) {
        AnimatedItemImage.Type animatedItemImage$Type0 = AnimatedItemImage.Type.GIF;
        if(animatedItemImage$Type0.getType().equals(s)) {
            return animatedItemImage$Type0;
        }
        return AnimatedItemImage.Type.WEBP.getType().equals(s) ? AnimatedItemImage.Type.WEBP : AnimatedItemImage.Type.NONE;
    }

    public static AnimatedItemImage.Type valueOf(String s) {
        return (AnimatedItemImage.Type)Enum.valueOf(AnimatedItemImage.Type.class, s);
    }

    public static AnimatedItemImage.Type[] values() {
        return (AnimatedItemImage.Type[])AnimatedItemImage.Type.$VALUES.clone();
    }
}

