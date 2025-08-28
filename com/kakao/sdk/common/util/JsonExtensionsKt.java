package com.kakao.sdk.common.util;

import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.k;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0015\u0010\u0002\u001A\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001A\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001A\u0015\u0010\b\u001A\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001A\u0015\u0010\u000B\u001A\u0004\u0018\u00010\n*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000B\u0010\f\u001A\u0015\u0010\u000E\u001A\u0004\u0018\u00010\r*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000E\u0010\u000F\u001A\u0015\u0010\u0011\u001A\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/google/gson/i;", "", "asStringOrNull", "(Lcom/google/gson/i;)Ljava/lang/String;", "", "asIntOrNull", "(Lcom/google/gson/i;)Ljava/lang/Integer;", "", "asLongOrNull", "(Lcom/google/gson/i;)Ljava/lang/Long;", "", "asBooleanOrNull", "(Lcom/google/gson/i;)Ljava/lang/Boolean;", "Lcom/google/gson/f;", "asJsonArrayOrNull", "(Lcom/google/gson/i;)Lcom/google/gson/f;", "Lcom/google/gson/k;", "asJsonObjectOrNull", "(Lcom/google/gson/i;)Lcom/google/gson/k;", "common_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class JsonExtensionsKt {
    public static final Boolean asBooleanOrNull(i i0) {
        return i0 == null || i0.isJsonNull() ? null : Boolean.valueOf(i0.getAsBoolean());
    }

    public static final Integer asIntOrNull(i i0) {
        return i0 == null || i0.isJsonNull() ? null : i0.getAsInt();
    }

    public static final f asJsonArrayOrNull(i i0) {
        return i0 == null || i0.isJsonNull() ? null : i0.getAsJsonArray();
    }

    public static final k asJsonObjectOrNull(i i0) {
        return i0 == null || i0.isJsonNull() ? null : i0.getAsJsonObject();
    }

    public static final Long asLongOrNull(i i0) {
        return i0 == null || i0.isJsonNull() ? null : i0.getAsLong();
    }

    public static final String asStringOrNull(i i0) {
        return i0 == null || i0.isJsonNull() ? null : i0.getAsString();
    }
}

