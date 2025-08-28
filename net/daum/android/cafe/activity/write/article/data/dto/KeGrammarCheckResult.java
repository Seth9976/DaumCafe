package net.daum.android.cafe.activity.write.article.data.dto;

import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/KeGrammarCheckResult;", "Lnet/daum/android/cafe/model/RequestResult;", "response", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "<init>", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;)V", "getResponse", "()Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KeGrammarCheckResult extends RequestResult {
    public static final int $stable = 8;
    private final GrammarCheckResponse response;

    public KeGrammarCheckResult(GrammarCheckResponse grammarCheckResponse0) {
        A.checkNotNullParameter(grammarCheckResponse0, "response");
        super();
        this.response = grammarCheckResponse0;
    }

    public final GrammarCheckResponse getResponse() {
        return this.response;
    }
}

