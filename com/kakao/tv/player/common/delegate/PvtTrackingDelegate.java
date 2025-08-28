package com.kakao.tv.player.common.delegate;

import B.e;
import android.content.Context;
import android.content.res.Resources;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.katz.KatzPvtEvent.Name;
import com.kakao.tv.common.model.katz.KatzPvtEvent.Type;
import com.kakao.tv.common.model.katz.KatzPvtEvent;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.common.Size;
import com.kakao.tv.player.network.url.UrlBuilder.Builder;
import com.kakao.tv.player.network.url.UrlBuilder;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.NetworkUtils;
import com.kakao.tv.player.utils.PlayerLog;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlinx.coroutines.N0;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\b\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0007\u0010\bJG\u0010\u0014\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000E2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\tH\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0019\u001A\u00020\u00182\u0006\u0010\n\u001A\u00020\t2\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0017\u001A\u00020\tH\u0002\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u001D\u0010\u001E\u001A\u00020\u00062\u000E\u0010\u001D\u001A\n\u0012\u0004\u0012\u00020\u001C\u0018\u00010\u001B\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\r\u0010 \u001A\u00020\u0006\u00A2\u0006\u0004\b \u0010\u0003J\r\u0010!\u001A\u00020\u0006\u00A2\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001A\u00020\u0006\u00A2\u0006\u0004\b\"\u0010\u0003JE\u0010&\u001A\u00020\u00062\u0006\u0010$\u001A\u00020#2\u0006\u0010%\u001A\u00020#2\u0006\u0010\r\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000E2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\t\u00A2\u0006\u0004\b&\u0010\'J\u0015\u0010*\u001A\u00020\u00062\u0006\u0010)\u001A\u00020(\u00A2\u0006\u0004\b*\u0010+R&\u0010.\u001A\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001C0-0,8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010$\u001A\u00020#8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b$\u00100R\u0014\u00103\u001A\u00020\t8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b1\u00102\u00A8\u00065"}, d2 = {"Lcom/kakao/tv/player/common/delegate/PvtTrackingDelegate;", "", "<init>", "()V", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;", "pvtName", "Lkotlin/L;", "defaultSendLogging", "(Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;)V", "", "url", "", "isWithAdId", "isMute", "Lcom/kakao/tv/player/common/Size;", "playerViewSize", "surfaceSize", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "currentSection", "sendInterval", "(Ljava/lang/String;ZZLcom/kakao/tv/player/common/Size;Lcom/kakao/tv/player/common/Size;Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;Ljava/lang/String;)V", "adid", "prefix", "Lkotlinx/coroutines/N0;", "track", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/N0;", "", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent;", "pvtEvents", "setPvtEvents", "(Ljava/util/List;)V", "impression", "start", "complete", "", "runningTime", "playPositionSec", "playing", "(IIZLcom/kakao/tv/player/common/Size;Lcom/kakao/tv/player/common/Size;Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;Ljava/lang/String;)V", "", "runningTimeMillis", "endPlaying", "(J)V", "", "", "pvtEventMap", "Ljava/util/Map;", "I", "getAdId", "()Ljava/lang/String;", "adId", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PvtTrackingDelegate {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/common/delegate/PvtTrackingDelegate$Companion;", "", "()V", "PVT_REPLACEMENT_CONNECTION_TYPE", "", "PVT_REPLACEMENT_CURRENT_TIME", "PVT_REPLACEMENT_END_TYPE", "PVT_REPLACEMENT_PLAY_TIME", "TAG", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String PVT_REPLACEMENT_CONNECTION_TYPE = "[[connt]]";
    private static final String PVT_REPLACEMENT_CURRENT_TIME = "[[curt]]";
    private static final String PVT_REPLACEMENT_END_TYPE = "[[endType]]";
    private static final String PVT_REPLACEMENT_PLAY_TIME = "[[playTime]]";
    private static final String TAG = "PVTTrackingDelegator";
    private final Map pvtEventMap;
    private int runningTime;

    static {
        PvtTrackingDelegate.Companion = new Companion(null);
    }

    public PvtTrackingDelegate() {
        super();
        this.pvtEventMap = new EnumMap(Name.class);
    }

    public final void complete() {
        this.defaultSendLogging(Name.COMPLETE);
    }

    private final void defaultSendLogging(Name katzPvtEvent$Name0) {
        List list0 = (List)this.pvtEventMap.get(katzPvtEvent$Name0);
        if(list0 != null && !list0.isEmpty()) {
            PlayerLog.i(("[PVT]: " + katzPvtEvent$Name0 + " call " + list0.size() + " urls"), new Object[0]);
            for(Object object0: list0) {
                String s = ((KatzPvtEvent)object0).getUrl();
                Context context0 = KakaoTVSDK.getApplicationContext();
                this.track(N.replace$default(s, "[[connt]]", NetworkUtils.Companion.getConnectionType(context0), false, 4, null), (((KatzPvtEvent)object0).getWithAdId() ? this.getAdId() : null), String.valueOf(((KatzPvtEvent)object0).getName()));
            }
            list0.clear();
            this.pvtEventMap.remove(katzPvtEvent$Name0);
            return;
        }
        PlayerLog.i(("[PVT]: No events(" + katzPvtEvent$Name0 + ')'), new Object[]{"PVTTrackingDelegator"});
    }

    public final void endPlaying(long v) {
        Name katzPvtEvent$Name0 = Name.END;
        List list0 = (List)this.pvtEventMap.get(katzPvtEvent$Name0);
        if(list0 != null && !list0.isEmpty()) {
            PlayerLog.i(("[PVT]: " + katzPvtEvent$Name0 + " call " + list0.size() + " urls"), new Object[0]);
            for(Object object0: list0) {
                String s = N.replace$default(((KatzPvtEvent)object0).getUrl(), "[[playTime]]", String.valueOf(v / 1000L), false, 4, null);
                Context context0 = KakaoTVSDK.getApplicationContext();
                this.track(N.replace$default(s, "[[connt]]", NetworkUtils.Companion.getConnectionType(context0), false, 4, null), (((KatzPvtEvent)object0).getWithAdId() ? this.getAdId() : null), String.valueOf(((KatzPvtEvent)object0).getName()));
            }
            list0.clear();
            this.pvtEventMap.remove(Name.END);
            return;
        }
        PlayerLog.i(("[PVT]: No events(" + katzPvtEvent$Name0 + ')'), new Object[]{"PVTTrackingDelegator"});
    }

    private final String getAdId() {
        return KakaoTVSDK.getAdId$kakaotv_player_release();
    }

    public final void impression() {
        this.defaultSendLogging(Name.IMPRESSION);
    }

    public final void playing(int v, int v1, boolean z, Size size0, Size size1, ScreenMode kakaoTVEnums$ScreenMode0, String s) {
        A.checkNotNullParameter(size0, "playerViewSize");
        A.checkNotNullParameter(size1, "surfaceSize");
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "screenMode");
        A.checkNotNullParameter(s, "currentSection");
        Name katzPvtEvent$Name0 = Name.PLAYING;
        if(this.pvtEventMap.containsKey(katzPvtEvent$Name0) && v != 0 && this.runningTime != v) {
            this.runningTime = v;
            List list0 = (List)this.pvtEventMap.get(katzPvtEvent$Name0);
            if(list0 != null) {
                Iterator iterator0 = list0.iterator();
                if(iterator0 != null) {
                    while(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        KatzPvtEvent katzPvtEvent0 = (KatzPvtEvent)object0;
                        String s1 = katzPvtEvent0.getUrl();
                        if(s1.length() > 0) {
                            String s2 = N.replace$default(s1, "[[curt]]", String.valueOf(v1), false, 4, null);
                            Context context0 = KakaoTVSDK.getApplicationContext();
                            s1 = N.replace$default(s2, "[[connt]]", NetworkUtils.Companion.getConnectionType(context0), false, 4, null);
                        }
                        Type katzPvtEvent$Type0 = katzPvtEvent0.getType();
                        if(katzPvtEvent$Type0 != null) {
                            String s3 = null;
                            int v2 = PvtTrackingDelegate.WhenMappings.$EnumSwitchMapping$0[katzPvtEvent$Type0.ordinal()];
                            if(v2 != 1) {
                                switch(v2) {
                                    case 2: {
                                        if(v < katzPvtEvent0.getTime()) {
                                            break;
                                        }
                                        if(katzPvtEvent0.getWithAdId()) {
                                            s3 = this.getAdId();
                                        }
                                        this.track(s1, s3, String.valueOf(katzPvtEvent0.getType()));
                                        StringBuilder stringBuilder0 = new StringBuilder("[PVT]: ");
                                        stringBuilder0.append(Name.PLAYING);
                                        stringBuilder0.append(", ");
                                        stringBuilder0.append(Type.RUNNING_TIME);
                                        stringBuilder0.append(", runningTime(");
                                        stringBuilder0.append(v);
                                        stringBuilder0.append("), playPositionSec(");
                                        PlayerLog.i(e.r(stringBuilder0, v1, ')'), new Object[0]);
                                        iterator0.remove();
                                        break;
                                    }
                                    case 3: {
                                        if(v1 < katzPvtEvent0.getTime()) {
                                            break;
                                        }
                                        if(katzPvtEvent0.getWithAdId()) {
                                            s3 = this.getAdId();
                                        }
                                        this.track(s1, s3, String.valueOf(katzPvtEvent0.getType()));
                                        StringBuilder stringBuilder1 = new StringBuilder("[PVT]: ");
                                        stringBuilder1.append(Name.PLAYING);
                                        stringBuilder1.append(", ");
                                        stringBuilder1.append(Type.OFFSET);
                                        stringBuilder1.append(", runningTime(");
                                        stringBuilder1.append(v);
                                        stringBuilder1.append("), playPositionSec(");
                                        PlayerLog.i(e.r(stringBuilder1, v1, ')'), new Object[0]);
                                        iterator0.remove();
                                    }
                                }
                            }
                            else if(v % katzPvtEvent0.getTime() == 0) {
                                this.sendInterval(s1, katzPvtEvent0.getWithAdId(), z, size0, size1, kakaoTVEnums$ScreenMode0, s);
                            }
                        }
                    }
                }
            }
        }
    }

    private final void sendInterval(String s, boolean z, boolean z1, Size size0, Size size1, ScreenMode kakaoTVEnums$ScreenMode0, String s1) {
        String s2;
        Resources resources0 = KakaoTVSDK.getApplicationContext().getResources();
        A.checkNotNullExpressionValue(resources0, "KakaoTVSDK.applicationContext.resources");
        float f = resources0.getDisplayMetrics().density;
        Builder urlBuilder$Builder0 = UrlBuilder.Companion.builder().host(s).query("mu", (z1 ? "t" : "f")).query("plwd", ((float)(((float)size0.getWidth()) / f))).query("plhd", ((float)(((float)size0.getHeight()) / f))).query("vrw", size1.getWidth()).query("vrh", size1.getHeight());
        switch(PvtTrackingDelegate.WhenMappings.$EnumSwitchMapping$1[kakaoTVEnums$ScreenMode0.ordinal()]) {
            case 1: {
                s2 = "floating";
                break;
            }
            case 2: {
                s2 = "normal";
                break;
            }
            case 3: {
                s2 = "full";
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        String s3 = urlBuilder$Builder0.query("plvt", s2).query("csec", s1).build().toUriString();
        this.track(s3, (z ? this.getAdId() : null), Type.INTERVAL.toString());
        PlayerLog.i(("[PVT]: " + Name.PLAYING + ", " + Type.INTERVAL + " - " + s3), new Object[0]);
    }

    public final void setPvtEvents(List list0) {
        this.pvtEventMap.clear();
        this.runningTime = 0;
        if(list0 != null) {
            for(Object object0: list0) {
                KatzPvtEvent katzPvtEvent0 = (KatzPvtEvent)object0;
                Name katzPvtEvent$Name0 = katzPvtEvent0.getName();
                if(katzPvtEvent$Name0 != null) {
                    List list1 = (List)this.pvtEventMap.get(katzPvtEvent$Name0);
                    if(list1 == null) {
                        list1 = new ArrayList();
                    }
                    list1.add(katzPvtEvent0);
                    this.pvtEventMap.put(katzPvtEvent$Name0, list1);
                }
            }
        }
    }

    public final void start() {
        Name katzPvtEvent$Name0 = Name.START;
        List list0 = (List)this.pvtEventMap.get(katzPvtEvent$Name0);
        if(list0 != null && !list0.isEmpty()) {
            PlayerLog.i(("[PVT]: " + katzPvtEvent$Name0 + " call " + list0.size() + " urls"), new Object[0]);
            for(Object object0: list0) {
                this.track(UrlBuilder.Companion.builder().host(((KatzPvtEvent)object0).getUrl()).query("drw", AndroidUtils.getScreenWidth(KakaoTVSDK.getApplicationContext())).query("drh", AndroidUtils.getScreenHeight(KakaoTVSDK.getApplicationContext())).build().toUriString(), (((KatzPvtEvent)object0).getWithAdId() ? this.getAdId() : null), String.valueOf(((KatzPvtEvent)object0).getName()));
            }
            list0.clear();
            this.pvtEventMap.remove(Name.START);
            return;
        }
        PlayerLog.i(("[PVT]: No events(" + katzPvtEvent$Name0 + ')'), new Object[]{"PVTTrackingDelegator"});
    }

    private final N0 track(String s, String s1, String s2) {
        PVT trackingEvent$PVT0 = new PVT(s, s1, s2);
        return Tracker.INSTANCE.send(trackingEvent$PVT0);
    }

    public static N0 track$default(PvtTrackingDelegate pvtTrackingDelegate0, String s, String s1, String s2, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = "";
        }
        return pvtTrackingDelegate0.track(s, s1, s2);
    }
}

