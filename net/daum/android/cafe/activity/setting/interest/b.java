package net.daum.android.cafe.activity.setting.interest;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.interest.InterestArticleResult;

public final class b implements c {
    public static final int $stable = 8;
    public final InterestArticleResult a;

    public b(InterestArticleResult interestArticleResult0) {
        A.checkNotNullParameter(interestArticleResult0, "result");
        super();
        this.a = interestArticleResult0;
    }

    public final InterestArticleResult getResult() {
        return this.a;
    }
}

