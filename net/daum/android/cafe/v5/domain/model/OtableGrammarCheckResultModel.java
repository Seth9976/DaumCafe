package net.daum.android.cafe.v5.domain.model;

import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001A\u00020\nJ\u000F\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableGrammarCheckResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "sentences", "", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarSentenceModel;", "<init>", "(Ljava/util/List;)V", "getSentences", "()Ljava/util/List;", "toKeGrammarCheckResponse", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableGrammarCheckResultModel implements a {
    public static final int $stable = 8;
    private final List sentences;

    public OtableGrammarCheckResultModel(List list0) {
        A.checkNotNullParameter(list0, "sentences");
        super();
        this.sentences = list0;
    }

    public final List component1() {
        return this.sentences;
    }

    public final OtableGrammarCheckResultModel copy(List list0) {
        A.checkNotNullParameter(list0, "sentences");
        return new OtableGrammarCheckResultModel(list0);
    }

    public static OtableGrammarCheckResultModel copy$default(OtableGrammarCheckResultModel otableGrammarCheckResultModel0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = otableGrammarCheckResultModel0.sentences;
        }
        return otableGrammarCheckResultModel0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OtableGrammarCheckResultModel ? A.areEqual(this.sentences, ((OtableGrammarCheckResultModel)object0).sentences) : false;
    }

    public final List getSentences() {
        return this.sentences;
    }

    @Override
    public int hashCode() {
        return this.sentences.hashCode();
    }

    public final GrammarCheckResponse toKeGrammarCheckResponse() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.sentences, 10));
        for(Object object0: this.sentences) {
            arrayList0.add(((OtableGrammarSentenceModel)object0).toKeSentenceGrammarCheck());
        }
        return new GrammarCheckResponse(arrayList0);
    }

    @Override
    public String toString() {
        return "OtableGrammarCheckResultModel(sentences=" + this.sentences + ")";
    }
}

