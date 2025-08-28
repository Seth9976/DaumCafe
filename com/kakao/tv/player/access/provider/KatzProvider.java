package com.kakao.tv.player.access.provider;

import U7.l;
import U7.p;
import android.content.Context;
import com.kakao.tv.common.model.ContentType;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.common.model.katz.KatzAction;
import com.kakao.tv.common.model.katz.KatzPlay;
import com.kakao.tv.common.model.katz.KatzReady;
import com.kakao.tv.common.model.katz.KatzReadyNPlay;
import com.kakao.tv.common.model.katz.KatzVideoLocation;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.access.HttpProvider;
import com.kakao.tv.player.access.NewBaseProvider;
import com.kakao.tv.player.access.WithCookie;
import com.kakao.tv.player.cookie.KTVCookieManager;
import com.kakao.tv.player.models.VideoRequest;
import com.kakao.tv.player.models.enums.VideoType;
import com.kakao.tv.player.models.klimt.ClipLinkResult;
import com.kakao.tv.player.models.klimt.LiveLinkResult;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.network.request.http.ApplicationInfo;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.network.url.UrlBuilder.Builder;
import com.kakao.tv.player.network.url.UrlBuilder;
import com.kakao.tv.player.utils.GsonFactory;
import com.kakao.tv.player.utils.NetworkUtils;
import com.kakao.tv.player.utils.PlayerLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@Metadata(d1 = {"\u0000\u009C\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 C2\u00020\u0001:\u0001CB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001A\u00020\t2\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\n\u0010\u000BJ%\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r2\b\u0010\f\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0019\u0010\u0013\u001A\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0019\u001A\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0006\b\u0000\u0010\u0015\u0018\u00012\u0006\u0010\u0017\u001A\u00020\u0016H\u0082\b\u00A2\u0006\u0004\b\u0019\u0010\u001AJi\u0010#\u001A\u00020\u001F2\u0006\u0010\u001C\u001A\u00020\u001B2\b\u0010\f\u001A\u0004\u0018\u00010\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u001E\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b#\u0010$J\u0081\u0001\u0010)\u001A\u00020\u001F2\u0006\u0010\u001C\u001A\u00020\u001B2\b\u0010\f\u001A\u0004\u0018\u00010\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010&\u001A\u00020%2\b\u0010\'\u001A\u0004\u0018\u00010\u00042\u0018\u0010 \u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0018\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b)\u0010*Jw\u0010,\u001A\u00020\u001F2\u0006\u0010\u001C\u001A\u00020\u001B2\b\u0010\f\u001A\u0004\u0018\u00010\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010&\u001A\u00020%2\u0018\u0010 \u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u0018\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b,\u0010-JG\u00100\u001A\u00020\u001F2\u0006\u0010.\u001A\u00020\u00042\b\u0010\f\u001A\u0004\u0018\u00010\u00042\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b0\u00101JG\u00103\u001A\u00020\u001F2\u0006\u0010.\u001A\u00020\u00042\b\u0010\f\u001A\u0004\u0018\u00010\u00042\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b3\u00101JG\u00106\u001A\u00020\u001F2\u0006\u00104\u001A\u00020\u00042\b\u0010\f\u001A\u0004\u0018\u00010\u00042\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b6\u00101Jg\u0010<\u001A\u00020\u001F2\u0006\u00107\u001A\u00020\u00042\u0006\u00109\u001A\u0002082\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\'\u001A\u00020\u00042\b\u0010:\u001A\u0004\u0018\u00010\u00042\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u001F0\u001D2\u0012\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001F0\u001D\u00A2\u0006\u0004\b<\u0010=R\u0014\u0010@\u001A\u00020\u00048BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b>\u0010?R\u0014\u0010B\u001A\u00020\u00048TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\bA\u0010?\u00A8\u0006D"}, d2 = {"Lcom/kakao/tv/player/access/provider/KatzProvider;", "Lcom/kakao/tv/player/access/NewBaseProvider;", "<init>", "()V", "", "uuid", "service", "section", "section2", "Lcom/kakao/tv/player/network/url/UrlBuilder$Builder;", "defaultBuilder", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/tv/player/network/url/UrlBuilder$Builder;", "authToken", "", "createHeaderData", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/kakao/tv/player/models/enums/VideoType;", "type", "Lcom/kakao/tv/common/model/ContentType;", "getContentType", "(Lcom/kakao/tv/player/models/enums/VideoType;)Lcom/kakao/tv/common/model/ContentType;", "T", "Lcom/kakao/tv/player/network/request/base/Response;", "response", "Lcom/kakao/tv/player/access/WithCookie;", "withCookieTransfer", "(Lcom/kakao/tv/player/network/request/base/Response;)Lcom/kakao/tv/player/access/WithCookie;", "Lcom/kakao/tv/player/models/VideoRequest;", "videoRequest", "Lkotlin/Function1;", "Lcom/kakao/tv/common/model/katz/KatzReady;", "Lkotlin/L;", "onSuccess", "", "onFail", "requestReady", "(Lcom/kakao/tv/player/models/VideoRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LU7/l;LU7/l;)V", "", "startPosition", "tid", "Lcom/kakao/tv/common/model/katz/KatzPlay;", "requestPlay", "(Lcom/kakao/tv/player/models/VideoRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;LU7/l;LU7/l;)V", "Lcom/kakao/tv/common/model/katz/KatzReadyNPlay;", "requestReadyNPlay", "(Lcom/kakao/tv/player/models/VideoRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILU7/l;LU7/l;)V", "metaUrl", "Lcom/kakao/tv/player/models/klimt/ClipLinkResult;", "requestClipMetadata", "(Ljava/lang/String;Ljava/lang/String;LU7/l;LU7/l;)V", "Lcom/kakao/tv/player/models/klimt/LiveLinkResult;", "requestLiveMetadata", "url", "Lcom/kakao/tv/common/model/katz/KatzAction;", "requestActionData", "clipLinkId", "Lcom/kakao/tv/common/model/VideoProfile;", "profile", "token", "Lcom/kakao/tv/common/model/katz/KatzVideoLocation;", "requestClipVideoLocation", "(Ljava/lang/String;Lcom/kakao/tv/common/model/VideoProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LU7/l;LU7/l;)V", "getConnectionType", "()Ljava/lang/String;", "connectionType", "getHostName", "hostName", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KatzProvider extends NewBaseProvider {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/access/provider/KatzProvider$Companion;", "", "()V", "DRM_WIDEVINE", "", "PATH_KATZ", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String DRM_WIDEVINE = "widevine";
    private static final String PATH_KATZ = "/katz/v3";

    static {
        KatzProvider.Companion = new Companion(null);
    }

    public KatzProvider() {
        super();
    }

    public static final WithCookie access$withCookieTransfer(KatzProvider katzProvider0, Response response0) {
        return katzProvider0.withCookieTransfer(response0);
    }

    private final Map createHeaderData(String s) {
        Map map0 = new HashMap();
        ((HashMap)map0).put("from", ApplicationInfo.INSTANCE.getFrom());
        if(s != null && s.length() != 0) {
            ((HashMap)map0).put("Authorization", s);
        }
        ((HashMap)map0).put("Logger-Type", "kakaotv/http");
        KTVCookieManager.INSTANCE.putCookie(((HashMap)map0));
        return map0;
    }

    private final Builder defaultBuilder(String s, String s1, String s2, String s3) {
        return new Builder().host(this.getHostName()).query("player", "monet_android").query("dteType", "ANDROID").query("playerVersion", "3.4.1").query("appVersion", ApplicationInfo.INSTANCE.getAppVersion()).query("uuid", s).query("service", s1).query("section", s2).query("section2", s3);
    }

    private final String getConnectionType() {
        Context context0 = KakaoTVSDK.getApplicationContext();
        return NetworkUtils.Companion.getConnectionType(context0);
    }

    private final ContentType getContentType(VideoType videoType0) {
        switch(KatzProvider.WhenMappings.$EnumSwitchMapping$3[videoType0.ordinal()]) {
            case 1: {
                return ContentType.MP4;
            }
            case 2: {
                return KakaoTVSDK.INSTANCE.isAvailableContentType$kakaotv_player_release(ContentType.NPP) ? ContentType.NPP : ContentType.HLS;
            }
            case 3: {
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // com.kakao.tv.player.access.NewBaseProvider
    public String getHostName() {
        return KakaoTVSDK.getConfig().getPhaseData().getKatzHost();
    }

    public final void requestActionData(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s2 = UrlBuilder.Companion.builder().host(s).build().toUriString();
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s2).headers(this.createHeaderData(s1)).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1.1 katzProvider$requestActionData$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), KatzAction.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1.this = katzProvider$requestActionData$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestActionData..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestActionData$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void requestClipMetadata(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "metaUrl");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s2 = UrlBuilder.Companion.builder().host(s).query("fields", "fbId,channel,id,plusFriendProfile,channelSkinData,hasPlusFriend,friendChannel,clip,thumbnailUrl,coverThumbnailUrl,seekUrl,status,duration,ageLimit,playCount,commentCount,wasLive,isVertical,videoOutputList,rating").build().toUriString();
        PlayerLog.i(("[Katz]requestClipMetadata=" + s2), new Object[0]);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s2).headers(this.createHeaderData(s1)).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1.1 katzProvider$requestClipMetadata$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), ClipLinkResult.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1.this = katzProvider$requestClipMetadata$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestClipMetadata..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestClipMetadata$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void requestClipVideoLocation(String s, VideoProfile videoProfile0, String s1, String s2, String s3, String s4, l l0, l l1) {
        A.checkNotNullParameter(s, "clipLinkId");
        A.checkNotNullParameter(videoProfile0, "profile");
        A.checkNotNullParameter(s1, "service");
        A.checkNotNullParameter(s2, "section");
        A.checkNotNullParameter(s3, "tid");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s5 = UrlBuilder.Companion.builder().host(this.getHostName()).path("/katz/v3/app/cliplink/" + s + "/videoLocation").query("profile", videoProfile0).query("service", s1).query("section", s2).query("player", "monet_android").query("contentType", ContentType.MP4).query("tid", s3).build().toUriString();
        if(s4 == null) {
            s4 = "";
        }
        Map map0 = this.createHeaderData(s4);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s5).headers(map0).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1.1 katzProvider$requestClipVideoLocation$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), KatzVideoLocation.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1.this = katzProvider$requestClipVideoLocation$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestClipVideoLocation..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestClipVideoLocation$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void requestLiveMetadata(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "metaUrl");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        String s2 = UrlBuilder.Companion.builder().host(s).query("fields", "fbId,channel,id,plusFriendProfile,channelSkinData,hasPlusFriend,friendChannel,live,thumbnailUrl,coverThumbnailUrl,liveType,status,ageLimit,coverThumbnailUrl,ccuCount,needPassword,liveProfileList,liveAdditionalData,rating").build().toUriString();
        PlayerLog.i(("[Katz]requestLiveMetadata=" + s2), new Object[0]);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s2).headers(this.createHeaderData(s1)).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1.1 katzProvider$requestLiveMetadata$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), LiveLinkResult.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1.this = katzProvider$requestLiveMetadata$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestLiveMetadata..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestLiveMetadata$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void requestPlay(VideoRequest videoRequest0, String s, String s1, String s2, String s3, String s4, int v, String s5, l l0, l l1) {
        String s6;
        A.checkNotNullParameter(videoRequest0, "videoRequest");
        A.checkNotNullParameter(s2, "service");
        A.checkNotNullParameter(s3, "section");
        A.checkNotNullParameter(s4, "section2");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        switch(KatzProvider.WhenMappings.$EnumSwitchMapping$1[videoRequest0.getType().ordinal()]) {
            case 1: {
                s6 = "/katz/v3/app/cliplink/{LINK_ID}/play";
                break;
            }
            case 2: {
                s6 = "/katz/v3/app/livelink/{LINK_ID}/play";
                break;
            }
            default: {
                throw new Exception("Invalid video type. videoRequest=" + videoRequest0);
            }
        }
        ContentType contentType0 = this.getContentType(videoRequest0.getType());
        String s7 = this.defaultBuilder(s1, s2, s3, s4).path(s6).pathVariable("LINK_ID", videoRequest0.getLinkId()).query("profile", (videoRequest0.getVideoProfile() == null ? VideoProfile.Companion.getDEFAULT() : videoRequest0.getVideoProfile())).query("contentType", contentType0).query("referer", videoRequest0.getReferer()).query("connectionType", this.getConnectionType()).query("autoPlay", Boolean.valueOf(videoRequest0.getAutoPlay())).query("continuousPlay", Boolean.valueOf(videoRequest0.getContinuousPlay())).query("startPosition", v).query("tid", s5).query("drmType", "widevine").build().toUriString();
        PlayerLog.i(("[Katz]requestPlay=" + s7), new Object[0]);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s7).headers(this.createHeaderData(s)).build(), l0, l1, null, this) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;
            final KatzProvider receiver$0$inlined;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                this.receiver$0$inlined = katzProvider0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0, this.receiver$0$inlined);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1.1 katzProvider$requestPlay$$inlined$execute$1$10 = new p(new WithCookie(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), KatzPlay.class), response0.getCookie()), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1.this = katzProvider$requestPlay$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestPlay..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestPlay$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void requestReady(VideoRequest videoRequest0, String s, String s1, String s2, String s3, String s4, l l0, l l1) {
        String s5;
        A.checkNotNullParameter(videoRequest0, "videoRequest");
        A.checkNotNullParameter(s2, "service");
        A.checkNotNullParameter(s3, "section");
        A.checkNotNullParameter(s4, "section2");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        switch(KatzProvider.WhenMappings.$EnumSwitchMapping$0[videoRequest0.getType().ordinal()]) {
            case 1: {
                s5 = "/katz/v3/app/cliplink/{LINK_ID}/ready";
                break;
            }
            case 2: {
                s5 = "/katz/v3/app/livelink/{LINK_ID}/ready";
                break;
            }
            default: {
                throw new Exception("Invalid video type. videoRequest=" + videoRequest0);
            }
        }
        String s6 = this.defaultBuilder(s1, s2, s3, s4).path(s5).pathVariable("LINK_ID", videoRequest0.getLinkId()).query("fbId", videoRequest0.getFbId()).query("referer", videoRequest0.getReferer()).query("connectionType", this.getConnectionType()).query("autoPlay", Boolean.FALSE).query("continuousPlay", Boolean.FALSE).build().toUriString();
        PlayerLog.i(("[Katz]requestReady=" + s6), new Object[0]);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s6).headers(this.createHeaderData(s)).build(), l0, l1, null) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1.1 katzProvider$requestReady$$inlined$execute$1$10 = new p(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), KatzReady.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1.this = katzProvider$requestReady$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestReady..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestReady$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void requestReadyNPlay(VideoRequest videoRequest0, String s, String s1, String s2, String s3, String s4, int v, l l0, l l1) {
        String s5;
        A.checkNotNullParameter(videoRequest0, "videoRequest");
        A.checkNotNullParameter(s2, "service");
        A.checkNotNullParameter(s3, "section");
        A.checkNotNullParameter(s4, "section2");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        switch(KatzProvider.WhenMappings.$EnumSwitchMapping$2[videoRequest0.getType().ordinal()]) {
            case 1: {
                s5 = "/katz/v3/app/cliplink/{LINK_ID}/readyNplay";
                break;
            }
            case 2: {
                s5 = "/katz/v3/app/livelink/{LINK_ID}/readyNplay";
                break;
            }
            default: {
                throw new Exception("Invalid video type. videoRequest=" + videoRequest0);
            }
        }
        ContentType contentType0 = this.getContentType(videoRequest0.getType());
        String s6 = this.defaultBuilder(s1, s2, s3, s4).path(s5).pathVariable("LINK_ID", videoRequest0.getLinkId()).query("profile", (videoRequest0.getVideoProfile() == null ? VideoProfile.Companion.getDEFAULT() : videoRequest0.getVideoProfile())).query("contentType", contentType0).query("referer", videoRequest0.getReferer()).query("connectionType", this.getConnectionType()).query("autoPlay", Boolean.valueOf(videoRequest0.getAutoPlay())).query("continuousPlay", Boolean.valueOf(videoRequest0.getContinuousPlay())).query("startPosition", v).query("fbId", videoRequest0.getFbId()).query("drmType", "widevine").build().toUriString();
        PlayerLog.i(("[Katz]requestReadyNPlay=" + s6), new Object[0]);
        kotlinx.coroutines.l.launch$default(this, null, null, new p(HttpRequest.Companion.builder(s6).headers(this.createHeaderData(s)).build(), l0, l1, null, this) {
            final l $onFailure;
            final l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;
            final KatzProvider receiver$0$inlined;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                this.receiver$0$inlined = katzProvider0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0, this.receiver$0$inlined);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1.1 katzProvider$requestReadyNPlay$$inlined$execute$1$10 = new p(new WithCookie(GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), KatzReadyNPlay.class), response0.getCookie()), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1.this = katzProvider$requestReadyNPlay$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1.1(com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.provider.KatzProvider.requestReadyNPlay..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), katzProvider$requestReadyNPlay$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_22:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_22;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    private final WithCookie withCookieTransfer(Response response0) {
        com.google.gson.d d0 = GsonFactory.INSTANCE.getGsonForApi();
        A.reifiedOperationMarker(4, "T");
        return new WithCookie(d0.fromJson(response0.getBodyString(), Object.class), response0.getCookie());
    }
}

