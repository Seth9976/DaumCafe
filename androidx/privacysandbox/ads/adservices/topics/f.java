package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.TopicsManager;
import android.content.Context;
import kotlin.jvm.internal.A;

public final class f extends TopicsManagerImplCommon {
    public f(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(TopicsManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…opicsManager::class.java)");
        super(((TopicsManager)object0));
    }
}

