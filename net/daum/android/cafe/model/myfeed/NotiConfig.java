package net.daum.android.cafe.model.myfeed;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001B\u0010\n\u001A\u00020\u00002\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/model/myfeed/NotiConfig;", "", "keywordConfigList", "", "Lnet/daum/android/cafe/model/myfeed/KeywordConfig;", "<init>", "(Ljava/util/List;)V", "getKeywordConfigList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotiConfig {
    public static final int $stable = 8;
    private final List keywordConfigList;

    public NotiConfig(List list0) {
        super();
        this.keywordConfigList = list0;
    }

    public final List component1() {
        return this.keywordConfigList;
    }

    public final NotiConfig copy(List list0) {
        return new NotiConfig(list0);
    }

    public static NotiConfig copy$default(NotiConfig notiConfig0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = notiConfig0.keywordConfigList;
        }
        return notiConfig0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof NotiConfig ? A.areEqual(this.keywordConfigList, ((NotiConfig)object0).keywordConfigList) : false;
    }

    public final List getKeywordConfigList() {
        return this.keywordConfigList;
    }

    @Override
    public int hashCode() {
        return this.keywordConfigList == null ? 0 : this.keywordConfigList.hashCode();
    }

    @Override
    public String toString() {
        return "NotiConfig(keywordConfigList=" + this.keywordConfigList + ")";
    }
}

