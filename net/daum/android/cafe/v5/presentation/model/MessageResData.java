package net.daum.android.cafe.v5.presentation.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\u0012\u0010\u0004\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\"\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\n\u0010\u000B¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/MessageResData;", "", "messageId", "", "params", "", "<init>", "(I[Ljava/lang/Object;)V", "getMessageId", "()I", "getParams", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MessageResData {
    public static final int $stable = 8;
    private final int messageId;
    private final Object[] params;

    public MessageResData(int v, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "params");
        super();
        this.messageId = v;
        this.params = Arrays.copyOf(arr_object, arr_object.length);
    }

    public final int getMessageId() {
        return this.messageId;
    }

    public final Object[] getParams() {
        return this.params;
    }
}

