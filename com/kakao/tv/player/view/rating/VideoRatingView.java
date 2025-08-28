package com.kakao.tv.player.view.rating;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.AgeType;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.rating.Rating;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel;
import com.kakao.tv.player.widget.LifeCycleFrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\r\u0010\fJ\u000F\u0010\u000E\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000E\u0010\fJ\u001D\u0010\u0012\u001A\u00020\n2\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0015\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001B\u001A\u00020\n2\u0006\u0010\u001A\u001A\u00020\u0019\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0015\u0010\u001E\u001A\u00020\n2\u0006\u0010\u001A\u001A\u00020\u001D\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0019\u0010\"\u001A\u00020\n2\b\u0010!\u001A\u0004\u0018\u00010 H\u0014\u00A2\u0006\u0004\b\"\u0010#R\u001C\u0010&\u001A\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u001C\u0010)\u001A\n %*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u001C\u0010,\u001A\n %*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b,\u0010-R\u001C\u0010.\u001A\n %*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b.\u0010-R&\u00101\u001A\u0012\u0012\u0004\u0012\u00020\u00100/j\b\u0012\u0004\u0012\u00020\u0010`08\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001A\u0002038\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001A\u00020\u00068BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b6\u00107R\u0014\u0010:\u001A\u00020\u00068BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b9\u00107R\u0014\u0010<\u001A\u00020\u00068BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b;\u00107R\u0014\u0010>\u001A\u00020\u00068BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b=\u00107R\u0014\u0010@\u001A\u00020\u00068BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b?\u00107R\u0014\u0010B\u001A\u00020\u00068BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bA\u00107\u00A8\u0006C"}, d2 = {"Lcom/kakao/tv/player/view/rating/VideoRatingView;", "Lcom/kakao/tv/player/widget/LifeCycleFrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "minimalize", "()V", "normalize", "fullScreen", "", "", "ratingList", "onChangedRatingValueList", "(Ljava/util/List;)V", "updateLayout", "value", "Landroid/view/View;", "createRatingItemView", "(Ljava/lang/String;)Landroid/view/View;", "Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "viewModel", "setCommonViewModel", "(Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;)V", "Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel;", "setVideoRatingViewModel", "(Lcom/kakao/tv/player/view/viewmodels/KTVVideoRatingViewModel;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroidx/appcompat/widget/LinearLayoutCompat;", "kotlin.jvm.PlatformType", "containerRating", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroidx/appcompat/widget/AppCompatImageView;", "imageAgeRating", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/widget/TextView;", "textGradeCompany", "Landroid/widget/TextView;", "textGradeSerialNumber", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "ratingValueList", "Ljava/util/ArrayList;", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "getContainerPaddingTop", "()I", "containerPaddingTop", "getContainerPaddingEnd", "containerPaddingEnd", "getImageMarginSize", "imageMarginSize", "getImageSize", "imageSize", "getTextSize", "textSize", "getTextMarginTop", "textMarginTop", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoRatingView extends LifeCycleFrameLayout {
    private HashMap _$_findViewCache;
    private final LinearLayoutCompat containerRating;
    private final AppCompatImageView imageAgeRating;
    private ArrayList ratingValueList;
    private ScreenMode screenMode;
    private final TextView textGradeCompany;
    private final TextView textGradeSerialNumber;

    public VideoRatingView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public VideoRatingView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public VideoRatingView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(layout.ktv_player_video_rating_layout, this, true);
        this.containerRating = (LinearLayoutCompat)this._$_findCachedViewById(id.container_rating);
        this.imageAgeRating = (AppCompatImageView)this._$_findCachedViewById(id.image_age_rating);
        this.textGradeCompany = (TextView)this._$_findCachedViewById(id.text_grade_company);
        this.textGradeSerialNumber = (TextView)this._$_findCachedViewById(id.text_grade_serial_number);
        this.ratingValueList = new ArrayList();
        this.screenMode = ScreenMode.NORMAL;
    }

    public VideoRatingView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // com.kakao.tv.player.widget.LifeCycleFrameLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.LifeCycleFrameLayout
    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    private final View createRatingItemView(String s) {
        int v;
        View view0 = new AppCompatImageView(this.getContext());
        switch(s) {
            case "dialogue": {
                v = drawable.ktv_ic_rating_dialogue;
                break;
            }
            case "drug": {
                v = drawable.ktv_ic_rating_drug;
                break;
            }
            case "fear": {
                v = drawable.ktv_ic_rating_fear;
                break;
            }
            case "imitation": {
                v = drawable.ktv_ic_rating_imitation;
                break;
            }
            case "sexual": {
                v = drawable.ktv_ic_rating_sexual;
                break;
            }
            case "subject": {
                v = drawable.ktv_ic_rating_subject;
                break;
            }
            case "violence": {
                v = drawable.ktv_ic_rating_violence;
                break;
            }
            default: {
                v = 0;
            }
        }
        ((AppCompatImageView)view0).setImageResource(v);
        return view0;
    }

    private final void fullScreen() {
        this.screenMode = ScreenMode.FULL;
        this.updateLayout();
    }

    private final int getContainerPaddingEnd() {
        Resources resources0 = this.getResources();
        switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$3[this.screenMode.ordinal()]) {
            case 1: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_padding_end_mini);
            }
            case 2: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_padding_end_large);
            }
            case 3: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_padding_end_normal);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final int getContainerPaddingTop() {
        Resources resources0 = this.getResources();
        switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$2[this.screenMode.ordinal()]) {
            case 1: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_padding_top_mini);
            }
            case 2: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_padding_top_large);
            }
            case 3: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_padding_top_normal);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final int getImageMarginSize() {
        Resources resources0 = this.getResources();
        switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$4[this.screenMode.ordinal()]) {
            case 1: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_margin_mini);
            }
            case 2: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_margin_large);
            }
            case 3: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_margin_normal);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final int getImageSize() {
        Resources resources0 = this.getResources();
        switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$5[this.screenMode.ordinal()]) {
            case 1: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_image_size_mini);
            }
            case 2: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_image_size_large);
            }
            case 3: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_image_size_normal);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final int getTextMarginTop() {
        Resources resources0 = this.getResources();
        switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$7[this.screenMode.ordinal()]) {
            case 1: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_text_margin_top_mini);
            }
            case 2: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_text_margin_top_large);
            }
            case 3: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_text_margin_top_normal);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final int getTextSize() {
        Resources resources0 = this.getResources();
        switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$6[this.screenMode.ordinal()]) {
            case 1: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_text_size_mini);
            }
            case 2: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_text_size_large);
            }
            case 3: {
                return resources0.getDimensionPixelSize(dimen.ktv_rating_text_size_normal);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final void minimalize() {
        this.screenMode = ScreenMode.MINI;
        this.updateLayout();
    }

    private final void normalize() {
        this.screenMode = ScreenMode.NORMAL;
        this.updateLayout();
    }

    private final void onChangedRatingValueList(List list0) {
        this.ratingValueList.clear();
        this.ratingValueList.addAll(list0);
        this.updateLayout();
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.updateLayout();
    }

    public final void setCommonViewModel(KTVCommonViewModel kTVCommonViewModel0) {
        A.checkNotNullParameter(kTVCommonViewModel0, "viewModel");
        kTVCommonViewModel0.getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                VideoRatingView.this = videoRatingView0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$0[kakaoTVEnums$ScreenMode0.ordinal()]) {
                        case 1: {
                            VideoRatingView.this.minimalize();
                            break;
                        }
                        case 2: {
                            VideoRatingView.this.normalize();
                            return;
                        }
                        case 3: {
                            VideoRatingView.this.fullScreen();
                        }
                    }
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
    }

    public final void setVideoRatingViewModel(KTVVideoRatingViewModel kTVVideoRatingViewModel0) {
        A.checkNotNullParameter(kTVVideoRatingViewModel0, "viewModel");
        kTVVideoRatingViewModel0.getRatingData().observe(this.getLifecycleOwner(), new Y() {
            {
                VideoRatingView.this = videoRatingView0;
                super();
            }

            public final void onChanged(Rating rating0) {
                int v;
                List list0;
                VideoRatingView videoRatingView0 = VideoRatingView.this;
                if(rating0 == null) {
                    list0 = h0.emptyList();
                }
                else {
                    list0 = rating0.getValues();
                    if(list0 == null) {
                        list0 = h0.emptyList();
                    }
                }
                videoRatingView0.onChangedRatingValueList(list0);
                AppCompatImageView appCompatImageView0 = VideoRatingView.this.imageAgeRating;
                String s = null;
                AgeType ageType0 = rating0 == null ? null : rating0.getAgeLimit();
                if(ageType0 == null) {
                    v = drawable.ktv_ic_rating_all;
                }
                else {
                    switch(VideoRatingView.WhenMappings.$EnumSwitchMapping$1[ageType0.ordinal()]) {
                        case 1: {
                            v = drawable.ktv_ic_rating_12;
                            break;
                        }
                        case 2: {
                            v = drawable.ktv_ic_rating_15;
                            break;
                        }
                        case 3: 
                        case 4: {
                            v = drawable.ktv_ic_rating_18;
                            break;
                        }
                        default: {
                            v = drawable.ktv_ic_rating_all;
                        }
                    }
                }
                appCompatImageView0.setImageResource(v);
                TextView textView0 = VideoRatingView.this.textGradeCompany;
                A.checkNotNullExpressionValue(textView0, "textGradeCompany");
                String s1 = rating0 == null ? null : rating0.getCompanyName();
                int v1 = 0;
                textView0.setVisibility((s1 == null || s1.length() == 0 ? 8 : 0));
                TextView textView1 = VideoRatingView.this.textGradeCompany;
                A.checkNotNullExpressionValue(textView1, "textGradeCompany");
                textView1.setText(VideoRatingView.this.getContext().getString(string.kakaotv_rating_company, new Object[]{(rating0 == null ? null : rating0.getCompanyName())}));
                TextView textView2 = VideoRatingView.this.textGradeSerialNumber;
                A.checkNotNullExpressionValue(textView2, "textGradeSerialNumber");
                String s2 = rating0 == null ? null : rating0.getSerialNumber();
                if(s2 == null || s2.length() == 0) {
                    v1 = 8;
                }
                textView2.setVisibility(v1);
                TextView textView3 = VideoRatingView.this.textGradeSerialNumber;
                A.checkNotNullExpressionValue(textView3, "textGradeSerialNumber");
                Context context0 = VideoRatingView.this.getContext();
                int v2 = string.kakaotv_rating_serial_number;
                if(rating0 != null) {
                    s = rating0.getSerialNumber();
                }
                textView3.setText(context0.getString(v2, new Object[]{s}));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Rating)object0));
            }
        });
    }

    private final void updateLayout() {
        float f = (float)this.getTextSize();
        this.textGradeCompany.setTextSize(0, f);
        TextView textView0 = this.textGradeCompany;
        A.checkNotNullExpressionValue(textView0, "textGradeCompany");
        A.checkNotNullExpressionValue(this.textGradeCompany, "textGradeCompany");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.textGradeCompany.getLayoutParams();
        if(!(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams0 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0;
        if(viewGroup$MarginLayoutParams0 == null) {
            viewGroup$MarginLayoutParams0 = null;
        }
        else {
            viewGroup$MarginLayoutParams0.topMargin = this.getTextMarginTop();
            viewGroup$MarginLayoutParams0.setMarginEnd(this.getContainerPaddingEnd());
        }
        textView0.setLayoutParams(viewGroup$MarginLayoutParams0);
        float f1 = (float)this.getTextSize();
        this.textGradeSerialNumber.setTextSize(0, f1);
        TextView textView1 = this.textGradeSerialNumber;
        A.checkNotNullExpressionValue(textView1, "textGradeSerialNumber");
        A.checkNotNullExpressionValue(this.textGradeSerialNumber, "textGradeSerialNumber");
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = this.textGradeSerialNumber.getLayoutParams();
        if(!(viewGroup$LayoutParams1 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams1 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams1 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams1;
        if(viewGroup$MarginLayoutParams1 == null) {
            viewGroup$MarginLayoutParams1 = null;
        }
        else {
            viewGroup$MarginLayoutParams1.setMarginEnd(this.getContainerPaddingEnd());
        }
        textView1.setLayoutParams(viewGroup$MarginLayoutParams1);
        AppCompatImageView appCompatImageView0 = this.imageAgeRating;
        A.checkNotNullExpressionValue(appCompatImageView0, "imageAgeRating");
        A.checkNotNullExpressionValue(this.imageAgeRating, "imageAgeRating");
        ViewGroup.LayoutParams viewGroup$LayoutParams2 = this.imageAgeRating.getLayoutParams();
        if(!(viewGroup$LayoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams2 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams2 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2;
        if(viewGroup$MarginLayoutParams2 == null) {
            viewGroup$MarginLayoutParams2 = null;
        }
        else {
            viewGroup$MarginLayoutParams2.width = this.getImageSize();
            viewGroup$MarginLayoutParams2.height = this.getImageSize();
        }
        appCompatImageView0.setLayoutParams(viewGroup$MarginLayoutParams2);
        A.checkNotNullExpressionValue(this.containerRating, "containerRating");
        if(this.containerRating.getChildCount() > 1) {
            A.checkNotNullExpressionValue(this.containerRating, "containerRating");
            int v = this.containerRating.getChildCount();
            this.containerRating.removeViews(1, v - 1);
        }
        ArrayList arrayList0 = this.ratingValueList;
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object0: arrayList0) {
            arrayList1.add(this.createRatingItemView(((String)object0)));
        }
        for(Object object1: arrayList1) {
            int v1 = this.getImageSize();
            int v2 = this.getImageSize();
            this.containerRating.addView(((View)object1), v1, v2);
            ViewGroup.LayoutParams viewGroup$LayoutParams3 = ((View)object1).getLayoutParams();
            if(!(viewGroup$LayoutParams3 instanceof ViewGroup.MarginLayoutParams)) {
                viewGroup$LayoutParams3 = null;
            }
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams3 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams3;
            if(viewGroup$MarginLayoutParams3 == null) {
                viewGroup$MarginLayoutParams3 = null;
            }
            else {
                viewGroup$MarginLayoutParams3.setMarginStart(this.getImageMarginSize());
            }
            ((View)object1).setLayoutParams(viewGroup$MarginLayoutParams3);
        }
        int v3 = this.getContainerPaddingTop();
        int v4 = this.getContainerPaddingEnd();
        this.containerRating.setPaddingRelative(0, v3, v4, 0);
    }
}

