package com.kakao.adfit.ads.media;

import com.kakao.adfit.n.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@r
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001F !B9\b\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0002\u0012\b\u0010\r\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\u0011\u0012\b\u0010\u001C\u001A\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0007\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006R\u0019\u0010\r\u001A\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u000B\u0010\fR\u0019\u0010\u0010\u001A\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000E\u0010\n\u001A\u0004\b\u000F\u0010\fR\u0019\u0010\u0016\u001A\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001C\u001A\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B¨\u0006\""}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdRequest;", "", "", "a", "I", "getAdCount", "()I", "adCount", "", "b", "Ljava/lang/String;", "getKeyword", "()Ljava/lang/String;", "keyword", "c", "getExcludeKeyword", "excludeKeyword", "Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "d", "Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "getContent", "()Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "content", "Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "e", "Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "getUser", "()Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "user", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;Lcom/kakao/adfit/ads/media/NativeAdRequest$User;)V", "Builder", "Content", "User", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class NativeAdRequest {
    @r
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J\u0006\u0010\u0003\u001A\u00020\u0002J\u000E\u0010\u0005\u001A\u00020\u00002\u0006\u0010\u0004\u001A\u00020\u0002J\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006J\u0010\u0010\t\u001A\u00020\u00002\b\u0010\b\u001A\u0004\u0018\u00010\u0006J\b\u0010\n\u001A\u0004\u0018\u00010\u0006J\u0010\u0010\u000B\u001A\u00020\u00002\b\u0010\b\u001A\u0004\u0018\u00010\u0006J\b\u0010\r\u001A\u0004\u0018\u00010\fJ\u000E\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u000E\u001A\u00020\fJ\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010J\u000E\u0010\u0013\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u0010J\u0006\u0010\u0015\u001A\u00020\u0014R\u0016\u0010\u0018\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\b\u001A\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0019\u0010\u001AR\u0018\u0010\u001C\u001A\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001B\u0010\u001AR\u0018\u0010\u000E\u001A\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001D\u0010\u001ER\u0018\u0010\u0012\u001A\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001F\u0010 ¨\u0006#"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdRequest$Builder;", "", "", "getAdCount", "count", "setAdCount", "", "getKeyword", "keyword", "setKeyword", "getExcludeKeyword", "setExcludeKeyword", "Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "getContent", "content", "setContent", "Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "getUser", "user", "setUser", "Lcom/kakao/adfit/ads/media/NativeAdRequest;", "build", "a", "I", "adCount", "b", "Ljava/lang/String;", "c", "excludeKeyword", "d", "Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "e", "Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "<init>", "()V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {
        private int a;
        private String b;
        private String c;
        private Content d;
        private User e;

        public Builder() {
            super();
            this.a = 1;
        }

        public final NativeAdRequest build() {
            return new NativeAdRequest(this.a, this.b, this.c, this.d, this.e, null);
        }

        public final int getAdCount() {
            return this.a;
        }

        public final Content getContent() {
            return this.d;
        }

        public final String getExcludeKeyword() {
            return this.c;
        }

        public final String getKeyword() {
            return this.b;
        }

        public final User getUser() {
            return this.e;
        }

        public final Builder setAdCount(int v) {
            this.a = v;
            return this;
        }

        public final Builder setContent(Content nativeAdRequest$Content0) {
            A.checkNotNullParameter(nativeAdRequest$Content0, "content");
            this.d = nativeAdRequest$Content0;
            return this;
        }

        public final Builder setExcludeKeyword(String s) {
            this.c = s;
            return this;
        }

        public final Builder setKeyword(String s) {
            this.b = s;
            return this;
        }

        public final Builder setUser(User nativeAdRequest$User0) {
            A.checkNotNullParameter(nativeAdRequest$User0, "user");
            this.e = nativeAdRequest$User0;
            return this;
        }
    }

    @r
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u000E\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000F\b\u0007\u0018\u00002\u00020\u0001:\u0001%Bk\b\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0002\u0012\u000E\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\b\u0010\u001C\u001A\u0004\u0018\u00010\u0017\u0012\u000E\u0010\u001F\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\u000E\u0010\"\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001A\u0004\b\t\u0010\u0006R\u0019\u0010\r\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000B\u0010\u0004\u001A\u0004\b\f\u0010\u0006R\u0019\u0010\u0010\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000E\u0010\u0004\u001A\u0004\b\u000F\u0010\u0006R\u001F\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001C\u001A\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001BR\u001F\u0010\u001F\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u0013\u001A\u0004\b\u001E\u0010\u0015R\u001F\u0010\"\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b \u0010\u0013\u001A\u0004\b!\u0010\u0015¨\u0006&"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "b", "getUrl", "url", "c", "getTitle", "title", "d", "getSearchKeyword", "searchKeyword", "", "e", "Ljava/util/List;", "getKeywords", "()Ljava/util/List;", "keywords", "", "f", "Ljava/lang/Integer;", "getCategoryTaxonomies", "()Ljava/lang/Integer;", "categoryTaxonomies", "g", "getCategories", "categories", "h", "getSectionCategories", "sectionCategories", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "Builder", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Content {
        @r
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b0\u00101J\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002J\u0010\u0010\u0005\u001A\u00020\u00002\b\u0010\u0004\u001A\u0004\u0018\u00010\u0002J\b\u0010\u0006\u001A\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001A\u00020\u00002\b\u0010\u0007\u001A\u0004\u0018\u00010\u0002J\b\u0010\t\u001A\u0004\u0018\u00010\u0002J\u0010\u0010\u000B\u001A\u00020\u00002\b\u0010\n\u001A\u0004\u0018\u00010\u0002J\b\u0010\f\u001A\u0004\u0018\u00010\u0002J\u000E\u0010\u000E\u001A\u00020\u00002\u0006\u0010\r\u001A\u00020\u0002J\u000E\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000FJ\u0016\u0010\u0012\u001A\u00020\u00002\u000E\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000FJ!\u0010\u0012\u001A\u00020\u00002\u0012\u0010\u0011\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0013\"\u00020\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0014J\u000F\u0010\u0016\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001A\u00020\u00002\b\u0010\u0018\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u000E\u0010\u001B\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000FJ\u0016\u0010\u001D\u001A\u00020\u00002\u000E\u0010\u001C\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000FJ!\u0010\u001D\u001A\u00020\u00002\u0012\u0010\u001C\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0013\"\u00020\u0002\u00A2\u0006\u0004\b\u001D\u0010\u0014J\u000E\u0010\u001E\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000FJ\u0016\u0010 \u001A\u00020\u00002\u000E\u0010\u001F\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000FJ!\u0010 \u001A\u00020\u00002\u0012\u0010\u001F\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0013\"\u00020\u0002\u00A2\u0006\u0004\b \u0010\u0014J\u0006\u0010\"\u001A\u00020!R\u0018\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0007\u001A\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b%\u0010$R\u0018\u0010\n\u001A\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010(\u001A\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\'\u0010$R\u001E\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001A\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u001E\u0010\u001C\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010*R\u001E\u0010\u001F\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b/\u0010*\u00A8\u00062"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdRequest$Content$Builder;", "", "", "getId", "id", "setId", "getUrl", "url", "setUrl", "getTitle", "title", "setTitle", "getSearchKeyword", "keyword", "setSearchKeyword", "", "getKeywords", "keywords", "setKeywords", "", "([Ljava/lang/String;)Lcom/kakao/adfit/ads/media/NativeAdRequest$Content$Builder;", "", "getCategoryTaxonomies", "()Ljava/lang/Integer;", "value", "setCategoryTaxonomies", "(Ljava/lang/Integer;)Lcom/kakao/adfit/ads/media/NativeAdRequest$Content$Builder;", "getCategories", "categories", "setCategories", "getSectionCategories", "sectionCategories", "setSectionCategories", "Lcom/kakao/adfit/ads/media/NativeAdRequest$Content;", "build", "a", "Ljava/lang/String;", "b", "c", "d", "searchKeyword", "e", "Ljava/util/List;", "f", "Ljava/lang/Integer;", "categoryTaxonomies", "g", "h", "<init>", "()V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
        public static final class com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder {
            private String a;
            private String b;
            private String c;
            private String d;
            private List e;
            private Integer f;
            private List g;
            private List h;

            public com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder() {
                super();
            }

            public final Content build() {
                return new Content(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, null);
            }

            public final List getCategories() {
                return this.g;
            }

            public final Integer getCategoryTaxonomies() {
                return this.f;
            }

            public final String getId() {
                return this.a;
            }

            public final List getKeywords() {
                return this.e;
            }

            public final String getSearchKeyword() {
                return this.d;
            }

            public final List getSectionCategories() {
                return this.h;
            }

            public final String getTitle() {
                return this.c;
            }

            public final String getUrl() {
                return this.b;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setCategories(List list0) {
                this.g = list0;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setCategories(String[] arr_s) {
                A.checkNotNullParameter(arr_s, "categories");
                this.g = b0.toList(arr_s);
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setCategoryTaxonomies(Integer integer0) {
                this.f = integer0;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setId(String s) {
                this.a = s;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setKeywords(List list0) {
                this.e = list0;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setKeywords(String[] arr_s) {
                A.checkNotNullParameter(arr_s, "keywords");
                this.e = b0.toList(arr_s);
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setSearchKeyword(String s) {
                A.checkNotNullParameter(s, "keyword");
                this.d = s;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setSectionCategories(List list0) {
                this.h = list0;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setSectionCategories(String[] arr_s) {
                A.checkNotNullParameter(arr_s, "sectionCategories");
                this.h = b0.toList(arr_s);
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setTitle(String s) {
                this.c = s;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.Content.Builder setUrl(String s) {
                this.b = s;
                return this;
            }
        }

        private final String a;
        private final String b;
        private final String c;
        private final String d;
        private final List e;
        private final Integer f;
        private final List g;
        private final List h;

        private Content(String s, String s1, String s2, String s3, List list0, Integer integer0, List list1, List list2) {
            super();
            this.a = s;
            this.b = s1;
            this.c = s2;
            this.d = s3;
            this.e = list0;
            this.f = integer0;
            this.g = list1;
            this.h = list2;
        }

        public Content(String s, String s1, String s2, String s3, List list0, Integer integer0, List list1, List list2, s s4) {
            this(s, s1, s2, s3, list0, integer0, list1, list2);
        }

        public final List getCategories() {
            return this.g;
        }

        public final Integer getCategoryTaxonomies() {
            return this.f;
        }

        public final String getId() {
            return this.a;
        }

        public final List getKeywords() {
            return this.e;
        }

        public final String getSearchKeyword() {
            return this.d;
        }

        public final List getSectionCategories() {
            return this.h;
        }

        public final String getTitle() {
            return this.c;
        }

        public final String getUrl() {
            return this.b;
        }
    }

    @r
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000BB\u0019\b\u0002\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u001F\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001A\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "", "", "", "a", "Ljava/util/List;", "getKeywords", "()Ljava/util/List;", "keywords", "<init>", "(Ljava/util/List;)V", "Builder", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class User {
        @r
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000EJ\u000E\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J\u0016\u0010\u0006\u001A\u00020\u00002\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J!\u0010\u0006\u001A\u00020\u00002\u0012\u0010\u0005\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0007\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\bJ\u0006\u0010\n\u001A\u00020\tR\u001E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000B\u0010\f¨\u0006\u000F"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdRequest$User$Builder;", "", "", "", "getKeywords", "keywords", "setKeywords", "", "([Ljava/lang/String;)Lcom/kakao/adfit/ads/media/NativeAdRequest$User$Builder;", "Lcom/kakao/adfit/ads/media/NativeAdRequest$User;", "build", "a", "Ljava/util/List;", "<init>", "()V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
        public static final class com.kakao.adfit.ads.media.NativeAdRequest.User.Builder {
            private List a;

            public com.kakao.adfit.ads.media.NativeAdRequest.User.Builder() {
                super();
            }

            public final User build() {
                return new User(this.a, null);
            }

            public final List getKeywords() {
                return this.a;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.User.Builder setKeywords(List list0) {
                this.a = list0;
                return this;
            }

            public final com.kakao.adfit.ads.media.NativeAdRequest.User.Builder setKeywords(String[] arr_s) {
                A.checkNotNullParameter(arr_s, "keywords");
                this.a = b0.toList(arr_s);
                return this;
            }
        }

        private final List a;

        private User(List list0) {
            super();
            this.a = list0;
        }

        public User(List list0, s s0) {
            this(list0);
        }

        public final List getKeywords() {
            return this.a;
        }
    }

    private final int a;
    private final String b;
    private final String c;
    private final Content d;
    private final User e;

    private NativeAdRequest(int v, String s, String s1, Content nativeAdRequest$Content0, User nativeAdRequest$User0) {
        super();
        this.a = v;
        this.b = s;
        this.c = s1;
        this.d = nativeAdRequest$Content0;
        this.e = nativeAdRequest$User0;
    }

    public NativeAdRequest(int v, String s, String s1, Content nativeAdRequest$Content0, User nativeAdRequest$User0, s s2) {
        this(v, s, s1, nativeAdRequest$Content0, nativeAdRequest$User0);
    }

    public final int getAdCount() {
        return this.a;
    }

    public final Content getContent() {
        return this.d;
    }

    public final String getExcludeKeyword() {
        return this.c;
    }

    public final String getKeyword() {
        return this.b;
    }

    public final User getUser() {
        return this.e;
    }
}

