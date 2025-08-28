package net.daum.android.cafe.model.block;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/model/block/AddBlockResult;", "Lnet/daum/android/cafe/model/RequestResult;", "blockId", "", "<init>", "(Ljava/lang/String;)V", "getBlockId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AddBlockResult extends RequestResult {
    public static final int $stable = 8;
    private final String blockId;

    public AddBlockResult(String s) {
        A.checkNotNullParameter(s, "blockId");
        super();
        this.blockId = s;
    }

    public final String component1() {
        return this.blockId;
    }

    public final AddBlockResult copy(String s) {
        A.checkNotNullParameter(s, "blockId");
        return new AddBlockResult(s);
    }

    public static AddBlockResult copy$default(AddBlockResult addBlockResult0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = addBlockResult0.blockId;
        }
        return addBlockResult0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof AddBlockResult ? A.areEqual(this.blockId, ((AddBlockResult)object0).blockId) : false;
    }

    public final String getBlockId() {
        return this.blockId;
    }

    @Override
    public int hashCode() {
        return this.blockId.hashCode();
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "AddBlockResult(blockId=" + this.blockId + ")";
    }
}

