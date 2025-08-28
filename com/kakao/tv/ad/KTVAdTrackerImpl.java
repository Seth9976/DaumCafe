package com.kakao.tv.ad;

import Z7.B;
import Z7.q;
import android.util.SparseArray;
import com.kakao.tv.ad.model.ADBanner;
import com.kakao.tv.ad.model.Creative;
import com.kakao.tv.ad.model.CreativeExtension;
import com.kakao.tv.ad.model.Linear;
import com.kakao.tv.ad.model.Tracking;
import com.kakao.tv.ad.model.TrackingEventType;
import com.kakao.tv.ad.model.VastAdModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.A0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 G2\u00020\u0001:\u0001GB\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\t\u0010\nJ!\u0010\u000E\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\u00062\b\b\u0002\u0010\r\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u000E\u0010\u000FJ%\u0010\u0013\u001A\u00020\b2\u0006\u0010\u0010\u001A\u00020\u00062\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u001F\u0010\u0017\u001A\u00020\b2\u000E\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011H\u0002\u00A2\u0006\u0004\b\u0017\u0010\u0018J\'\u0010\u001B\u001A\u0012\u0012\u0004\u0012\u00020\u00060\u0019j\b\u0012\u0004\u0012\u00020\u0006`\u001A2\u0006\u0010\u000B\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001D\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010\r\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\r\u0010\u001EJ+\u0010%\u001A\u00020\b2\u0006\u0010 \u001A\u00020\u001F2\b\u0010\"\u001A\u0004\u0018\u00010!2\b\u0010$\u001A\u0004\u0018\u00010#H\u0016\u00A2\u0006\u0004\b%\u0010&J\u000F\u0010\'\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\'\u0010\u001EJ\u000F\u0010(\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b(\u0010\u001EJ\u000F\u0010)\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b)\u0010\u001EJ\u000F\u0010*\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b*\u0010\u001EJ\u000F\u0010+\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b+\u0010\u001EJ\u0017\u0010,\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b,\u0010\nJ\u001F\u00100\u001A\u00020\b2\u0006\u0010.\u001A\u00020-2\u0006\u0010/\u001A\u00020-H\u0016\u00A2\u0006\u0004\b0\u00101J\u000F\u00102\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b2\u0010\u001EJ\u000F\u00103\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b3\u0010\u001EJ\u000F\u00104\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b4\u0010\u001EJ\u000F\u00105\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b5\u0010\u001ER@\u00108\u001A.\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001106j\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011`78\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b8\u00109R \u0010<\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060;0:8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b<\u0010=R$\u0010>\u001A\u0012\u0012\u0004\u0012\u00020\u00060\u0019j\b\u0012\u0004\u0012\u00020\u0006`\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001A\u00020@8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001A\u00020C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010F\u00A8\u0006H"}, d2 = {"Lcom/kakao/tv/ad/KTVAdTrackerImpl;", "Lcom/kakao/tv/ad/KTVAdTracker;", "Lcom/kakao/tv/ad/KTVAdProviderImpl;", "provider", "<init>", "(Lcom/kakao/tv/ad/KTVAdProviderImpl;)V", "", "error", "Lkotlin/L;", "sendErrorTracking", "(Ljava/lang/String;)V", "type", "", "clear", "sendTracking", "(Ljava/lang/String;Z)V", "name", "", "list", "logTrackingUrls", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/kakao/tv/ad/model/Tracking;", "trackingList", "parseTrackingList", "(Ljava/util/List;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getTrackingListFromMap", "(Ljava/lang/String;)Ljava/util/ArrayList;", "sendRemainedProgressTracking", "()V", "Lcom/kakao/tv/ad/model/VastAdModel;", "vastAdModel", "Lcom/kakao/tv/ad/model/Creative;", "creative", "Lcom/kakao/tv/ad/model/CreativeExtension;", "extension", "setVastModel", "(Lcom/kakao/tv/ad/model/VastAdModel;Lcom/kakao/tv/ad/model/Creative;Lcom/kakao/tv/ad/model/CreativeExtension;)V", "onImpression", "onStart", "onResume", "onPause", "onSkip", "onError", "", "currentPositionMs", "durationMs", "onProgress", "(JJ)V", "onComplete", "onClickAdMore", "onClickAdTextBanner", "onClickAdUnMute", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackingListMap", "Ljava/util/HashMap;", "Landroid/util/SparseArray;", "", "progressTrackingList", "Landroid/util/SparseArray;", "errorTrackingList", "Ljava/util/ArrayList;", "", "prevProgress", "F", "", "videoDurationSec", "I", "Lcom/kakao/tv/ad/KTVAdProviderImpl;", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdTrackerImpl implements KTVAdTracker {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/ad/KTVAdTrackerImpl$Companion;", "", "()V", "TAG", "", "TYPE_AD_MORE", "TYPE_AD_TEXT_BANNER", "TYPE_BANNER_IMPRESSION", "TYPE_COMPLETE", "TYPE_ERROR", "TYPE_IMPRESSION", "TYPE_PAUSE", "TYPE_PROGRESS_30SECONDS", "TYPE_PROGRESS_FIRST_QUARTILE", "TYPE_PROGRESS_MID_POINT", "TYPE_PROGRESS_THIRD_QUARTILE", "TYPE_RESUME", "TYPE_SKIP", "TYPE_START", "TYPE_UN_MUTE", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String TAG = "MonetAdTracker";
    private static final String TYPE_AD_MORE = "adMore";
    private static final String TYPE_AD_TEXT_BANNER = "adTextBanner";
    private static final String TYPE_BANNER_IMPRESSION = "bannerImpression";
    private static final String TYPE_COMPLETE = "complete";
    private static final String TYPE_ERROR = "error";
    private static final String TYPE_IMPRESSION = "impression";
    private static final String TYPE_PAUSE = "pause";
    private static final String TYPE_PROGRESS_30SECONDS = "progressThirtySeconds";
    private static final String TYPE_PROGRESS_FIRST_QUARTILE = "progressFirstQuartile";
    private static final String TYPE_PROGRESS_MID_POINT = "progressMidPoint";
    private static final String TYPE_PROGRESS_THIRD_QUARTILE = "progressThirdQuartile";
    private static final String TYPE_RESUME = "resume";
    private static final String TYPE_SKIP = "skip";
    private static final String TYPE_START = "start";
    private static final String TYPE_UN_MUTE = "unmute";
    private final ArrayList errorTrackingList;
    private float prevProgress;
    private final SparseArray progressTrackingList;
    private final KTVAdProviderImpl provider;
    private final HashMap trackingListMap;
    private int videoDurationSec;

    static {
        KTVAdTrackerImpl.Companion = new Companion(null);
    }

    public KTVAdTrackerImpl(KTVAdProviderImpl kTVAdProviderImpl0) {
        A.checkNotNullParameter(kTVAdProviderImpl0, "provider");
        super();
        this.provider = kTVAdProviderImpl0;
        this.trackingListMap = new HashMap();
        this.progressTrackingList = new SparseArray();
        this.errorTrackingList = new ArrayList();
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void clear() {
        this.prevProgress = 0.0f;
        this.videoDurationSec = 0;
        this.progressTrackingList.clear();
        this.trackingListMap.clear();
        this.errorTrackingList.clear();
    }

    private final ArrayList getTrackingListFromMap(String s) {
        List list0 = (List)this.trackingListMap.get(s);
        if(list0 instanceof ArrayList) {
            return (ArrayList)list0;
        }
        ArrayList arrayList0 = new ArrayList();
        this.trackingListMap.put(s, arrayList0);
        return arrayList0;
    }

    private final void logTrackingUrls(String s, List list0) {
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onClickAdMore() {
        this.sendTracking("adMore", false);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onClickAdTextBanner() {
        this.sendTracking("adTextBanner", false);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onClickAdUnMute() {
        this.sendTracking("unmute", false);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onComplete() {
        this.sendRemainedProgressTracking();
        KTVAdTrackerImpl.sendTracking$default(this, "complete", false, 2, null);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onError(String s) {
        A.checkNotNullParameter(s, "error");
        this.sendErrorTracking(s);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onImpression() {
        KTVAdTrackerImpl.sendTracking$default(this, "impression", false, 2, null);
        KTVAdTrackerImpl.sendTracking$default(this, "bannerImpression", false, 2, null);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onPause() {
        this.sendTracking("pause", false);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onProgress(long v, long v1) {
        this.videoDurationSec = (int)(v1 / 1000L);
        List list0 = (List)this.progressTrackingList.get(((int)(v / 1000L)));
        if(list0 != null) {
            for(Object object0: list0) {
                this.provider.sendTracking("progress(" + ((int)(v / 1000L)) + ')', ((String)object0));
            }
            this.progressTrackingList.remove(((int)(v / 1000L)));
        }
        float f = ((float)v) / ((float)v1);
        float f1 = this.prevProgress;
        if(Float.compare(f1, 0.25f) < 0 && f >= 0.25f) {
            this.prevProgress = f;
            KTVAdTrackerImpl.sendTracking$default(this, "progressFirstQuartile", false, 2, null);
        }
        else if(f1 < 0.5f && f > 0.5f) {
            this.prevProgress = f;
            KTVAdTrackerImpl.sendTracking$default(this, "progressMidPoint", false, 2, null);
        }
        else if(f1 < 0.75f && f > 0.75f) {
            this.prevProgress = f;
            KTVAdTrackerImpl.sendTracking$default(this, "progressThirdQuartile", false, 2, null);
        }
        if(((int)(v / 1000L)) >= 30) {
            KTVAdTrackerImpl.sendTracking$default(this, "progressThirtySeconds", false, 2, null);
        }
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onResume() {
        this.sendTracking("resume", false);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onSkip() {
        KTVAdTrackerImpl.sendTracking$default(this, "skip", false, 2, null);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void onStart() {
        KTVAdTrackerImpl.sendTracking$default(this, "start", false, 2, null);
    }

    private final void parseTrackingList(List list0) {
        if(list0 != null) {
            for(Object object0: list0) {
                Tracking tracking0 = (Tracking)object0;
                String s = tracking0.getUrl();
                if(s != null && s.length() != 0) {
                    TrackingEventType trackingEventType0 = tracking0.getEvent();
                    if(trackingEventType0 != null) {
                        switch(KTVAdTrackerImpl.WhenMappings.$EnumSwitchMapping$0[trackingEventType0.ordinal()]) {
                            case 1: {
                                this.getTrackingListFromMap("start").add(tracking0.getUrl());
                                break;
                            }
                            case 2: {
                                this.getTrackingListFromMap("resume").add(tracking0.getUrl());
                                break;
                            }
                            case 3: {
                                this.getTrackingListFromMap("pause").add(tracking0.getUrl());
                                break;
                            }
                            case 4: {
                                this.getTrackingListFromMap("skip").add(tracking0.getUrl());
                                break;
                            }
                            case 5: {
                                this.getTrackingListFromMap("complete").add(tracking0.getUrl());
                                break;
                            }
                            case 6: {
                                this.getTrackingListFromMap("progressFirstQuartile").add(tracking0.getUrl());
                                break;
                            }
                            case 7: {
                                this.getTrackingListFromMap("progressMidPoint").add(tracking0.getUrl());
                                break;
                            }
                            case 8: {
                                this.getTrackingListFromMap("progressThirdQuartile").add(tracking0.getUrl());
                                break;
                            }
                            case 9: {
                                this.getTrackingListFromMap("progressThirtySeconds").add(tracking0.getUrl());
                                break;
                            }
                            case 10: {
                                int v = tracking0.getOffsetTime();
                                List list1 = (List)this.progressTrackingList.get(v);
                                if(list1 == null) {
                                    list1 = new ArrayList();
                                }
                                list1.add(tracking0.getUrl());
                                this.progressTrackingList.put(v, list1);
                                break;
                            }
                            case 11: {
                                this.getTrackingListFromMap("unmute").add(tracking0.getUrl());
                            }
                        }
                    }
                }
            }
        }
    }

    private final void sendErrorTracking(String s) {
        for(Object object0: this.errorTrackingList) {
            String s1 = N.replace$default(((String)object0), "[ERRORCODE]", s, false, 4, null);
            this.provider.sendTracking("error", s1);
        }
    }

    private final void sendRemainedProgressTracking() {
        q q0 = B.until(0, this.progressTrackingList.size());
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = q0.iterator();
        while(iterator0.hasNext()) {
            int v = ((A0)iterator0).nextInt();
            int v1 = this.progressTrackingList.keyAt(v);
            Integer integer0 = v1 > this.videoDurationSec ? null : v1;
            if(integer0 != null) {
                arrayList0.add(integer0);
            }
        }
        for(Object object0: arrayList0) {
            int v2 = ((Number)object0).intValue();
            List list0 = (List)this.progressTrackingList.get(v2);
            if(list0 != null) {
                String s = "progress(" + v2 + ')';
                for(Object object1: list0) {
                    this.provider.sendTracking(s, ((String)object1));
                }
            }
        }
    }

    private final void sendTracking(String s, boolean z) {
        List list0 = (List)this.trackingListMap.get(s);
        if(list0 != null) {
            A.checkNotNullExpressionValue(list0, "trackingListMap[type] ?: return");
            for(Object object0: list0) {
                this.provider.sendTracking(s, ((String)object0));
            }
            if(z) {
                this.trackingListMap.put(s, null);
            }
        }
    }

    public static void sendTracking$default(KTVAdTrackerImpl kTVAdTrackerImpl0, String s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        kTVAdTrackerImpl0.sendTracking(s, z);
    }

    @Override  // com.kakao.tv.ad.KTVAdTracker
    public void setVastModel(VastAdModel vastAdModel0, Creative creative0, CreativeExtension creativeExtension0) {
        int v1;
        List list3;
        List list2;
        List list1;
        A.checkNotNullParameter(vastAdModel0, "vastAdModel");
        this.clear();
        this.trackingListMap.put("impression", vastAdModel0.getImpressionTrackingUrls());
        HashMap hashMap0 = this.trackingListMap;
        List list0 = null;
        if(creativeExtension0 == null) {
            list1 = null;
        }
        else {
            ADBanner aDBanner0 = creativeExtension0.getAdBanner();
            list1 = aDBanner0 == null ? null : aDBanner0.getImpressionTrackingUrls();
        }
        hashMap0.put("bannerImpression", list1);
        HashMap hashMap1 = this.trackingListMap;
        if(creative0 == null) {
            list2 = null;
        }
        else {
            Linear linear0 = creative0.getLinear();
            list2 = linear0 == null ? null : linear0.getClickTrackingUrls();
        }
        hashMap1.put("adMore", list2);
        HashMap hashMap2 = this.trackingListMap;
        if(creativeExtension0 == null) {
            list3 = null;
        }
        else {
            ADBanner aDBanner1 = creativeExtension0.getAdBanner();
            list3 = aDBanner1 == null ? null : aDBanner1.getClickTrackingUrls();
        }
        hashMap2.put("adTextBanner", list3);
        this.errorTrackingList.addAll(vastAdModel0.getErrorUrl());
        if(creative0 != null) {
            Linear linear1 = creative0.getLinear();
            if(linear1 != null) {
                list0 = linear1.getTrackings();
            }
        }
        this.parseTrackingList(list0);
        int v = 0;
        if(creative0 == null) {
            v1 = 0;
        }
        else {
            List list4 = creative0.getCompanionAds();
            v1 = list4 == null ? 0 : list4.size();
        }
        if(v1 <= 0) {
            if(creative0 != null) {
                List list5 = creative0.getNonLinearAds();
                if(list5 != null) {
                    v = list5.size();
                }
            }
            if(v > 0) {
                this.onError("200");
            }
        }
        else {
            this.onError("200");
        }
    }
}

