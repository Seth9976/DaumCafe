package net.daum.android.cafe.v5.domain.model;

import com.kakao.keditor.plugin.itemspec.grammarcheck.SentenceGrammarCheck;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001A\u00020\u000EJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableGrammarSentenceModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "sentence", "", "result", "", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSentence", "()Ljava/lang/String;", "getResult", "()Ljava/util/List;", "toKeSentenceGrammarCheck", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/SentenceGrammarCheck;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableGrammarSentenceModel implements a {
    public static final int $stable = 8;
    private final List result;
    private final String sentence;

    public OtableGrammarSentenceModel(String s, List list0) {
        A.checkNotNullParameter(s, "sentence");
        A.checkNotNullParameter(list0, "result");
        super();
        this.sentence = s;
        this.result = list0;
    }

    public final String component1() {
        return this.sentence;
    }

    public final List component2() {
        return this.result;
    }

    public final OtableGrammarSentenceModel copy(String s, List list0) {
        A.checkNotNullParameter(s, "sentence");
        A.checkNotNullParameter(list0, "result");
        return new OtableGrammarSentenceModel(s, list0);
    }

    public static OtableGrammarSentenceModel copy$default(OtableGrammarSentenceModel otableGrammarSentenceModel0, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableGrammarSentenceModel0.sentence;
        }
        if((v & 2) != 0) {
            list0 = otableGrammarSentenceModel0.result;
        }
        return otableGrammarSentenceModel0.copy(s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableGrammarSentenceModel)) {
            return false;
        }
        return A.areEqual(this.sentence, ((OtableGrammarSentenceModel)object0).sentence) ? A.areEqual(this.result, ((OtableGrammarSentenceModel)object0).result) : false;
    }

    public final List getResult() {
        return this.result;
    }

    public final String getSentence() {
        return this.sentence;
    }

    @Override
    public int hashCode() {
        return this.result.hashCode() + this.sentence.hashCode() * 0x1F;
    }

    public final SentenceGrammarCheck toKeSentenceGrammarCheck() {
        String s = this.sentence;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.result, 10));
        for(Object object0: this.result) {
            arrayList0.add(((OtableGrammarErrorModel)object0).toKeGrammarError());
        }
        return new SentenceGrammarCheck(s, arrayList0);
    }

    @Override
    public String toString() {
        return "OtableGrammarSentenceModel(sentence=" + this.sentence + ", result=" + this.result + ")";
    }
}

