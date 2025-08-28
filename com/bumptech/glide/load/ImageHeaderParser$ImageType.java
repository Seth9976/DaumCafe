package com.bumptech.glide.load;

import D2.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ImageHeaderParser.ImageType extends Enum {
    private static final ImageHeaderParser.ImageType[] $VALUES;
    public static final enum ImageHeaderParser.ImageType ANIMATED_AVIF;
    public static final enum ImageHeaderParser.ImageType ANIMATED_WEBP;
    public static final enum ImageHeaderParser.ImageType AVIF;
    public static final enum ImageHeaderParser.ImageType GIF;
    public static final enum ImageHeaderParser.ImageType JPEG;
    public static final enum ImageHeaderParser.ImageType PNG;
    public static final enum ImageHeaderParser.ImageType PNG_A;
    public static final enum ImageHeaderParser.ImageType RAW;
    public static final enum ImageHeaderParser.ImageType UNKNOWN;
    public static final enum ImageHeaderParser.ImageType WEBP;
    public static final enum ImageHeaderParser.ImageType WEBP_A;
    private final boolean hasAlpha;

    static {
        ImageHeaderParser.ImageType.GIF = new ImageHeaderParser.ImageType("GIF", 0, true);
        ImageHeaderParser.ImageType.JPEG = new ImageHeaderParser.ImageType("JPEG", 1, false);
        ImageHeaderParser.ImageType.RAW = new ImageHeaderParser.ImageType("RAW", 2, false);
        ImageHeaderParser.ImageType.PNG_A = new ImageHeaderParser.ImageType("PNG_A", 3, true);
        ImageHeaderParser.ImageType.PNG = new ImageHeaderParser.ImageType("PNG", 4, false);
        ImageHeaderParser.ImageType.WEBP_A = new ImageHeaderParser.ImageType("WEBP_A", 5, true);
        ImageHeaderParser.ImageType.WEBP = new ImageHeaderParser.ImageType("WEBP", 6, false);
        ImageHeaderParser.ImageType.ANIMATED_WEBP = new ImageHeaderParser.ImageType("ANIMATED_WEBP", 7, true);
        ImageHeaderParser.ImageType.AVIF = new ImageHeaderParser.ImageType("AVIF", 8, true);
        ImageHeaderParser.ImageType.ANIMATED_AVIF = new ImageHeaderParser.ImageType("ANIMATED_AVIF", 9, true);
        ImageHeaderParser.ImageType.UNKNOWN = new ImageHeaderParser.ImageType("UNKNOWN", 10, false);
        ImageHeaderParser.ImageType.$VALUES = new ImageHeaderParser.ImageType[]{ImageHeaderParser.ImageType.GIF, ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.RAW, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG, ImageHeaderParser.ImageType.WEBP_A, ImageHeaderParser.ImageType.WEBP, ImageHeaderParser.ImageType.ANIMATED_WEBP, ImageHeaderParser.ImageType.AVIF, ImageHeaderParser.ImageType.ANIMATED_AVIF, ImageHeaderParser.ImageType.UNKNOWN};
    }

    private ImageHeaderParser.ImageType(String s, int v, boolean z) {
        super(s, v);
        this.hasAlpha = z;
    }

    public boolean hasAlpha() {
        return this.hasAlpha;
    }

    public boolean isWebp() {
        switch(b.a[this.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public static ImageHeaderParser.ImageType valueOf(String s) {
        return (ImageHeaderParser.ImageType)Enum.valueOf(ImageHeaderParser.ImageType.class, s);
    }

    public static ImageHeaderParser.ImageType[] values() {
        return (ImageHeaderParser.ImageType[])ImageHeaderParser.ImageType.$VALUES.clone();
    }
}

