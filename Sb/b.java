package sb;

import U7.a;
import U7.l;
import android.content.Context;
import android.widget.Toast;
import com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.subscribe.q;
import net.daum.android.cafe.external.retrofit.v;
import ub.d;

public final class b implements GrammarChecker {
    public static final int $stable = 8;
    public final Context a;
    public final d b;

    public b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = v.INSTANCE.getGrammarCheckerApi();
    }

    public static final Context access$getContext$p(b b0) {
        return b0.a;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker
    public Integer getRequestCode() {
        return null;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker
    public void grammarCheckAsync(String s, l l0, a a0) {
        A.checkNotNullParameter(s, "checkString");
        A.checkNotNullParameter(l0, "onGrammarErrorFound");
        A.checkNotNullParameter(a0, "onComplete");
        N7.b.thread$default(false, false, null, null, 0, new q(s, this, a0, l0), 0x1F, null);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker
    public void onGrammarCheckerClosed(boolean z, a a0) {
        A.checkNotNullParameter(a0, "applyResultToView");
        if(z) {
            String s = this.a.getString(Z0.WriteArticleActivity_info_grammar_check_done);
            Toast.makeText(this.a, s, 0).show();
        }
        a0.invoke();
    }
}

