package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.common.AdData.Builder;
import android.adservices.customaudience.CustomAudience.Builder;
import android.adservices.customaudience.JoinCustomAudienceRequest.Builder;
import android.adservices.customaudience.LeaveCustomAudienceRequest.Builder;
import android.adservices.customaudience.TrustedBiddingData.Builder;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.graphics.RectF;
import android.os.OutcomeReceiver;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.widget.EditText;
import androidx.privacysandbox.ads.adservices.adid.b;
import b0.a;

public abstract class h {
    public static void A(EditText editText0) {
        editText0.setIsHandwritingDelegate(true);
    }

    public static int[] C(Layout layout0, RectF rectF0, SegmentFinder segmentFinder0, a a0) {
        return layout0.getRangeForRect(rectF0, segmentFinder0, a0);
    }

    public static int b(Topic topic0) {
        return topic0.getTopicId();
    }

    public static AdData.Builder c() {
        return new AdData.Builder();
    }

    public static CustomAudience.Builder d() {
        return new CustomAudience.Builder();
    }

    public static JoinCustomAudienceRequest.Builder m() {
        return new JoinCustomAudienceRequest.Builder();
    }

    public static LeaveCustomAudienceRequest.Builder n() {
        return new LeaveCustomAudienceRequest.Builder();
    }

    public static TrustedBiddingData.Builder o() {
        return new TrustedBiddingData.Builder();
    }

    public static GraphemeClusterSegmentFinder s(CharSequence charSequence0, TextPaint textPaint0) {
        return new GraphemeClusterSegmentFinder(charSequence0, textPaint0);
    }

    public static SegmentFinder t(Object object0) {
        return (SegmentFinder)object0;
    }

    public static void x() {
    }

    public static void z(TopicsManager topicsManager0, GetTopicsRequest getTopicsRequest0, b b0, OutcomeReceiver outcomeReceiver0) {
        topicsManager0.getTopics(getTopicsRequest0, b0, outcomeReceiver0);
    }
}

