package me.saket.telephoto.subsamplingimage.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001A\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"me/saket/telephoto/subsamplingimage/internal/ExifMetadata$ImageOrientation", "", "Lme/saket/telephoto/subsamplingimage/internal/ExifMetadata$ImageOrientation;", "", "degrees", "<init>", "(Ljava/lang/String;II)V", "I", "getDegrees", "()I", "None", "Orientation90", "Orientation180", "Orientation270", "sub-sampling-image_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ExifMetadata.ImageOrientation extends Enum {
    private static final a $ENTRIES;
    private static final ExifMetadata.ImageOrientation[] $VALUES;
    public static final enum ExifMetadata.ImageOrientation None;
    public static final enum ExifMetadata.ImageOrientation Orientation180;
    public static final enum ExifMetadata.ImageOrientation Orientation270;
    public static final enum ExifMetadata.ImageOrientation Orientation90;
    private final int degrees;

    private static final ExifMetadata.ImageOrientation[] $values() [...] // Inlined contents

    static {
        ExifMetadata.ImageOrientation.None = new ExifMetadata.ImageOrientation("None", 0, 0);
        ExifMetadata.ImageOrientation.Orientation90 = new ExifMetadata.ImageOrientation("Orientation90", 1, 90);
        ExifMetadata.ImageOrientation.Orientation180 = new ExifMetadata.ImageOrientation("Orientation180", 2, 180);
        ExifMetadata.ImageOrientation.Orientation270 = new ExifMetadata.ImageOrientation("Orientation270", 3, 270);
        ExifMetadata.ImageOrientation[] arr_exifMetadata$ImageOrientation = {ExifMetadata.ImageOrientation.None, ExifMetadata.ImageOrientation.Orientation90, ExifMetadata.ImageOrientation.Orientation180, ExifMetadata.ImageOrientation.Orientation270};
        ExifMetadata.ImageOrientation.$VALUES = arr_exifMetadata$ImageOrientation;
        A.checkNotNullParameter(arr_exifMetadata$ImageOrientation, "entries");
        ExifMetadata.ImageOrientation.$ENTRIES = new EnumEntriesList(arr_exifMetadata$ImageOrientation);
    }

    private ExifMetadata.ImageOrientation(String s, int v, int v1) {
        super(s, v);
        this.degrees = v1;
    }

    public final int getDegrees() {
        return this.degrees;
    }

    public static a getEntries() {
        return ExifMetadata.ImageOrientation.$ENTRIES;
    }

    public static ExifMetadata.ImageOrientation valueOf(String s) {
        return (ExifMetadata.ImageOrientation)Enum.valueOf(ExifMetadata.ImageOrientation.class, s);
    }

    public static ExifMetadata.ImageOrientation[] values() {
        return (ExifMetadata.ImageOrientation[])ExifMetadata.ImageOrientation.$VALUES.clone();
    }
}

