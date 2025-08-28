package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import androidx.privacysandbox.ads.adservices.adselection.b;
import kotlin.jvm.internal.A;

public final class g extends TopicsManagerImplCommon {
    public g(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(TopicsManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…opicsManager::class.java)");
        super(((TopicsManager)object0));
    }

    @Override  // androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon
    public GetTopicsRequest convertRequest$ads_adservices_release(a a0) {
        A.checkNotNullParameter(a0, "request");
        GetTopicsRequest getTopicsRequest0 = b.o().setAdsSdkName(a0.getAdsSdkName()).setShouldRecordObservation(a0.shouldRecordObservation()).build();
        A.checkNotNullExpressionValue(getTopicsRequest0, "Builder()\n            .s…ion)\n            .build()");
        return getTopicsRequest0;
    }
}

