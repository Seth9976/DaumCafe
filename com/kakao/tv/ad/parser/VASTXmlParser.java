package com.kakao.tv.ad.parser;

import U7.l;
import android.util.Xml;
import com.google.common.base.z;
import com.kakao.tv.ad.model.ADBanner.Type;
import com.kakao.tv.ad.model.ADBanner;
import com.kakao.tv.ad.model.CompanionAd;
import com.kakao.tv.ad.model.Creative;
import com.kakao.tv.ad.model.CreativeExtension;
import com.kakao.tv.ad.model.Icon;
import com.kakao.tv.ad.model.Linear;
import com.kakao.tv.ad.model.NonLinear;
import com.kakao.tv.ad.model.TrackingEventType;
import com.kakao.tv.ad.model.VastAdModel.Builder;
import com.kakao.tv.ad.model.VastAdModel;
import com.kakao.tv.ad.model.VastModel;
import com.kakao.tv.ad.util.ParserUtilsKt;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.Regex;
import kotlin.text.T;
import org.xmlpull.v1.XmlPullParser;

@Metadata(d1 = {"\u0000\u008E\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 E2\u00020\u0001:\u0001EB\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u001F\u0010\u0013\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u001F\u0010\u0015\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0015\u0010\u0014J\u001F\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u001F\u0010\u001B\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001F\u0010\u001D\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b\u001D\u0010\u001CJ\u001F\u0010\u001E\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b\u001E\u0010\u001CJ\u001F\u0010\u001F\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u001F\u0010\u0014J\u001F\u0010 \u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u001AH\u0002\u00A2\u0006\u0004\b \u0010\u001CJ\u0017\u0010\"\u001A\u00020!2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\"\u0010#J\'\u0010(\u001A\u00020\'2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010$\u001A\u00020\u00022\u0006\u0010&\u001A\u00020%H\u0002\u00A2\u0006\u0004\b(\u0010)J\u001D\u0010,\u001A\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b,\u0010-J\u0017\u0010.\u001A\u00020+2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b.\u0010/J\u001F\u00101\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u000200H\u0002\u00A2\u0006\u0004\b1\u00102J\u001F\u00103\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u000200H\u0002\u00A2\u0006\u0004\b3\u00102J\u001D\u00105\u001A\b\u0012\u0004\u0012\u0002040*2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b5\u0010-J\u0017\u00107\u001A\u00020\u00022\u0006\u00106\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b7\u00108J\u001D\u0010:\u001A\b\u0012\u0004\u0012\u0002090*2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b:\u0010-J\u0017\u0010<\u001A\u00020;2\u0006\u0010\u0003\u001A\u00020\u0002H\u0002\u00A2\u0006\u0004\b<\u0010=J\u001F\u0010?\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020>H\u0002\u00A2\u0006\u0004\b?\u0010@J\u0017\u0010A\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\bA\u0010\nJ\r\u0010B\u001A\u00020;\u00A2\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010D\u00A8\u0006F"}, d2 = {"Lcom/kakao/tv/ad/parser/VASTXmlParser;", "", "", "data", "<init>", "(Ljava/lang/String;)V", "Lorg/xmlpull/v1/XmlPullParser;", "p", "Lkotlin/L;", "getWrappedVast", "(Lorg/xmlpull/v1/XmlPullParser;)V", "Lcom/kakao/tv/ad/model/VastAdModel;", "readAd", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/kakao/tv/ad/model/VastAdModel;", "Lcom/kakao/tv/ad/model/Creative;", "readCreative", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/kakao/tv/ad/model/Creative;", "Lcom/kakao/tv/ad/model/VastAdModel$Builder;", "builder", "readCreatives", "(Lorg/xmlpull/v1/XmlPullParser;Lcom/kakao/tv/ad/model/VastAdModel$Builder;)V", "readInLine", "readWrapper", "Lcom/kakao/tv/ad/model/Linear;", "readLinear", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/kakao/tv/ad/model/Linear;", "Lcom/kakao/tv/ad/model/Creative$Builder;", "readNonLinearAds", "(Lorg/xmlpull/v1/XmlPullParser;Lcom/kakao/tv/ad/model/Creative$Builder;)V", "readNonLinear", "readCompanionAds", "readCompanion", "readCreativeExtensions", "Lcom/kakao/tv/ad/model/CreativeExtension;", "readCreativeExtension", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/kakao/tv/ad/model/CreativeExtension;", "tag", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "type", "Lcom/kakao/tv/ad/model/ADBanner;", "readSMRAdBanner", "(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Lcom/kakao/tv/ad/model/ADBanner$Type;)Lcom/kakao/tv/ad/model/ADBanner;", "", "Lcom/kakao/tv/ad/model/Icon;", "readIcons", "(Lorg/xmlpull/v1/XmlPullParser;)Ljava/util/List;", "readIcon", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/kakao/tv/ad/model/Icon;", "Lcom/kakao/tv/ad/model/Icon$Builder;", "readStaticResource", "(Lorg/xmlpull/v1/XmlPullParser;Lcom/kakao/tv/ad/model/Icon$Builder;)V", "readIconClicks", "Lcom/kakao/tv/ad/model/VastMediaFile;", "readMediaFiles", "parser", "readText", "(Lorg/xmlpull/v1/XmlPullParser;)Ljava/lang/String;", "Lcom/kakao/tv/ad/model/Tracking;", "readTrackingEvents", "Lcom/kakao/tv/ad/model/VastModel;", "readVAST", "(Ljava/lang/String;)Lcom/kakao/tv/ad/model/VastModel;", "Lcom/kakao/tv/ad/model/Linear$Builder;", "readVideoClicks", "(Lorg/xmlpull/v1/XmlPullParser;Lcom/kakao/tv/ad/model/Linear$Builder;)V", "skip", "parse", "()Lcom/kakao/tv/ad/model/VastModel;", "Ljava/lang/String;", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VASTXmlParser {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b,\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00A2\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001E\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001F\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010 \u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010!\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\"\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010#\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010$\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010%\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010&\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010\'\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010(\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010)\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010*\u001A\u00020\u0004X\u0086T\u00A2\u0006\u0002\n\u0000R\u000E\u0010+\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010,\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010-\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010.\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000R\u000E\u0010/\u001A\u00020\u0004X\u0082T\u00A2\u0006\u0002\n\u0000\u00A8\u00060"}, d2 = {"Lcom/kakao/tv/ad/parser/VASTXmlParser$Companion;", "", "()V", "TAG", "", "VAST_ADTAGURI_TAG", "VAST_AD_DESC_TAG", "VAST_AD_TAG", "VAST_CLICKTHROUGH_TAG", "VAST_CLICKTRACKING_TAG", "VAST_COMPANION_ADS_TAG", "VAST_COMPANION_TAG", "VAST_CREATIVES_TAG", "VAST_CREATIVE_EXTENSIONS_TAG", "VAST_CREATIVE_EXTENSION_TAG", "VAST_CREATIVE_TAG", "VAST_DURATION_TAG", "VAST_ERROR_TAG", "VAST_HTML_RESOURCE_TAG", "VAST_ICONS_TAG", "VAST_ICON_CLICKS_TAG", "VAST_ICON_CLICK_THROUGH_TAG", "VAST_ICON_CLICK_TRACKING_TAG", "VAST_ICON_TAG", "VAST_IFRAME_RESOURCE_TAG", "VAST_IMPRESSION_TAG", "VAST_INLINE_TAG", "VAST_LINEAR_TAG", "VAST_MEDIAFILES_TAG", "VAST_MEDIAFILE_TAG", "VAST_NON_LINEAR_ADS_TAG", "VAST_NON_LINEAR_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_BANNER_URL_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_CLICK_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_CLICK_TRACKING_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_DISPLAY_PER_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_DURATION_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_IMPRESSION_TAG", "VAST_SMR_CREATIVE_EXTENSION_AD_TITLE_TAG", "VAST_SMR_MID_TEXT_AD_TAG", "VAST_SMR_REMIND_BANNER_TAG", "VAST_SMR_TEXT_AD_TAG", "VAST_START_TAG", "VAST_STATIC_RESOURCE_TAG", "VAST_TRACKINGEVENTS_TAG", "VAST_TRACKING_TAG", "VAST_VIDEOCLICKS_TAG", "VAST_WRAPPER_TAG", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String TAG = "VASTXmlParser";
    private static final String VAST_ADTAGURI_TAG = "VASTAdTagURI";
    private static final String VAST_AD_DESC_TAG = "AdDesc";
    private static final String VAST_AD_TAG = "Ad";
    private static final String VAST_CLICKTHROUGH_TAG = "ClickThrough";
    private static final String VAST_CLICKTRACKING_TAG = "ClickTracking";
    private static final String VAST_COMPANION_ADS_TAG = "CompanionAds";
    private static final String VAST_COMPANION_TAG = "Companion";
    private static final String VAST_CREATIVES_TAG = "Creatives";
    private static final String VAST_CREATIVE_EXTENSIONS_TAG = "CreativeExtensions";
    private static final String VAST_CREATIVE_EXTENSION_TAG = "CreativeExtension";
    private static final String VAST_CREATIVE_TAG = "Creative";
    private static final String VAST_DURATION_TAG = "Duration";
    private static final String VAST_ERROR_TAG = "Error";
    private static final String VAST_HTML_RESOURCE_TAG = "HTMLResource";
    private static final String VAST_ICONS_TAG = "Icons";
    private static final String VAST_ICON_CLICKS_TAG = "IconClicks";
    private static final String VAST_ICON_CLICK_THROUGH_TAG = "IconClickThrough";
    private static final String VAST_ICON_CLICK_TRACKING_TAG = "IconClickTracking";
    private static final String VAST_ICON_TAG = "Icon";
    private static final String VAST_IFRAME_RESOURCE_TAG = "IFrameResource";
    private static final String VAST_IMPRESSION_TAG = "Impression";
    private static final String VAST_INLINE_TAG = "InLine";
    private static final String VAST_LINEAR_TAG = "Linear";
    private static final String VAST_MEDIAFILES_TAG = "MediaFiles";
    private static final String VAST_MEDIAFILE_TAG = "MediaFile";
    private static final String VAST_NON_LINEAR_ADS_TAG = "NonLinearAds";
    private static final String VAST_NON_LINEAR_TAG = "NonLinear";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_BANNER_URL_TAG = "BannerUrl";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_CLICK_TAG = "Click";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_CLICK_TRACKING_TAG = "ClickTracking";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_DISPLAY_PER_TAG = "DisplayPer";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_DURATION_TAG = "Duration";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_IMPRESSION_TAG = "Impression";
    private static final String VAST_SMR_CREATIVE_EXTENSION_AD_TITLE_TAG = "Title";
    private static final String VAST_SMR_MID_TEXT_AD_TAG = "MidTextAd";
    private static final String VAST_SMR_REMIND_BANNER_TAG = "RemindBanner";
    private static final String VAST_SMR_TEXT_AD_TAG = "TextAd";
    public static final String VAST_START_TAG = "VAST";
    private static final String VAST_STATIC_RESOURCE_TAG = "StaticResource";
    private static final String VAST_TRACKINGEVENTS_TAG = "TrackingEvents";
    private static final String VAST_TRACKING_TAG = "Tracking";
    private static final String VAST_VIDEOCLICKS_TAG = "VideoClicks";
    private static final String VAST_WRAPPER_TAG = "Wrapper";
    private final String data;

    static {
        VASTXmlParser.Companion = new Companion(null);
    }

    public VASTXmlParser(String s) {
        A.checkNotNullParameter(s, "data");
        super();
        this.data = s;
    }

    private final void getWrappedVast(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "VASTAdTagURI");
        this.readText(xmlPullParser0);
        xmlPullParser0.require(3, null, "VASTAdTagURI");
    }

    public final VastModel parse() {
        return this.readVAST(this.data);
    }

    private final VastAdModel readAd(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "Ad");
        Builder vastAdModel$Builder0 = new Builder();
        ParserUtilsKt.foreachUntil(xmlPullParser0, "Ad", new l(vastAdModel$Builder0) {
            final Builder $builder;

            {
                VASTXmlParser.this = vASTXmlParser0;
                this.$builder = vastAdModel$Builder0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((XmlPullParser)object0));
                return L.INSTANCE;
            }

            public final void invoke(XmlPullParser xmlPullParser0) {
                A.checkNotNullParameter(xmlPullParser0, "it");
                if(ParserUtilsKt.isEnd(xmlPullParser0)) {
                    return;
                }
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "InLine": {
                            VASTXmlParser.this.readInLine(xmlPullParser0, this.$builder);
                            break;
                        }
                        case "Wrapper": {
                            VASTXmlParser.this.readWrapper(xmlPullParser0, this.$builder);
                        }
                    }
                }
            }
        });
        return vastAdModel$Builder0.build();
    }

    private final void readCompanion(XmlPullParser xmlPullParser0, Builder vastAdModel$Builder0) {
        xmlPullParser0.require(2, null, "Companion");
        while(xmlPullParser0.next() != 3) {
            xmlPullParser0.getName();
            xmlPullParser0.getEventType();
        }
    }

    private final void readCompanionAds(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Creative.Builder creative$Builder0) {
        xmlPullParser0.require(2, null, "CompanionAds");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "Companion")) {
                creative$Builder0.companionAds(new CompanionAd());
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
    }

    private final Creative readCreative(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "Creative");
        com.kakao.tv.ad.model.Creative.Builder creative$Builder0 = Creative.Companion.builder().id(xmlPullParser0.getAttributeValue(null, "id")).sequence(xmlPullParser0.getAttributeValue(null, "sequence"));
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "CompanionAds": {
                            this.readCompanionAds(xmlPullParser0, creative$Builder0);
                            continue;
                        }
                        case "CreativeExtensions": {
                            this.readCreativeExtensions(xmlPullParser0, creative$Builder0);
                            continue;
                        }
                        case "Linear": {
                            creative$Builder0.linear(this.readLinear(xmlPullParser0));
                            continue;
                        }
                        case "NonLinearAds": {
                            this.readNonLinearAds(xmlPullParser0, creative$Builder0);
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        return creative$Builder0.build();
    }

    private final CreativeExtension readCreativeExtension(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "CreativeExtension");
        com.kakao.tv.ad.model.CreativeExtension.Builder creativeExtension$Builder0 = CreativeExtension.Companion.builder();
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "AdDesc": {
                            xmlPullParser0.require(2, null, "AdDesc");
                            creativeExtension$Builder0.advertiserDesc(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "AdDesc");
                            continue;
                        }
                        case "MidTextAd": {
                            creativeExtension$Builder0.smrAdBanner(this.readSMRAdBanner(xmlPullParser0, s, Type.MID_TEXT_BANNER));
                            continue;
                        }
                        case "RemindBanner": {
                            creativeExtension$Builder0.smrAdBanner(this.readSMRAdBanner(xmlPullParser0, s, Type.REMIND_BANNER));
                            continue;
                        }
                        case "TextAd": {
                            creativeExtension$Builder0.adBanner(this.readSMRAdBanner(xmlPullParser0, s, Type.TEXT_BANNER));
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        return creativeExtension$Builder0.build();
    }

    private final void readCreativeExtensions(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Creative.Builder creative$Builder0) {
        xmlPullParser0.require(2, null, "CreativeExtensions");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "CreativeExtension")) {
                creative$Builder0.creativeExtensions(this.readCreativeExtension(xmlPullParser0));
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
    }

    private final void readCreatives(XmlPullParser xmlPullParser0, Builder vastAdModel$Builder0) {
        xmlPullParser0.require(2, null, "Creatives");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "Creative")) {
                vastAdModel$Builder0.creatives(this.readCreative(xmlPullParser0));
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
    }

    private final Icon readIcon(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "Icon");
        String s = xmlPullParser0.getAttributeValue(null, "program");
        com.kakao.tv.ad.model.Icon.Builder icon$Builder0 = Icon.Companion.builder();
        icon$Builder0.iconType(s);
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s1 = xmlPullParser0.getName();
                if(s1 != null) {
                    switch(s1) {
                        case "IconClicks": {
                            this.readIconClicks(xmlPullParser0, icon$Builder0);
                            continue;
                        }
                        case "StaticResource": {
                            this.readStaticResource(xmlPullParser0, icon$Builder0);
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        return icon$Builder0.build();
    }

    private final void readIconClicks(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Icon.Builder icon$Builder0) {
        ArrayList arrayList0 = new ArrayList();
        xmlPullParser0.require(2, null, "IconClicks");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "IconClickThrough": {
                            xmlPullParser0.require(2, null, "IconClickThrough");
                            icon$Builder0.clickThroughUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "IconClickThrough");
                            continue;
                        }
                        case "IconClickTracking": {
                            xmlPullParser0.require(2, null, "IconClickTracking");
                            arrayList0.add(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "IconClickTracking");
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        icon$Builder0.clickTrackingUrls(arrayList0);
    }

    private final List readIcons(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "Icons");
        List list0 = new ArrayList();
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "Icon")) {
                ((ArrayList)list0).add(this.readIcon(xmlPullParser0));
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
        return list0;
    }

    private final void readInLine(XmlPullParser xmlPullParser0, Builder vastAdModel$Builder0) {
        xmlPullParser0.require(2, null, "InLine");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "Creatives": {
                            this.readCreatives(xmlPullParser0, vastAdModel$Builder0);
                            continue;
                        }
                        case "Error": {
                            xmlPullParser0.require(2, null, "Error");
                            vastAdModel$Builder0.addErrorUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Error");
                            continue;
                        }
                        case "Impression": {
                            xmlPullParser0.require(2, null, "Impression");
                            vastAdModel$Builder0.addImpressionTrackingUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Impression");
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
    }

    private final Linear readLinear(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "Linear");
        com.kakao.tv.ad.model.Linear.Builder linear$Builder0 = Linear.Companion.builder();
        String s = xmlPullParser0.getAttributeValue(null, "skipoffset");
        com.kakao.tv.ad.model.SkipOffset.Builder skipOffset$Builder0 = new com.kakao.tv.ad.model.SkipOffset.Builder();
        if(s != null) {
            if(T.contains$default(s, ":", false, 2, null)) {
                skipOffset$Builder0.format(1);
                skipOffset$Builder0.offset(s);
            }
            else {
                String s1 = s.substring(0, s.length() - 1);
                A.checkNotNullExpressionValue(s1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                skipOffset$Builder0.format(0);
                skipOffset$Builder0.offset(s1);
            }
            linear$Builder0.skipOffset(skipOffset$Builder0.build());
        }
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s2 = xmlPullParser0.getName();
                if(s2 != null) {
                    switch(s2) {
                        case "Duration": {
                            xmlPullParser0.require(2, null, "Duration");
                            linear$Builder0.duration(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Duration");
                            continue;
                        }
                        case "Icons": {
                            linear$Builder0.icons(this.readIcons(xmlPullParser0));
                            continue;
                        }
                        case "MediaFiles": {
                            linear$Builder0.mediaFiles(this.readMediaFiles(xmlPullParser0));
                            continue;
                        }
                        case "TrackingEvents": {
                            linear$Builder0.addTrackingList(this.readTrackingEvents(xmlPullParser0));
                            continue;
                        }
                        case "VideoClicks": {
                            this.readVideoClicks(xmlPullParser0, linear$Builder0);
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        return linear$Builder0.build();
    }

    private final List readMediaFiles(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "MediaFiles");
        List list0 = new ArrayList();
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "MediaFile")) {
                xmlPullParser0.require(2, null, "MediaFile");
                String s = xmlPullParser0.getAttributeValue(null, "type");
                String s1 = xmlPullParser0.getAttributeValue(null, "bitrate");
                String s2 = xmlPullParser0.getAttributeValue(null, "width");
                String s3 = xmlPullParser0.getAttributeValue(null, "height");
                String s4 = this.readText(xmlPullParser0);
                String s5 = new Regex("&amp;").replace(s4, "&");
                String s6 = new Regex("&lt;").replace(s5, "<");
                String s7 = new Regex("&gt;").replace(s6, ">");
                if(A.areEqual("video/mp4", (s == null ? null : z.m(Locale.US, "Locale.US", s, Locale.US, "(this as java.lang.String).toLowerCase(locale)")))) {
                    com.kakao.tv.ad.model.VastMediaFile.Builder vastMediaFile$Builder0 = new com.kakao.tv.ad.model.VastMediaFile.Builder();
                    vastMediaFile$Builder0.url(s7);
                    int v = 0;
                    vastMediaFile$Builder0.bitrate((s1 == null ? 0 : Integer.parseInt(s1)));
                    vastMediaFile$Builder0.width((s2 == null ? 0 : Integer.parseInt(s2)));
                    if(s3 != null) {
                        v = Integer.parseInt(s3);
                    }
                    vastMediaFile$Builder0.height(v);
                    ((ArrayList)list0).add(vastMediaFile$Builder0.build());
                }
                xmlPullParser0.require(3, null, "MediaFile");
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
        return list0;
    }

    private final void readNonLinear(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Creative.Builder creative$Builder0) {
        xmlPullParser0.require(2, null, "NonLinear");
        xmlPullParser0.getAttributeValue(null, "id");
        xmlPullParser0.getAttributeValue(null, "width");
        xmlPullParser0.getAttributeValue(null, "height");
        xmlPullParser0.getAttributeValue(null, "expandedWidth");
        xmlPullParser0.getAttributeValue(null, "expandedHeight");
        xmlPullParser0.getAttributeValue(null, "scalable");
        xmlPullParser0.getAttributeValue(null, "maintainAspectRatio");
        xmlPullParser0.getAttributeValue(null, "minSuggestedDuration");
        xmlPullParser0.getAttributeValue(null, "apiFramework");
        while(xmlPullParser0.next() != 3) {
            xmlPullParser0.getName();
            xmlPullParser0.getEventType();
        }
        creative$Builder0.nonLinearAds(new NonLinear());
        creative$Builder0.build();
    }

    private final void readNonLinearAds(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Creative.Builder creative$Builder0) {
        xmlPullParser0.require(2, null, "NonLinearAds");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "NonLinear")) {
                creative$Builder0.nonLinearAds(new NonLinear());
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
    }

    private final ADBanner readSMRAdBanner(XmlPullParser xmlPullParser0, String s, Type aDBanner$Type0) {
        com.kakao.tv.ad.model.ADBanner.Builder aDBanner$Builder0 = ADBanner.Companion.builder();
        aDBanner$Builder0.type(aDBanner$Type0);
        xmlPullParser0.require(2, null, s);
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s1 = xmlPullParser0.getName();
                if(s1 != null) {
                    switch(s1) {
                        case "BannerUrl": {
                            xmlPullParser0.require(2, null, "BannerUrl");
                            aDBanner$Builder0.bannerUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "BannerUrl");
                            continue;
                        }
                        case "Click": {
                            xmlPullParser0.require(2, null, "Click");
                            aDBanner$Builder0.clickThroughUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Click");
                            continue;
                        }
                        case "ClickTracking": {
                            xmlPullParser0.require(2, null, "ClickTracking");
                            arrayList1.add(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "ClickTracking");
                            continue;
                        }
                        case "DisplayPer": {
                            xmlPullParser0.require(2, null, "DisplayPer");
                            aDBanner$Builder0.displayPer(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "DisplayPer");
                            continue;
                        }
                        case "Duration": {
                            xmlPullParser0.require(2, null, "Duration");
                            aDBanner$Builder0.duration(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Duration");
                            continue;
                        }
                        case "Impression": {
                            xmlPullParser0.require(2, null, "Impression");
                            arrayList0.add(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Impression");
                            continue;
                        }
                        case "Title": {
                            xmlPullParser0.require(2, null, "Title");
                            aDBanner$Builder0.title(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Title");
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        return aDBanner$Builder0.impressionTrackingUrls(arrayList0).clickTrackingUrls(arrayList1).build();
    }

    private final void readStaticResource(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Icon.Builder icon$Builder0) {
        String s = null;
        xmlPullParser0.require(2, null, "StaticResource");
        String s1 = xmlPullParser0.getAttributeValue(null, "creativeType");
        if(s1 != null) {
            s = z.m(Locale.US, "Locale.US", s1, Locale.US, "(this as java.lang.String).toLowerCase(locale)");
        }
        if(A.areEqual(s, "text/plain")) {
            icon$Builder0.iconText(this.readText(xmlPullParser0));
            return;
        }
        this.skip(xmlPullParser0);
    }

    private final String readText(XmlPullParser xmlPullParser0) {
        String s;
        if(xmlPullParser0.next() == 4) {
            s = xmlPullParser0.getText();
            A.checkNotNullExpressionValue(s, "parser.text");
            xmlPullParser0.nextTag();
        }
        else {
            s = "";
        }
        int v = s.length() - 1;
        int v1 = 0;
        boolean z = false;
        while(v1 <= v) {
            boolean z1 = A.compare(s.charAt((z ? v : v1)), 0x20) <= 0;
            if(z) {
                if(!z1) {
                    break;
                }
                --v;
            }
            else if(z1) {
                ++v1;
            }
            else {
                z = true;
            }
        }
        return s.subSequence(v1, v + 1).toString();
    }

    private final List readTrackingEvents(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, "TrackingEvents");
        List list0 = new ArrayList();
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "Tracking")) {
                String s = xmlPullParser0.getAttributeValue(null, "event");
                String s1 = xmlPullParser0.getAttributeValue(null, "offset");
                xmlPullParser0.require(2, null, "Tracking");
                com.kakao.tv.ad.model.Tracking.Builder tracking$Builder0 = new com.kakao.tv.ad.model.Tracking.Builder();
                tracking$Builder0.event(TrackingEventType.Companion.convert(s));
                if(s1 != null && s1.length() > 0) {
                    tracking$Builder0.offset(s1);
                }
                tracking$Builder0.url(this.readText(xmlPullParser0));
                ((ArrayList)list0).add(tracking$Builder0.build());
                xmlPullParser0.require(3, null, "Tracking");
            }
            else {
                this.skip(xmlPullParser0);
            }
        }
        return list0;
    }

    private final VastModel readVAST(String s) {
        XmlPullParser xmlPullParser0 = Xml.newPullParser();
        xmlPullParser0.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParser0.setInput(new StringReader(s));
        xmlPullParser0.nextTag();
        xmlPullParser0.require(2, null, "VAST");
        com.kakao.tv.ad.model.VastModel.Builder vastModel$Builder0 = new com.kakao.tv.ad.model.VastModel.Builder();
        A.checkNotNullExpressionValue(xmlPullParser0, "p");
        ParserUtilsKt.foreachUntil(xmlPullParser0, "VAST", new l(xmlPullParser0, vastModel$Builder0) {
            final com.kakao.tv.ad.model.VastModel.Builder $builder;
            final XmlPullParser $p;

            {
                VASTXmlParser.this = vASTXmlParser0;
                this.$p = xmlPullParser0;
                this.$builder = vastModel$Builder0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((XmlPullParser)object0));
                return L.INSTANCE;
            }

            public final void invoke(XmlPullParser xmlPullParser0) {
                A.checkNotNullParameter(xmlPullParser0, "it");
                if(ParserUtilsKt.isEnd(xmlPullParser0)) {
                    return;
                }
                if(A.areEqual(xmlPullParser0.getName(), "Ad")) {
                    A.checkNotNullExpressionValue(this.$p, "p");
                    VastAdModel vastAdModel0 = VASTXmlParser.this.readAd(this.$p);
                    this.$builder.addVastAdModel(vastAdModel0);
                }
            }
        });
        return vastModel$Builder0.build();
    }

    private final void readVideoClicks(XmlPullParser xmlPullParser0, com.kakao.tv.ad.model.Linear.Builder linear$Builder0) {
        ArrayList arrayList0 = new ArrayList();
        xmlPullParser0.require(2, null, "VideoClicks");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "ClickThrough": {
                            xmlPullParser0.require(2, null, "ClickThrough");
                            linear$Builder0.clickThroughUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "ClickThrough");
                            continue;
                        }
                        case "ClickTracking": {
                            xmlPullParser0.require(2, null, "ClickTracking");
                            arrayList0.add(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "ClickTracking");
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
        linear$Builder0.clickTrackingUrls(arrayList0);
    }

    private final void readWrapper(XmlPullParser xmlPullParser0, Builder vastAdModel$Builder0) {
        xmlPullParser0.require(2, null, "Wrapper");
        while(xmlPullParser0.next() != 3) {
            if(xmlPullParser0.getEventType() == 2) {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    switch(s) {
                        case "Creatives": {
                            this.readCreatives(xmlPullParser0, vastAdModel$Builder0);
                            continue;
                        }
                        case "Error": {
                            xmlPullParser0.require(2, null, "Error");
                            vastAdModel$Builder0.addErrorUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Error");
                            continue;
                        }
                        case "Impression": {
                            xmlPullParser0.require(2, null, "Impression");
                            vastAdModel$Builder0.addImpressionTrackingUrl(this.readText(xmlPullParser0));
                            xmlPullParser0.require(3, null, "Impression");
                            continue;
                        }
                        case "VASTAdTagURI": {
                            this.getWrappedVast(xmlPullParser0);
                            continue;
                        }
                    }
                }
                this.skip(xmlPullParser0);
            }
        }
    }

    private final void skip(XmlPullParser xmlPullParser0) {
        int v = 1;
        if(xmlPullParser0.getEventType() != 2) {
            throw new IllegalStateException("Check failed.");
        }
        while(v != 0) {
            switch(xmlPullParser0.next()) {
                case 2: {
                    ++v;
                    break;
                }
                case 3: {
                    --v;
                }
            }
        }
    }
}

