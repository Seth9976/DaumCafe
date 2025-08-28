package net.daum.android.cafe.external.retrofit.converter.serialization;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001A\u00020\u0004H\u0016R\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/external/retrofit/converter/serialization/UnknownSearchTypeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "typeName", "", "<init>", "(Ljava/lang/String;)V", "getTypeName", "()Ljava/lang/String;", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UnknownSearchTypeException extends Exception {
    public static final int $stable = 8;
    private final String typeName;

    public UnknownSearchTypeException(String s) {
        this.typeName = s;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    @Override
    public String toString() {
        return "UnknownSearchTypeException(typeName=" + this.typeName + ")";
    }
}

