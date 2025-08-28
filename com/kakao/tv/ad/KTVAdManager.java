package com.kakao.tv.ad;

import U7.l;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import com.kakao.tv.ad.exception.KTVAdException;
import com.kakao.tv.ad.http.HttpParameter;
import com.kakao.tv.ad.model.ADBanner;
import com.kakao.tv.ad.model.AdBreak;
import com.kakao.tv.ad.model.AdSource;
import com.kakao.tv.ad.model.AdTagUri;
import com.kakao.tv.ad.model.Creative;
import com.kakao.tv.ad.model.CreativeExtension;
import com.kakao.tv.ad.model.Extension;
import com.kakao.tv.ad.model.Icon;
import com.kakao.tv.ad.model.KTVAdControllerViewData;
import com.kakao.tv.ad.model.Linear;
import com.kakao.tv.ad.model.SkipOffset;
import com.kakao.tv.ad.model.VMapModel;
import com.kakao.tv.ad.model.VastAdData;
import com.kakao.tv.ad.model.VastAdModel;
import com.kakao.tv.ad.model.VastModel;
import com.kakao.tv.ad.parser.VMapParser;
import com.kakao.tv.ad.util.AdLog;
import com.kakao.tv.ad.util.KotlinUtilsKt;
import com.kakao.tv.ad.util.VastMediaFilePicker;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u001A\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 w2\u00020\u0001:\u0002wxB\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0015\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000F\u0010\u0010J-\u0010\u0016\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\f2\u0006\u0010\u0013\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001A\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001A\u0010\u0019J\r\u0010\u001B\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001B\u0010\u0019J\u001D\u0010\u001F\u001A\u00020\u000E2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001E\u001A\u00020\u001C\u00A2\u0006\u0004\b\u001F\u0010 J\u0015\u0010\"\u001A\u00020\u000E2\u0006\u0010!\u001A\u00020\f\u00A2\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001A\u00020\u000E\u00A2\u0006\u0004\b#\u0010\u0019J\r\u0010$\u001A\u00020\u000E\u00A2\u0006\u0004\b$\u0010\u0019J\u001D\u0010\'\u001A\u00020\u000E2\u0006\u0010%\u001A\u00020\u001C2\u0006\u0010&\u001A\u00020\u001C\u00A2\u0006\u0004\b\'\u0010 J\r\u0010(\u001A\u00020\u000E\u00A2\u0006\u0004\b(\u0010\u0019J\'\u0010+\u001A\u00020\u000E2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010)\u001A\u00020\u001C2\b\b\u0002\u0010*\u001A\u00020\u001C\u00A2\u0006\u0004\b+\u0010,J\r\u0010-\u001A\u00020\u000E\u00A2\u0006\u0004\b-\u0010\u0019J\r\u0010.\u001A\u00020\u000E\u00A2\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001A\u00020\u000E\u00A2\u0006\u0004\b/\u0010\u0019J\u0015\u00100\u001A\u00020\u000E2\u0006\u0010&\u001A\u00020\u001C\u00A2\u0006\u0004\b0\u00101J\r\u00102\u001A\u00020\u000E\u00A2\u0006\u0004\b2\u0010\u0019J\r\u00103\u001A\u00020\u000E\u00A2\u0006\u0004\b3\u0010\u0019J\r\u00104\u001A\u00020\u000E\u00A2\u0006\u0004\b4\u0010\u0019J\r\u00105\u001A\u00020\u000E\u00A2\u0006\u0004\b5\u0010\u0019J\r\u00106\u001A\u00020\u000E\u00A2\u0006\u0004\b6\u0010\u0019J+\u00108\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f072\u0006\u0010\u0013\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0014H\u0002\u00A2\u0006\u0004\b8\u00109J\u000F\u0010:\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b:\u0010\u0019J#\u0010>\u001A\u00020\u000E2\b\u0010<\u001A\u0004\u0018\u00010;2\b\b\u0002\u0010=\u001A\u00020\u001CH\u0002\u00A2\u0006\u0004\b>\u0010?J\u0017\u0010B\u001A\u00020\u000E2\u0006\u0010A\u001A\u00020@H\u0002\u00A2\u0006\u0004\bB\u0010CJ\u000F\u0010D\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\bD\u0010\u0019J+\u0010K\u001A\u00020\u000E2\u0006\u0010F\u001A\u00020E2\b\u0010H\u001A\u0004\u0018\u00010G2\b\u0010J\u001A\u0004\u0018\u00010IH\u0002\u00A2\u0006\u0004\bK\u0010LJ\u000F\u0010M\u001A\u00020EH\u0002\u00A2\u0006\u0004\bM\u0010NR\u001A\u0010P\u001A\b\u0012\u0004\u0012\u00020\f0O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bP\u0010QR\u001A\u0010R\u001A\b\u0012\u0004\u0012\u00020\f0O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bR\u0010QR\u0018\u0010T\u001A\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001A\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010X\u001A\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b^\u0010]R\u0016\u0010_\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010`\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b`\u0010]R\u0016\u0010a\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\ba\u0010]R\u0016\u0010b\u001A\u00020E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001A\u00020E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bd\u0010cR\u0016\u0010e\u001A\u00020E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010f\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bf\u0010[R\u0016\u0010g\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bg\u0010[R\u001A\u0010j\u001A\b\u0012\u0004\u0012\u00020i0h8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001A\u00020E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bl\u0010cR\u0016\u0010m\u001A\u00020E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bm\u0010cR\u001C\u0010n\u001A\u00020\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\f\n\u0004\bn\u0010Y\u0012\u0004\bo\u0010\u0019R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010pR\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0007\u0010qR\u0014\u0010\t\u001A\u00020\b8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\t\u0010rR\u0017\u0010v\u001A\b\u0012\u0004\u0012\u00020i0s8F\u00A2\u0006\u0006\u001A\u0004\bt\u0010u\u00A8\u0006y"}, d2 = {"Lcom/kakao/tv/ad/KTVAdManager;", "", "Landroid/content/Context;", "context", "Lcom/kakao/tv/ad/KTVAdEventListener;", "listener", "Lcom/kakao/tv/ad/KTVAdProvider;", "provider", "Lcom/kakao/tv/ad/KTVAdTracker;", "tracker", "<init>", "(Landroid/content/Context;Lcom/kakao/tv/ad/KTVAdEventListener;Lcom/kakao/tv/ad/KTVAdProvider;Lcom/kakao/tv/ad/KTVAdTracker;)V", "", "vmalXml", "Lkotlin/L;", "requestVmapXml", "(Ljava/lang/String;)V", "requestUrl", "requestBody", "adid", "", "isLimitAdTrackingEnabled", "requestVmapUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "enableExtensionAdBreak", "()V", "onAdVideoCompleted", "skipAdVideoOnError", "", "currentPositionMs", "adDurationMs", "onAdVideoMediaTime", "(JJ)V", "error", "onAdVideoError", "onContentsVideoCompleted", "setCurrentContentSeekingFromUser", "position", "duration", "setCurrentContentSeeking", "onClearContentRunningTime", "currentDurationMs", "intervalTime", "onContentsVideoMediaTime", "(JJJ)V", "onClickSkipAdVideo", "onClickAdMoreForTracking", "onClickAdTextBannerForTracking", "onImpressionAdForTracking", "(J)V", "onStartAdVideoForTracking", "onResumeAdVideoForTracking", "onPauseAdVideoForTracking", "onClickAdUnMuteForTracking", "clear", "", "createVmapRequestHeaderData", "(Ljava/lang/String;Z)Ljava/util/Map;", "startNextAdVideoOrContentsVideo", "Lcom/kakao/tv/ad/model/AdBreak;", "adBreak", "seekFromPositionMs", "prepareAdVideoWithAdBreak", "(Lcom/kakao/tv/ad/model/AdBreak;J)V", "Lcom/kakao/tv/ad/model/VastModel;", "vastModel", "prepareAdVideoWithVast", "(Lcom/kakao/tv/ad/model/VastModel;)V", "onEmptyAdVideo", "", "adCount", "Lcom/kakao/tv/ad/model/Creative;", "creative", "Lcom/kakao/tv/ad/model/CreativeExtension;", "extension", "notifyAdControllerViewData", "(ILcom/kakao/tv/ad/model/Creative;Lcom/kakao/tv/ad/model/CreativeExtension;)V", "getConvertedCurrentAdStep", "()I", "", "markedMidrolls", "Ljava/util/List;", "midRollTimeoffsets", "Lcom/kakao/tv/ad/model/VMapModel;", "currentVmapModel", "Lcom/kakao/tv/ad/model/VMapModel;", "currentVastModel", "Lcom/kakao/tv/ad/model/VastModel;", "currentAdDuration", "Ljava/lang/String;", "currentContentSeekingFromUser", "Z", "oldContentPositionMs", "J", "currentContentPositionMs", "currentContentRunningTimeMs", "currentContentDurationMs", "currentContentRestorePositionMs", "currentAdSequence", "I", "currentAdCount", "currentAdStep", "isAdLoading", "isAdPreLoading", "Landroidx/lifecycle/X;", "Lcom/kakao/tv/ad/model/KTVAdControllerViewData;", "_adControllerViewData", "Landroidx/lifecycle/X;", "deviceWidth", "deviceHeight", "adType", "getAdType$annotations", "Lcom/kakao/tv/ad/KTVAdEventListener;", "Lcom/kakao/tv/ad/KTVAdProvider;", "Lcom/kakao/tv/ad/KTVAdTracker;", "Landroidx/lifecycle/S;", "getAdControllerViewData", "()Landroidx/lifecycle/S;", "adControllerViewData", "Companion", "Type", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdManager {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/ad/KTVAdManager$Companion;", "", "()V", "AD_STEP_MID", "", "AD_STEP_NONE", "AD_STEP_POST", "AD_STEP_PRE", "TYPE_ENTER_PLAYER_NONE", "", "TYPE_ENTER_PLAYER_VIEW", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/kakao/tv/ad/KTVAdManager$Type;", "", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public @interface Type {
    }

    public static final int AD_STEP_MID = 1;
    public static final int AD_STEP_NONE = -1;
    public static final int AD_STEP_POST = 2;
    public static final int AD_STEP_PRE = 0;
    public static final Companion Companion = null;
    private static final String TYPE_ENTER_PLAYER_NONE = "none";
    private static final String TYPE_ENTER_PLAYER_VIEW = "enterPlayerView";
    private final X _adControllerViewData;
    private String adType;
    private int currentAdCount;
    private String currentAdDuration;
    private int currentAdSequence;
    private int currentAdStep;
    private long currentContentDurationMs;
    private long currentContentPositionMs;
    private long currentContentRestorePositionMs;
    private long currentContentRunningTimeMs;
    private boolean currentContentSeekingFromUser;
    private VastModel currentVastModel;
    private VMapModel currentVmapModel;
    private int deviceHeight;
    private int deviceWidth;
    private boolean isAdLoading;
    private boolean isAdPreLoading;
    private final KTVAdEventListener listener;
    private final List markedMidrolls;
    private final List midRollTimeoffsets;
    private long oldContentPositionMs;
    private final KTVAdProvider provider;
    private final KTVAdTracker tracker;

    static {
        KTVAdManager.Companion = new Companion(null);
    }

    public KTVAdManager(Context context0, KTVAdEventListener kTVAdEventListener0, KTVAdProvider kTVAdProvider0, KTVAdTracker kTVAdTracker0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(kTVAdEventListener0, "listener");
        A.checkNotNullParameter(kTVAdProvider0, "provider");
        A.checkNotNullParameter(kTVAdTracker0, "tracker");
        super();
        this.listener = kTVAdEventListener0;
        this.provider = kTVAdProvider0;
        this.tracker = kTVAdTracker0;
        this.markedMidrolls = new ArrayList();
        this.midRollTimeoffsets = new ArrayList();
        this.currentAdStep = -1;
        this._adControllerViewData = new X();
        Resources resources0 = context0.getResources();
        A.checkNotNullExpressionValue(resources0, "context.resources");
        this.deviceWidth = resources0.getDisplayMetrics().widthPixels;
        Resources resources1 = context0.getResources();
        A.checkNotNullExpressionValue(resources1, "context.resources");
        this.deviceHeight = resources1.getDisplayMetrics().heightPixels;
        this.adType = "none";
    }

    public static final int access$getCurrentAdCount$p(KTVAdManager kTVAdManager0) {
        return kTVAdManager0.currentAdCount;
    }

    public static final VMapModel access$getCurrentVmapModel$p(KTVAdManager kTVAdManager0) {
        return kTVAdManager0.currentVmapModel;
    }

    public static final boolean access$isAdLoading$p(KTVAdManager kTVAdManager0) {
        return kTVAdManager0.isAdLoading;
    }

    public static final void access$setCurrentAdStep$p(KTVAdManager kTVAdManager0, int v) {
        kTVAdManager0.currentAdStep = v;
    }

    public static final void access$setOldContentPositionMs$p(KTVAdManager kTVAdManager0, long v) {
        kTVAdManager0.oldContentPositionMs = v;
    }

    public final void clear() {
        this.isAdLoading = false;
        this.currentAdStep = -1;
        this.currentVmapModel = null;
        this.currentVastModel = null;
        this.currentContentRunningTimeMs = 0L;
        this.currentContentPositionMs = 0L;
        this.currentContentDurationMs = 0L;
        this.currentContentRestorePositionMs = 0L;
        this.currentContentSeekingFromUser = false;
        this.currentAdCount = 0;
        this.currentAdSequence = 0;
        this.currentAdDuration = null;
        this.oldContentPositionMs = 0L;
        this.adType = "none";
        this.markedMidrolls.clear();
        this.midRollTimeoffsets.clear();
        this.tracker.clear();
    }

    private final Map createVmapRequestHeaderData(String s, boolean z) {
        Map map0 = new HashMap();
        ((HashMap)map0).put("Content-Type", "application/json");
        ((HashMap)map0).put("Accept", "application/xml");
        ((HashMap)map0).put("ROCKWELL-ADID", s);
        ((HashMap)map0).put("ROCKWELL-ADID-LAT", String.valueOf(z));
        return map0;
    }

    public final void enableExtensionAdBreak() {
        this.adType = "enterPlayerView";
    }

    public final S getAdControllerViewData() {
        return this._adControllerViewData;
    }

    private static void getAdType$annotations() {
    }

    private final int getConvertedCurrentAdStep() {
        int v = this.currentAdStep;
        switch(v) {
            case 0: {
                return 0;
            }
            case 1: {
                return 1;
            }
            default: {
                return v == 2 ? 1 : -1;
            }
        }
    }

    private final void notifyAdControllerViewData(int v, Creative creative0, CreativeExtension creativeExtension0) {
        String s7;
        String s4;
        String s3;
        String s2;
        String s = null;
        if(creative0 == null) {
            this._adControllerViewData.setValue(null);
            return;
        }
        X x0 = this._adControllerViewData;
        int v1 = this.getConvertedCurrentAdStep();
        Linear linear0 = creative0.getLinear();
        String s1 = linear0 == null ? null : linear0.getClickThroughUrl();
        int v2 = 0;
        int v3 = s1 == null || s1.length() == 0 ? 1 : 0;
        if(creativeExtension0 == null) {
            s2 = null;
        }
        else {
            ADBanner aDBanner0 = creativeExtension0.getAdBanner();
            s2 = aDBanner0 == null ? null : aDBanner0.getTitle();
        }
        if(s2 == null || s2.length() == 0) {
            v2 = 1;
        }
        Linear linear1 = creative0.getLinear();
        if(linear1 == null) {
            s3 = null;
        }
        else {
            List list0 = linear1.getIcons();
            if(list0 == null) {
                s3 = null;
            }
            else {
                Object object0 = null;
                for(Object object1: list0) {
                    if(A.areEqual(((Icon)object1).getIconType(), "source")) {
                        object0 = object1;
                        break;
                    }
                }
                s3 = ((Icon)object0) == null ? null : ((Icon)object0).getIconText();
            }
        }
        if(creativeExtension0 == null) {
            s4 = null;
        }
        else {
            ADBanner aDBanner1 = creativeExtension0.getAdBanner();
            s4 = aDBanner1 == null ? null : aDBanner1.getTitle();
        }
        int v4 = this.currentAdSequence + 1;
        this.currentAdSequence = v4;
        String s5 = creative0.getSequence();
        String s6 = creativeExtension0 == null ? null : creativeExtension0.getAdvertiserDesc();
        Linear linear2 = creative0.getLinear();
        long v5 = KotlinUtilsKt.toMillis((linear2 == null ? null : linear2.getDuration()));
        Linear linear3 = creative0.getLinear();
        if(linear3 == null) {
            s7 = null;
        }
        else {
            SkipOffset skipOffset0 = linear3.getSkipOffset();
            s7 = skipOffset0 == null ? null : skipOffset0.getOffset();
        }
        int v6 = KotlinUtilsKt.toSeconds(s7);
        Linear linear4 = creative0.getLinear();
        String s8 = linear4 == null ? null : linear4.getClickThroughUrl();
        if(creativeExtension0 != null) {
            ADBanner aDBanner2 = creativeExtension0.getAdBanner();
            if(aDBanner2 != null) {
                s = aDBanner2.getClickThroughUrl();
            }
        }
        x0.postValue(new KTVAdControllerViewData(v1, ((boolean)(v3 ^ 1)), ((boolean)(v2 ^ 1)), s3, s4, v, v4, s5, s6, v5, v6, s8, s));
    }

    public final void onAdVideoCompleted() {
        this.tracker.onComplete();
        this.startNextAdVideoOrContentsVideo();
    }

    public final void onAdVideoError(String s) {
        A.checkNotNullParameter(s, "error");
        this.tracker.onError(s);
    }

    public final void onAdVideoMediaTime(long v, long v1) {
        this.tracker.onProgress(v, v1);
        long v2 = KotlinUtilsKt.toMillis(this.currentAdDuration);
        if(Math.abs(v2 - v1) > 1000L && v2 < v1 && v >= v2) {
            this.onAdVideoCompleted();
        }
    }

    public final void onClearContentRunningTime() {
        if(this.currentContentRunningTimeMs != 0L) {
            this.currentContentRunningTimeMs = 0L;
        }
    }

    public final void onClickAdMoreForTracking() {
        this.tracker.onClickAdMore();
    }

    public final void onClickAdTextBannerForTracking() {
        this.tracker.onClickAdTextBanner();
    }

    public final void onClickAdUnMuteForTracking() {
        this.tracker.onClickAdUnMute();
    }

    public final void onClickSkipAdVideo() {
        this.tracker.onSkip();
        this.startNextAdVideoOrContentsVideo();
    }

    public final void onContentsVideoCompleted() {
        this.currentAdStep = 2;
        this.startNextAdVideoOrContentsVideo();
    }

    public final void onContentsVideoMediaTime(long v, long v1, long v2) {
        this.currentContentRunningTimeMs += v2;
        this.currentContentPositionMs = v;
        this.currentContentDurationMs = v1;
        if(v >= v1) {
            this.currentAdStep = 2;
            return;
        }
        this.currentAdStep = 1;
        if(!this.isAdLoading) {
            this.startNextAdVideoOrContentsVideo();
        }
    }

    public static void onContentsVideoMediaTime$default(KTVAdManager kTVAdManager0, long v, long v1, long v2, int v3, Object object0) {
        if((v3 & 4) != 0) {
            v2 = 500L;
        }
        kTVAdManager0.onContentsVideoMediaTime(v, v1, v2);
    }

    private final void onEmptyAdVideo() {
        this.currentVastModel = null;
        switch(this.currentAdStep) {
            case 0: {
                this.listener.onStartContentsVideo(0L);
                return;
            }
            case 1: {
                if(this.listener.isAdPlaying()) {
                    this.listener.onStartContentsVideo(this.currentContentRestorePositionMs);
                    return;
                }
                return;
            }
            case 2: {
                this.listener.onFinishAllAdVideo();
            }
        }
    }

    public final void onImpressionAdForTracking(long v) {
        if(Math.abs(KotlinUtilsKt.toMillis(this.currentAdDuration) - v) > 1000L) {
            this.tracker.onError("202");
        }
        this.tracker.onImpression();
    }

    public final void onPauseAdVideoForTracking() {
        this.tracker.onPause();
    }

    public final void onResumeAdVideoForTracking() {
        this.tracker.onResume();
    }

    public final void onStartAdVideoForTracking() {
        this.tracker.onStart();
    }

    private final void prepareAdVideoWithAdBreak(AdBreak adBreak0, long v) {
        VastModel vastModel0;
        this.currentContentRestorePositionMs = this.currentContentPositionMs;
        CharSequence charSequence0 = null;
        if(adBreak0 == null) {
            vastModel0 = null;
        }
        else {
            AdSource adSource0 = adBreak0.getAdSource();
            if(adSource0 == null) {
                vastModel0 = null;
            }
            else {
                VastAdData vastAdData0 = adSource0.getVastAdData();
                vastModel0 = vastAdData0 == null ? null : vastAdData0.getVastModel();
            }
        }
        if(vastModel0 != null) {
            this.prepareAdVideoWithVast(vastModel0);
            return;
        }
        long v1 = this.currentContentRunningTimeMs > 0L ? this.currentContentRunningTimeMs / 1000L : 0L;
        if(adBreak0 != null) {
            AdSource adSource1 = adBreak0.getAdSource();
            if(adSource1 != null) {
                AdTagUri adTagUri0 = adSource1.getAdTagUri();
                if(adTagUri0 != null) {
                    String s = adTagUri0.getAdTagUri();
                    if(s != null) {
                        String s1 = N.replace$default(s, "[PLAYTIME]", String.valueOf(v1), false, 4, null);
                        if(s1 != null) {
                            String s2 = N.replace$default(s1, "[CONTENTPLAYHEAD]", KotlinUtilsKt.toDateFormat$default(this.currentContentPositionMs, null, 1, null), false, 4, null);
                            if(s2 != null) {
                                charSequence0 = N.replace$default(s2, "[SEEKFROM]", (v <= 0L ? "[SEEKFROM]" : KotlinUtilsKt.toDateFormat$default(v, null, 1, null)), false, 4, null);
                            }
                        }
                    }
                }
            }
        }
        if(charSequence0 != null && charSequence0.length() != 0) {
            this.isAdLoading = true;
            HttpParameter httpParameter0 = HttpParameter.Companion.builder().headers(G0.emptyMap()).build();
            com.kakao.tv.ad.KTVAdManager.prepareAdVideoWithAdBreak.1 kTVAdManager$prepareAdVideoWithAdBreak$10 = new l(adBreak0) {
                final AdBreak $adBreak;

                {
                    KTVAdManager.this = kTVAdManager0;
                    this.$adBreak = adBreak0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((VastModel)object0));
                    return L.INSTANCE;
                }

                public final void invoke(VastModel vastModel0) {
                    A.checkNotNullParameter(vastModel0, "it");
                    if(KTVAdManager.this.currentAdStep == 1) {
                        Collection collection0 = vastModel0.getVastAdModels();
                        if(collection0 != null && !collection0.isEmpty()) {
                            KTVAdManager.this.markedMidrolls.add(this.$adBreak.getTimeOffset());
                            if(KTVAdManager.this.midRollTimeoffsets.remove(this.$adBreak.getTimeOffset())) {
                                KTVAdManager.this.listener.onMidRollTimeoffsets(KTVAdManager.this.midRollTimeoffsets);
                            }
                        }
                    }
                    KTVAdManager.this.isAdLoading = false;
                    KTVAdManager.this.currentAdCount = vastModel0.getVastAdModels().size();
                    KTVAdManager.this.prepareAdVideoWithVast(vastModel0);
                }
            };
            com.kakao.tv.ad.KTVAdManager.prepareAdVideoWithAdBreak.2 kTVAdManager$prepareAdVideoWithAdBreak$20 = new l() {
                {
                    KTVAdManager.this = kTVAdManager0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((KTVAdException)object0));
                    return L.INSTANCE;
                }

                public final void invoke(KTVAdException kTVAdException0) {
                    A.checkNotNullParameter(kTVAdException0, "it");
                    KTVAdManager.this.isAdLoading = false;
                    if(!KTVAdManager.this.listener.onInterceptException(kTVAdException0)) {
                        KTVAdManager.this.onEmptyAdVideo();
                    }
                }
            };
            this.provider.loadVast(((String)charSequence0), httpParameter0, kTVAdManager$prepareAdVideoWithAdBreak$10, kTVAdManager$prepareAdVideoWithAdBreak$20);
            return;
        }
        this.onEmptyAdVideo();
    }

    public static void prepareAdVideoWithAdBreak$default(KTVAdManager kTVAdManager0, AdBreak adBreak0, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0L;
        }
        kTVAdManager0.prepareAdVideoWithAdBreak(adBreak0, v);
    }

    private final void prepareAdVideoWithVast(VastModel vastModel0) {
        if(!A.areEqual(this.currentVastModel, vastModel0)) {
            this.currentVastModel = vastModel0;
        }
        while(!vastModel0.getVastAdModels().isEmpty()) {
            VastAdModel vastAdModel0 = (VastAdModel)vastModel0.getVastAdModels().remove(0);
            String s = null;
            Creative creative0 = null;
            CreativeExtension creativeExtension0 = null;
            while(!vastAdModel0.getCreatives().isEmpty()) {
                creative0 = (Creative)vastAdModel0.getCreatives().remove(0);
                while(!creative0.getCreativeExtensions().isEmpty()) {
                    creativeExtension0 = (CreativeExtension)creative0.getCreativeExtensions().remove(0);
                    this.listener.onChangedSMRAdBanner(creativeExtension0.getSmrAdBanner());
                }
            }
            if(creative0 != null) {
                Linear linear0 = creative0.getLinear();
                if(linear0 != null) {
                    s = linear0.getDuration();
                }
            }
            this.currentAdDuration = s;
            this.notifyAdControllerViewData(this.currentAdCount, creative0, creativeExtension0);
            this.tracker.setVastModel(vastAdModel0, creative0, creativeExtension0);
            if(creative0 != null) {
                Linear linear1 = creative0.getLinear();
                if(linear1 != null) {
                    List list0 = linear1.getMediaFiles();
                    if(list0 != null) {
                        String s1 = new VastMediaFilePicker(this.deviceWidth, this.deviceHeight).pickMediaFileUrl(list0);
                        if(s1 != null) {
                            this.onClearContentRunningTime();
                            this.listener.onStartAdVideo(s1);
                            return;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
            }
        }
        this.onEmptyAdVideo();
    }

    public final void requestVmapUrl(String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "requestUrl");
        A.checkNotNullParameter(s1, "requestBody");
        A.checkNotNullParameter(s2, "adid");
        this.clear();
        this.currentAdStep = 0;
        Map map0 = this.createVmapRequestHeaderData(s2, z);
        com.kakao.tv.ad.KTVAdManager.requestVmapUrl.1 kTVAdManager$requestVmapUrl$10 = new l() {
            {
                KTVAdManager.this = kTVAdManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((VMapModel)object0));
                return L.INSTANCE;
            }

            public final void invoke(VMapModel vMapModel0) {
                A.checkNotNullParameter(vMapModel0, "it");
                KTVAdManager.this.currentVmapModel = vMapModel0;
                for(Object object0: vMapModel0.getMidRollList()) {
                    KTVAdManager.this.midRollTimeoffsets.add(((AdBreak)object0).getTimeOffset());
                }
                KTVAdManager.this.listener.onMidRollTimeoffsets(KTVAdManager.this.midRollTimeoffsets);
                KTVAdManager.this.startNextAdVideoOrContentsVideo();
            }
        };
        com.kakao.tv.ad.KTVAdManager.requestVmapUrl.2 kTVAdManager$requestVmapUrl$20 = new l() {
            {
                KTVAdManager.this = kTVAdManager0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((KTVAdException)object0));
                return L.INSTANCE;
            }

            public final void invoke(KTVAdException kTVAdException0) {
                A.checkNotNullParameter(kTVAdException0, "it");
                if(!KTVAdManager.this.listener.onInterceptException(kTVAdException0)) {
                    KTVAdManager.this.onEmptyAdVideo();
                }
            }
        };
        this.provider.loadVmap(s, map0, s1, kTVAdManager$requestVmapUrl$10, kTVAdManager$requestVmapUrl$20);
    }

    public final void requestVmapXml(String s) {
        A.checkNotNullParameter(s, "vmalXml");
        this.clear();
        this.currentAdStep = 0;
        VMapParser vMapParser0 = new VMapParser(s);
        try {
            this.currentVmapModel = vMapParser0.parse();
            this.startNextAdVideoOrContentsVideo();
        }
        catch(KTVAdException kTVAdException0) {
            if(!this.listener.onInterceptException(kTVAdException0)) {
                this.onEmptyAdVideo();
            }
        }
        catch(Exception exception0) {
            AdLog.e(exception0);
        }
    }

    public final void setCurrentContentSeeking(long v, long v1) {
        if(v1 < v) {
            return;
        }
        VMapModel vMapModel0 = this.currentVmapModel;
        if(vMapModel0 != null) {
            this.oldContentPositionMs = this.currentContentPositionMs;
            this.currentContentPositionMs = v;
            KotlinUtilsKt.closest$default(vMapModel0.getMidRollList(), ((int)v) / 1000, 0, new l(((int)v) / 1000, vMapModel0) {
                final int $currentPositionSec;
                final VMapModel $vmapModel;

                {
                    KTVAdManager.this = kTVAdManager0;
                    this.$currentPositionSec = v;
                    this.$vmapModel = vMapModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((String)object0));
                    return L.INSTANCE;
                }

                public final void invoke(String s) {
                    A.checkNotNullParameter(s, "timeStamp");
                    if(KotlinUtilsKt.toSeconds(s) <= this.$currentPositionSec && !KTVAdManager.this.markedMidrolls.contains(s)) {
                        Object object0 = null;
                        for(Object object1: this.$vmapModel.getMidRollList()) {
                            if(A.areEqual(((AdBreak)object1).getTimeOffset(), s)) {
                                object0 = object1;
                                break;
                            }
                        }
                        if(((AdBreak)object0) != null) {
                            KTVAdManager.this.prepareAdVideoWithAdBreak(((AdBreak)object0), KTVAdManager.this.oldContentPositionMs);
                            return;
                        }
                        KTVAdManager.this.onEmptyAdVideo();
                    }
                }
            }, null, 8, null);
        }
    }

    public final void setCurrentContentSeekingFromUser() {
        this.currentContentSeekingFromUser = true;
    }

    public final void skipAdVideoOnError() {
        this.startNextAdVideoOrContentsVideo();
    }

    private final void startNextAdVideoOrContentsVideo() {
        VMapModel vMapModel0 = this.currentVmapModel;
        if(vMapModel0 == null) {
            this.onEmptyAdVideo();
            return;
        }
        VastModel vastModel0 = this.currentVastModel;
        if(vastModel0 != null) {
            this.prepareAdVideoWithVast(vastModel0);
            return;
        }
        Object object0 = null;
        switch(this.currentAdStep) {
            case 0: {
                AdBreak adBreak0 = vMapModel0.getPreRoll();
                vMapModel0.setPreRoll(null);
                if(adBreak0 != null) {
                    KTVAdManager.prepareAdVideoWithAdBreak$default(this, adBreak0, 0L, 2, null);
                    return;
                }
                this.onEmptyAdVideo();
                return;
            }
            case 1: {
                Object object1 = null;
                for(Object object2: vMapModel0.getExtensions()) {
                    if(A.areEqual(((Extension)object2).getType(), this.adType)) {
                        object1 = object2;
                        break;
                    }
                }
                if(((Extension)object1) != null) {
                    vMapModel0.getExtensions().remove(((Extension)object1));
                    AdBreak adBreak1 = ((Extension)object1).getAdBreak();
                    if(adBreak1 == null) {
                        this.onEmptyAdVideo();
                    }
                    else {
                        KTVAdManager.prepareAdVideoWithAdBreak$default(this, adBreak1, 0L, 2, null);
                    }
                }
                long v = this.currentContentPositionMs;
                if(this.currentContentSeekingFromUser) {
                    this.currentContentSeekingFromUser = false;
                    KotlinUtilsKt.closest$default(vMapModel0.getMidRollList(), ((int)v) / 1000, 0, new l(((int)v) / 1000, vMapModel0) {
                        final int $currentPositionSec;
                        final VMapModel $vmapModel;

                        {
                            KTVAdManager.this = kTVAdManager0;
                            this.$currentPositionSec = v;
                            this.$vmapModel = vMapModel0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((String)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(String s) {
                            A.checkNotNullParameter(s, "timeStamp");
                            if(KotlinUtilsKt.toSeconds(s) <= this.$currentPositionSec && !KTVAdManager.this.markedMidrolls.contains(s)) {
                                Object object0 = null;
                                for(Object object1: this.$vmapModel.getMidRollList()) {
                                    if(A.areEqual(((AdBreak)object1).getTimeOffset(), s)) {
                                        object0 = object1;
                                        break;
                                    }
                                }
                                if(((AdBreak)object0) != null) {
                                    KTVAdManager.this.prepareAdVideoWithAdBreak(((AdBreak)object0), KTVAdManager.this.oldContentPositionMs);
                                    return;
                                }
                                KTVAdManager.this.onEmptyAdVideo();
                            }
                        }
                    }, null, 8, null);
                    return;
                }
                String s = KotlinUtilsKt.toTimeFormat(v);
                if(!this.markedMidrolls.contains(s)) {
                    for(Object object3: vMapModel0.getMidRollList()) {
                        if(KotlinUtilsKt.toSeconds(((AdBreak)object3).getTimeOffset()) == ((int)v) / 1000) {
                            object0 = object3;
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                    if(((AdBreak)object0) != null) {
                        KTVAdManager.prepareAdVideoWithAdBreak$default(this, ((AdBreak)object0), 0L, 2, null);
                        return;
                    }
                    this.onEmptyAdVideo();
                    return;
                }
                return;
            }
            case 2: {
                AdBreak adBreak2 = vMapModel0.getPostRoll();
                vMapModel0.setPostRoll(null);
                if(adBreak2 != null) {
                    KTVAdManager.prepareAdVideoWithAdBreak$default(this, adBreak2, 0L, 2, null);
                    return;
                }
                this.onEmptyAdVideo();
            }
        }
    }
}

