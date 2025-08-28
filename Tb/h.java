package Tb;

import B.e;
import J8.j;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.t;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.k;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import net.daum.android.cafe.util.setting.l;
import net.daum.android.cafe.v5.data.model.home.HomeAdItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeBannersItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeHeaderUnknownItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeHotPlaceItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeRecommendTableItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Companion;
import net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeTopUnknownItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeUnknownItemDTO;

public final class h implements b {
    public static final int $stable = 8;
    public final r a;

    public h() {
        super();
        this.a = SerialDescriptorsKt.buildSerialDescriptor$default(e.o("HomeItemSerializer<", G.getOrCreateKotlinClass(HomeItemDTO.class).getSimpleName(), ">"), kotlinx.serialization.descriptors.e.INSTANCE, new r[0], null, 8, null);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public HomeItemDTO deserialize(j j0) {
        b b0;
        A.checkNotNullParameter(j0, "decoder");
        if(j0 instanceof k) {
            m m0 = ((k)j0).decodeJsonElement();
            Object object0 = n.getJsonObject(m0).get("type");
            String s = null;
            H h0 = object0 instanceof H ? ((H)object0) : null;
            String s1 = h0 == null ? null : h0.getContent();
            Object object1 = n.getJsonObject(m0).get("version");
            H h1 = object1 instanceof H ? ((H)object1) : null;
            Integer integer0 = h1 == null ? null : n.getInt(h1);
            Companion homeTopItemDTO$Companion0 = HomeTopItemDTO.Companion;
            if(homeTopItemDTO$Companion0.validate(s1, integer0)) {
                b0 = homeTopItemDTO$Companion0.serializer();
            }
            else {
                net.daum.android.cafe.v5.data.model.home.HomeBannersItemDTO.Companion homeBannersItemDTO$Companion0 = HomeBannersItemDTO.Companion;
                if(homeBannersItemDTO$Companion0.validate(s1, integer0)) {
                    b0 = homeBannersItemDTO$Companion0.serializer();
                }
                else {
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Companion homeQuickIconsItemDTO$Companion0 = HomeQuickIconsItemDTO.Companion;
                    if(homeQuickIconsItemDTO$Companion0.validate(s1, integer0)) {
                        b0 = homeQuickIconsItemDTO$Companion0.serializer();
                    }
                    else {
                        HomeAdItemDTO homeAdItemDTO0 = HomeAdItemDTO.INSTANCE;
                        if(homeAdItemDTO0.validate(s1, integer0)) {
                            b0 = homeAdItemDTO0.serializer();
                        }
                        else {
                            net.daum.android.cafe.v5.data.model.home.HomeHotPlaceItemDTO.Companion homeHotPlaceItemDTO$Companion0 = HomeHotPlaceItemDTO.Companion;
                            if(homeHotPlaceItemDTO$Companion0.validate(s1, integer0)) {
                                b0 = homeHotPlaceItemDTO$Companion0.serializer();
                            }
                            else {
                                net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordItemDTO.Companion homeTrendKeywordItemDTO$Companion0 = HomeTrendKeywordItemDTO.Companion;
                                if(homeTrendKeywordItemDTO$Companion0.validate(s1, integer0)) {
                                    b0 = homeTrendKeywordItemDTO$Companion0.serializer();
                                }
                                else {
                                    net.daum.android.cafe.v5.data.model.home.HomeRecommendTableItemDTO.Companion homeRecommendTableItemDTO$Companion0 = HomeRecommendTableItemDTO.Companion;
                                    if(homeRecommendTableItemDTO$Companion0.validate(s1, integer0)) {
                                        b0 = homeRecommendTableItemDTO$Companion0.serializer();
                                    }
                                    else {
                                        net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleItemDTO.Companion homeCategoryPopularArticleItemDTO$Companion0 = HomeCategoryPopularArticleItemDTO.Companion;
                                        if(homeCategoryPopularArticleItemDTO$Companion0.validate(s1, integer0)) {
                                            b0 = homeCategoryPopularArticleItemDTO$Companion0.serializer();
                                        }
                                        else {
                                            net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Companion homeRecommendCafeItemDTO$Companion0 = HomeRecommendCafeItemDTO.Companion;
                                            if(homeRecommendCafeItemDTO$Companion0.validate(s1, integer0)) {
                                                b0 = homeRecommendCafeItemDTO$Companion0.serializer();
                                            }
                                            else {
                                                net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemDTO.Companion homeAllCafePopularArticleItemDTO$Companion0 = HomeAllCafePopularArticleItemDTO.Companion;
                                                if(homeAllCafePopularArticleItemDTO$Companion0.validate(s1, integer0)) {
                                                    b0 = homeAllCafePopularArticleItemDTO$Companion0.serializer();
                                                }
                                                else {
                                                    net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.Companion homeMyCafePopularArticleItemDTO$Companion0 = HomeMyCafePopularArticleItemDTO.Companion;
                                                    if(homeMyCafePopularArticleItemDTO$Companion0.validate(s1, integer0)) {
                                                        b0 = homeMyCafePopularArticleItemDTO$Companion0.serializer();
                                                    }
                                                    else {
                                                        net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Companion homeRecommendFanCafeItemDTO$Companion0 = HomeRecommendFanCafeItemDTO.Companion;
                                                        if(homeRecommendFanCafeItemDTO$Companion0.validate(s1, integer0)) {
                                                            b0 = homeRecommendFanCafeItemDTO$Companion0.serializer();
                                                        }
                                                        else if(A.areEqual(s1, homeTopItemDTO$Companion0.getType())) {
                                                            b0 = HomeTopUnknownItemDTO.INSTANCE.serializer();
                                                        }
                                                        else {
                                                            b0 = A.areEqual(s1, homeBannersItemDTO$Companion0.getType()) || A.areEqual(s1, homeQuickIconsItemDTO$Companion0.getType()) ? HomeHeaderUnknownItemDTO.Companion.serializer() : HomeUnknownItemDTO.Companion.serializer();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Pair pair0 = t.to(s1, b0);
            String s2 = (String)pair0.component1();
            a a0 = (a)pair0.component2();
            try {
                kotlinx.serialization.json.b b1 = ((k)j0).getJson();
                A.checkNotNull(a0, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<net.daum.android.cafe.v5.data.model.home.HomeItemDTO>");
                return (HomeItemDTO)b1.decodeFromJsonElement(((b)a0), m0);
            }
            catch(Throwable throwable0) {
                bc.a.e(throwable0);
                if(l.isDev()) {
                    s = s2 + ": " + throwable0.getMessage();
                }
                if(A.areEqual(s2, HomeTopItemDTO.Companion.getType())) {
                    return HomeTopUnknownItemDTO.INSTANCE;
                }
                return !A.areEqual(s2, HomeBannersItemDTO.Companion.getType()) && !A.areEqual(s2, HomeQuickIconsItemDTO.Companion.getType()) ? new HomeUnknownItemDTO(s) : new HomeHeaderUnknownItemDTO(s);
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.a;
    }

    public static void getDescriptor$annotations() {
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((HomeItemDTO)object0));
    }

    public void serialize(J8.l l0, HomeItemDTO homeItemDTO0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(homeItemDTO0, "value");
        throw new IllegalStateException("Serialization is not supported");
    }
}

