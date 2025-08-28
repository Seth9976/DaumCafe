package com.kakao.kandinsky.signature.database;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\'¢\u0006\u0004\b\u0004\u0010\u0005J\u001B\u0010\u0007\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0006H\'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\u0003H\'¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\t\u001A\u00020\u0003H\u0017¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\rH\'¢\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\u0011H\'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/signature/database/SignatureDao;", "", "", "Lcom/kakao/kandinsky/signature/database/SignatureEntity;", "getAll", "()Ljava/util/List;", "Lkotlinx/coroutines/flow/h;", "getAllFlow", "()Lkotlinx/coroutines/flow/h;", "signature", "", "insert", "(Lcom/kakao/kandinsky/signature/database/SignatureEntity;)J", "", "insertOrUpdate", "(Lcom/kakao/kandinsky/signature/database/SignatureEntity;)I", "id", "Lkotlin/L;", "delete", "(I)V", "deleteOldData", "()V", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface SignatureDao {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static int insertOrUpdate(SignatureDao signatureDao0, SignatureEntity signatureEntity0) {
            A.checkNotNullParameter(signatureEntity0, "signature");
            long v = signatureDao0.getAll().contains(signatureEntity0) ? signatureDao0.insert(signatureEntity0) : signatureDao0.insert(SignatureEntity.copy$default(signatureEntity0, 0, null, 0L, null, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0, 0.0f, 0, 0.0f, null, null, false, false, false, 0, null, false, 0x7FFFFE, null));
            signatureDao0.deleteOldData();
            return (int)v;
        }
    }

    void delete(int arg1);

    void deleteOldData();

    List getAll();

    h getAllFlow();

    long insert(SignatureEntity arg1);

    int insertOrUpdate(SignatureEntity arg1);
}

