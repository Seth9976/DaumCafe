package com.kakao.tv.player.network.exception;

import com.kakao.tv.common.model.KatzError;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0010\u001A\u00020\u000BH\u0016R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0016\u0010\n\u001A\u0004\u0018\u00010\u000B8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/player/network/exception/KatzException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", "", "data", "Lcom/kakao/tv/common/model/KatzError;", "(ILcom/kakao/tv/common/model/KatzError;)V", "getData", "()Lcom/kakao/tv/common/model/KatzError;", "message", "", "getMessage", "()Ljava/lang/String;", "getStatusCode", "()I", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KatzException extends Exception {
    private final KatzError data;
    private final int statusCode;

    public KatzException(int v, KatzError katzError0) {
        A.checkNotNullParameter(katzError0, "data");
        this.statusCode = v;
        this.data = katzError0;
    }

    public final KatzError getData() {
        return this.data;
    }

    @Override
    public String getMessage() {
        return this.data.getMessage();
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override
    public String toString() {
        return "KlimtException(status=" + this.statusCode + ", " + this.data + ')';
    }
}

