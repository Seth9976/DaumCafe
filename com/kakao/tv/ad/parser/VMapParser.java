package com.kakao.tv.ad.parser;

import U7.l;
import com.kakao.tv.ad.model.AdBreak.Builder;
import com.kakao.tv.ad.model.AdBreak;
import com.kakao.tv.ad.model.AdSource;
import com.kakao.tv.ad.model.AdTagUri;
import com.kakao.tv.ad.model.Extension;
import com.kakao.tv.ad.model.SdkAdData;
import com.kakao.tv.ad.model.VMapModel;
import com.kakao.tv.ad.model.VastAdData;
import com.kakao.tv.ad.model.VastModel;
import com.kakao.tv.ad.util.ParserUtilsKt;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001A\u00020\u0006J\u0010\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0002J\u0010\u0010\u000B\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\nH\u0002J\u0010\u0010\r\u001A\u00020\u000E2\u0006\u0010\t\u001A\u00020\nH\u0002J\u0010\u0010\u000F\u001A\u00020\u00102\u0006\u0010\t\u001A\u00020\nH\u0002J\u0016\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\t\u001A\u00020\nH\u0002J\u0010\u0010\u0013\u001A\u00020\u00142\u0006\u0010\t\u001A\u00020\nH\u0002J\u0010\u0010\u0015\u001A\u00020\u00162\u0006\u0010\t\u001A\u00020\nH\u0002J\u0010\u0010\u0017\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\nH\u0002R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/ad/parser/VMapParser;", "", "data", "", "(Ljava/lang/String;)V", "parse", "Lcom/kakao/tv/ad/model/VMapModel;", "readAdBreak", "Lcom/kakao/tv/ad/model/AdBreak;", "parser", "Lorg/xmlpull/v1/XmlPullParser;", "readAdSource", "Lcom/kakao/tv/ad/model/AdSource;", "readAdTagUri", "Lcom/kakao/tv/ad/model/AdTagUri;", "readExtension", "Lcom/kakao/tv/ad/model/Extension;", "readExtensions", "", "readSdkAdData", "Lcom/kakao/tv/ad/model/SdkAdData;", "readVastAdData", "Lcom/kakao/tv/ad/model/VastAdData;", "readVmap", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VMapParser {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/ad/parser/VMapParser$Companion;", "", "()V", "ADBREAK_ATTR_BREAKID", "", "ADBREAK_ATTR_BREAKTYPE", "ADBREAK_ATTR_TIMEOFFSET", "ADSOURCE_ATTR_ALLOWMULTIPLEADS", "ADSOURCE_ATTR_FOLLOWREDIRECTS", "ADSOURCE_ATTR_ID", "ADTAGURI_ATTR_TEMPATETYPE", "EXTENSION_ATTR_MIN_PLAYTIME", "EXTENSION_ATTR_TIMEOFFSET", "EXTENSION_ATTR_TYPE", "EXTENSION_ATTR_USE_GDN", "EXTENSION_SDK_AD_DATA", "VMAP", "VMAP_ADBREAK", "VMAP_ADSOURCE", "VMAP_ADTAGURI", "VMAP_EXTENSION", "VMAP_EXTENSIONS", "VMAP_OFFSET_END", "VMAP_OFFSET_START", "VMAP_START", "VMAP_VASTADDATA", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    private static final String ADBREAK_ATTR_BREAKID = "breakId";
    private static final String ADBREAK_ATTR_BREAKTYPE = "breakType";
    private static final String ADBREAK_ATTR_TIMEOFFSET = "timeOffset";
    private static final String ADSOURCE_ATTR_ALLOWMULTIPLEADS = "allowMultipleAds";
    private static final String ADSOURCE_ATTR_FOLLOWREDIRECTS = "followRedirects";
    private static final String ADSOURCE_ATTR_ID = "id";
    private static final String ADTAGURI_ATTR_TEMPATETYPE = "templateType";
    public static final Companion Companion = null;
    private static final String EXTENSION_ATTR_MIN_PLAYTIME = "min_playtime";
    private static final String EXTENSION_ATTR_TIMEOFFSET = "timeOffset";
    private static final String EXTENSION_ATTR_TYPE = "type";
    private static final String EXTENSION_ATTR_USE_GDN = "use_gdn";
    private static final String EXTENSION_SDK_AD_DATA = "SdkAdData";
    public static final String VMAP = "VMAP";
    private static final String VMAP_ADBREAK = "vmap:AdBreak";
    private static final String VMAP_ADSOURCE = "vmap:AdSource";
    private static final String VMAP_ADTAGURI = "vmap:AdTagURI";
    private static final String VMAP_EXTENSION = "vmap:Extension";
    private static final String VMAP_EXTENSIONS = "vmap:Extensions";
    private static final String VMAP_OFFSET_END = "end";
    private static final String VMAP_OFFSET_START = "start";
    private static final String VMAP_START = "vmap:VMAP";
    private static final String VMAP_VASTADDATA = "vmap:VASTAdData";
    private final String data;

    static {
        VMapParser.Companion = new Companion(null);
    }

    public VMapParser(String s) {
        A.checkNotNullParameter(s, "data");
        super();
        this.data = s;
    }

    public final VMapModel parse() {
        XmlPullParser xmlPullParser0 = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParser0.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParser0.setInput(new StringReader(this.data));
        while(xmlPullParser0.next() != 2) {
        }
        A.checkNotNullExpressionValue(xmlPullParser0, "parser");
        return this.readVmap(xmlPullParser0);
    }

    private final AdBreak readAdBreak(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        Builder adBreak$Builder0 = new Builder();
        String s = xmlPullParser0.getAttributeValue(null, "timeOffset");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = xmlPullParser0.getAttributeValue(null, "breakType");
        if(s2 == null) {
            s2 = "";
        }
        String s3 = xmlPullParser0.getAttributeValue(null, "breakId");
        if(s3 != null) {
            s1 = s3;
        }
        adBreak$Builder0.timeOffset(s).breakType(s2).breakId(s1);
        String s4 = xmlPullParser0.getName();
        A.checkNotNullExpressionValue(s4, "parser.name");
        ParserUtilsKt.foreachUntil(xmlPullParser0, s4, new l(adBreak$Builder0) {
            final Builder $builder;

            {
                VMapParser.this = vMapParser0;
                this.$builder = adBreak$Builder0;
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
                if(A.areEqual(xmlPullParser0.getName(), "vmap:AdSource")) {
                    AdSource adSource0 = VMapParser.this.readAdSource(xmlPullParser0);
                    this.$builder.adSource(adSource0);
                    return;
                }
                if(A.areEqual(xmlPullParser0.getName(), "vmap:Extensions")) {
                    List list0 = VMapParser.this.readExtensions(xmlPullParser0);
                    this.$builder.extensions(list0);
                }
            }
        });
        return adBreak$Builder0.build();
    }

    private final AdSource readAdSource(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        com.kakao.tv.ad.model.AdSource.Builder adSource$Builder0 = new com.kakao.tv.ad.model.AdSource.Builder();
        String s = xmlPullParser0.getAttributeValue(null, "id");
        if(s == null) {
            s = "";
        }
        String s1 = xmlPullParser0.getAttributeValue(null, "allowMultipleAds");
        boolean z = false;
        boolean z1 = s1 != null && Boolean.parseBoolean(s1);
        String s2 = xmlPullParser0.getAttributeValue(null, "followRedirects");
        if(s2 != null && Boolean.parseBoolean(s2)) {
            z = true;
        }
        adSource$Builder0.id(s).allowMultipleAds(z1).followRedirects(z);
        String s3 = xmlPullParser0.getName();
        A.checkNotNullExpressionValue(s3, "parser.name");
        ParserUtilsKt.foreachUntil(xmlPullParser0, s3, new l(adSource$Builder0) {
            final com.kakao.tv.ad.model.AdSource.Builder $builder;

            {
                VMapParser.this = vMapParser0;
                this.$builder = adSource$Builder0;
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
                if(A.areEqual(xmlPullParser0.getName(), "vmap:AdTagURI")) {
                    AdTagUri adTagUri0 = VMapParser.this.readAdTagUri(xmlPullParser0);
                    this.$builder.adTagUri(adTagUri0);
                    return;
                }
                if(A.areEqual(xmlPullParser0.getName(), "vmap:VASTAdData")) {
                    VastAdData vastAdData0 = VMapParser.this.readVastAdData(xmlPullParser0);
                    this.$builder.vastAdData(vastAdData0);
                }
            }
        });
        return adSource$Builder0.build();
    }

    private final AdTagUri readAdTagUri(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        String s = xmlPullParser0.nextText();
        return new com.kakao.tv.ad.model.AdTagUri.Builder().adTagUri(s).build();
    }

    private final Extension readExtension(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        String s = xmlPullParser0.getAttributeValue(null, "type");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        boolean z = true;
        String s2 = xmlPullParser0.getAttributeValue(null, "use_gdn");
        if(s2 == null || !Boolean.parseBoolean(s2)) {
            z = false;
        }
        String s3 = xmlPullParser0.getAttributeValue(null, "timeOffset");
        if(s3 == null) {
            s3 = "";
        }
        String s4 = xmlPullParser0.getAttributeValue(null, "min_playtime");
        if(s4 != null) {
            s1 = s4;
        }
        com.kakao.tv.ad.model.Extension.Builder extension$Builder0 = Extension.Companion.builder();
        extension$Builder0.type(s).useGdn(z).timeOffset(s3).minPlaytime(s1);
        String s5 = xmlPullParser0.getName();
        A.checkNotNullExpressionValue(s5, "parser.name");
        ParserUtilsKt.foreachUntil(xmlPullParser0, s5, new l(extension$Builder0) {
            final com.kakao.tv.ad.model.Extension.Builder $builder;

            {
                VMapParser.this = vMapParser0;
                this.$builder = extension$Builder0;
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
                if(A.areEqual(xmlPullParser0.getName(), "SdkAdData")) {
                    SdkAdData sdkAdData0 = VMapParser.this.readSdkAdData(xmlPullParser0);
                    this.$builder.sdkAdData(sdkAdData0);
                    return;
                }
                if(A.areEqual(xmlPullParser0.getName(), "vmap:AdBreak")) {
                    AdBreak adBreak0 = VMapParser.this.readAdBreak(xmlPullParser0);
                    this.$builder.adBreak(adBreak0);
                }
            }
        });
        return extension$Builder0.build();
    }

    private final List readExtensions(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        List list0 = new ArrayList();
        String s = xmlPullParser0.getName();
        A.checkNotNullExpressionValue(s, "parser.name");
        ParserUtilsKt.foreachUntil(xmlPullParser0, s, new l(((ArrayList)list0)) {
            final ArrayList $extensions;

            {
                VMapParser.this = vMapParser0;
                this.$extensions = arrayList0;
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
                if(A.areEqual(xmlPullParser0.getName(), "vmap:Extension")) {
                    Extension extension0 = VMapParser.this.readExtension(xmlPullParser0);
                    this.$extensions.add(extension0);
                }
            }
        });
        return list0;
    }

    private final SdkAdData readSdkAdData(XmlPullParser xmlPullParser0) {
        String s;
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        if(xmlPullParser0.next() == 5) {
            s = xmlPullParser0.getText();
            A.checkNotNullExpressionValue(s, "parser.text");
            xmlPullParser0.nextTag();
        }
        else {
            s = "";
        }
        com.kakao.tv.ad.model.SdkAdData.Builder sdkAdData$Builder0 = SdkAdData.Companion.builder();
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
        return sdkAdData$Builder0.uri(s.subSequence(v1, v + 1).toString()).build();
    }

    private final VastAdData readVastAdData(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        String s = xmlPullParser0.nextText();
        A.checkNotNullExpressionValue(s, "bodyString");
        VastModel vastModel0 = new VASTXmlParser(s).parse();
        return VastAdData.Companion.builder().vastModel(vastModel0).build();
    }

    private final VMapModel readVmap(XmlPullParser xmlPullParser0) {
        xmlPullParser0.require(2, null, xmlPullParser0.getName());
        com.kakao.tv.ad.model.VMapModel.Builder vMapModel$Builder0 = new com.kakao.tv.ad.model.VMapModel.Builder();
        String s = xmlPullParser0.getName();
        A.checkNotNullExpressionValue(s, "parser.name");
        ParserUtilsKt.foreachUntil(xmlPullParser0, s, new l(vMapModel$Builder0) {
            final com.kakao.tv.ad.model.VMapModel.Builder $builder;

            {
                VMapParser.this = vMapParser0;
                this.$builder = vMapModel$Builder0;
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
                if(A.areEqual(xmlPullParser0.getName(), "vmap:AdBreak")) {
                    AdBreak adBreak0 = VMapParser.this.readAdBreak(xmlPullParser0);
                    switch(adBreak0.getTimeOffset()) {
                        case "end": {
                            this.$builder.postRoll(adBreak0);
                            return;
                        }
                        case "start": {
                            this.$builder.preRoll(adBreak0);
                            return;
                        }
                        default: {
                            this.$builder.addMidRoll(adBreak0);
                            return;
                        }
                    }
                }
                if(A.areEqual(xmlPullParser0.getName(), "vmap:Extensions")) {
                    List list0 = VMapParser.this.readExtensions(xmlPullParser0);
                    this.$builder.extension(list0);
                }
            }
        });
        return vMapModel$Builder0.build();
    }
}

