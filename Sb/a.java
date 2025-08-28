package sb;

import U7.l;
import android.widget.Toast;
import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.data.dto.KeGrammarCheckResult;
import retrofit2.d0;
import retrofit2.h;
import retrofit2.k;

public final class a implements k {
    public final U7.a b;
    public final b c;
    public final l d;

    public a(U7.a a0, b b0, l l0) {
        super();
        this.b = a0;
        this.c = b0;
        this.d = l0;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        A.checkNotNullParameter(h0, "call");
        A.checkNotNullParameter(throwable0, "t");
        this.b.invoke();
        Toast.makeText(b.access$getContext$p(this.c), b.access$getContext$p(this.c).getString(Z0.WriteArticleActivity_info_grammar_check_fail), 0).show();
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        A.checkNotNullParameter(h0, "call");
        A.checkNotNullParameter(d00, "response");
        this.b.invoke();
        if(d00.code() == 200) {
            KeGrammarCheckResult keGrammarCheckResult0 = (KeGrammarCheckResult)d00.body();
            List list0 = null;
            GrammarCheckResponse grammarCheckResponse0 = keGrammarCheckResult0 == null ? null : keGrammarCheckResult0.getResponse();
            if(grammarCheckResponse0 != null) {
                list0 = grammarCheckResponse0.getSentences();
            }
            if(list0 != null && grammarCheckResponse0.getHasGrammarError()) {
                this.d.invoke(grammarCheckResponse0);
                return;
            }
            String s = b.access$getContext$p(this.c).getString(Z0.WriteArticleActivity_info_no_grammar_error);
            Toast.makeText(b.access$getContext$p(this.c), s, 0).show();
        }
    }
}

