package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionConfig.Builder;
import android.adservices.adselection.AdSelectionConfig;
import android.adservices.adselection.AdSelectionManager;
import android.adservices.adselection.AdSelectionOutcome;
import android.adservices.adselection.ReportImpressionRequest;
import android.adservices.appsetid.AppSetId;
import android.adservices.appsetid.AppSetIdManager;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.topics.GetTopicsRequest.Builder;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.net.Uri;
import android.os.OutcomeReceiver;
import java.util.ArrayList;

public abstract class b {
    public static void A(AdSelectionManager adSelectionManager0, ReportImpressionRequest reportImpressionRequest0, androidx.privacysandbox.ads.adservices.adid.b b0, OutcomeReceiver outcomeReceiver0) {
        adSelectionManager0.reportImpression(reportImpressionRequest0, b0, outcomeReceiver0);
    }

    public static AdSelectionConfig.Builder c() {
        return new AdSelectionConfig.Builder();
    }

    public static AdSelectionConfig.Builder d(AdSelectionConfig.Builder adSelectionConfig$Builder0, AdSelectionSignals adSelectionSignals0) {
        return adSelectionConfig$Builder0.setAdSelectionSignals(adSelectionSignals0);
    }

    public static AdSelectionConfig.Builder e(AdSelectionConfig.Builder adSelectionConfig$Builder0, AdTechIdentifier adTechIdentifier0) {
        return adSelectionConfig$Builder0.setSeller(adTechIdentifier0);
    }

    public static AdSelectionConfig.Builder f(AdSelectionConfig.Builder adSelectionConfig$Builder0, Uri uri0) {
        return adSelectionConfig$Builder0.setDecisionLogicUri(uri0);
    }

    public static AdSelectionConfig.Builder g(AdSelectionConfig.Builder adSelectionConfig$Builder0, ArrayList arrayList0) {
        return adSelectionConfig$Builder0.setCustomAudienceBuyers(arrayList0);
    }

    public static AdSelectionManager h(Object object0) [...] // Inlined contents

    public static AdSelectionOutcome i(Object object0) [...] // Inlined contents

    public static ReportImpressionRequest j(long v, AdSelectionConfig adSelectionConfig0) {
        return new ReportImpressionRequest(v, adSelectionConfig0);
    }

    public static AppSetId k(Object object0) [...] // Inlined contents

    public static AppSetIdManager l(Object object0) [...] // Inlined contents

    public static GetTopicsRequest.Builder o() {
        return new GetTopicsRequest.Builder();
    }

    public static GetTopicsResponse s(Object object0) [...] // Inlined contents

    public static Topic t(Object object0) [...] // Inlined contents

    public static TopicsManager u(Object object0) [...] // Inlined contents

    public static void y() {
    }

    public static void z(AdSelectionManager adSelectionManager0, AdSelectionConfig adSelectionConfig0, androidx.privacysandbox.ads.adservices.adid.b b0, OutcomeReceiver outcomeReceiver0) {
        adSelectionManager0.selectAds(adSelectionConfig0, b0, outcomeReceiver0);
    }
}

