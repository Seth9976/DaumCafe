package net.daum.android.cafe.activity.search;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;

public final class d {
    public d(s s0) {
        super();
    }

    public final Intent newIntent(Context context0) {
        return new Intent(context0, SearchActivity.class);
    }

    public final Intent newIntent(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "query");
        Intent intent0 = this.newIntent(context0);
        intent0.putExtra("SEARCH_QUERY", s);
        return intent0;
    }

    public final Intent newIntentForHome(Context context0, SearchTargetInitParam searchTargetInitParam0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(searchTargetInitParam0, "searchTarget");
        A.checkNotNullParameter(s, "query");
        Intent intent0 = this.newIntent(context0);
        intent0.putExtra("SEARCH_QUERY", s);
        intent0.putExtra("SEARCH_TARGET", searchTargetInitParam0);
        intent0.putExtra("SKIP_CLICK_LOG", true);
        return intent0;
    }

    public final Intent newIntentForOcafe(Context context0, SearchTargetInitParam searchTargetInitParam0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(searchTargetInitParam0, "searchTarget");
        Intent intent0 = this.newIntent(context0);
        intent0.putExtra("SEARCH_TARGET", searchTargetInitParam0);
        return intent0;
    }
}

