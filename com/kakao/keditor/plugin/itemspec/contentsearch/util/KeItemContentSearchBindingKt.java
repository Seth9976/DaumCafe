package com.kakao.keditor.plugin.itemspec.contentsearch.util;

import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.databinding.KeItemContentSearchBinding;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Book;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Exhibition;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Movie;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Music;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Person;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Play;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind.Tv;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind;
import com.kakao.keditor.standard.EditTextStandardKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0013\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001A\u001B\u0010\u0006\u001A\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001A\u001B\u0010\t\u001A\u00020\b*\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/plugin/databinding/KeItemContentSearchBinding;", "Lkotlin/L;", "applyCustomFont", "(Lcom/kakao/keditor/plugin/databinding/KeItemContentSearchBinding;)V", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "kind", "setChildVisibleBy", "(Lcom/kakao/keditor/plugin/databinding/KeItemContentSearchBinding;Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;)V", "Landroid/widget/ImageView;", "getImageViewBy", "(Lcom/kakao/keditor/plugin/databinding/KeItemContentSearchBinding;Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;)Landroid/widget/ImageView;", "commonplugins_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KeItemContentSearchBindingKt {
    public static final void applyCustomFont(KeItemContentSearchBinding keItemContentSearchBinding0) {
        A.checkNotNullParameter(keItemContentSearchBinding0, "<this>");
        Typeface typeface0 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchTitle.setTypeface(typeface0, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchArtist, "keItemContentSearchArtist");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchArtist);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchArtistDesc, "keItemContentSearchArtistDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchArtistDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchAlbum, "keItemContentSearchAlbum");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchAlbum);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchAlbumDesc, "keItemContentSearchAlbumDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchAlbumDesc);
        Typeface typeface1 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchTitle.setTypeface(typeface1, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchRating, "keItemContentSearchRating");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchRating);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchRatingDesc, "keItemContentSearchRatingDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchRatingDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchRatingEmpty, "keItemContentSearchRatingEmpty");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchRatingEmpty);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchDirectors, "keItemContentSearchDirectors");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchDirectors);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchDirectorsDesc, "keItemContentSearchDirectorsDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchDirectorsDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchActors, "keItemContentSearchActors");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchActors);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchActorsDesc, "keItemContentSearchActorsDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchActorsDesc);
        Typeface typeface2 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchTitle.setTypeface(typeface2, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchActors, "keItemContentSearchActors");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchActors);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchActorsDesc, "keItemContentSearchActorsDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchActorsDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchChannel, "keItemContentSearchChannel");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchChannel);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchChannelDesc, "keItemContentSearchChannelDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchChannelDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchTime, "keItemContentSearchTime");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchTime);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchTimeDesc, "keItemContentSearchTimeDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchTimeDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchStartTimeDesc, "keItemContentSearchStartTimeDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchStartTimeDesc);
        Typeface typeface3 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchTitle.setTypeface(typeface3, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchAuthor, "keItemContentSearchAuthor");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchAuthor);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchAuthorDesc, "keItemContentSearchAuthorDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchAuthorDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublicationDate, "keItemContentSearchPublicationDate");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublicationDate);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublicationDateDesc, "keItemContentSearchPublicationDateDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublicationDateDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublisher, "keItemContentSearchPublisher");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublisher);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublisherDesc, "keItemContentSearchPublisherDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchPublisherDesc);
        Typeface typeface4 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchTitle.setTypeface(typeface4, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchJob, "keItemContentSearchJob");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchJob);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchJobDesc, "keItemContentSearchJobDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchJobDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchMemberOf, "keItemContentSearchMemberOf");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchMemberOf);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchMemberOfDesc, "keItemContentSearchMemberOfDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchMemberOfDesc);
        Typeface typeface5 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchTitle.setTypeface(typeface5, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchActors, "keItemContentSearchActors");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchActors);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchActorsDesc, "keItemContentSearchActorsDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchActorsDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchDate, "keItemContentSearchDate");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchDate);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchDateDesc, "keItemContentSearchDateDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchDateDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchLocation, "keItemContentSearchLocation");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchLocation);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchLocationDesc, "keItemContentSearchLocationDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchLocationDesc);
        Typeface typeface6 = Keditor.INSTANCE.getCustomFont();
        keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchTitle.setTypeface(typeface6, 1);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchDate, "keItemContentSearchDate");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchDate);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchDateDesc, "keItemContentSearchDateDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchDateDesc);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchLocation, "keItemContentSearchLocation");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchLocation);
        A.checkNotNullExpressionValue(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchLocationDesc, "keItemContentSearchLocationDesc");
        EditTextStandardKt.applyCustomFont(keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchLocationDesc);
    }

    public static final ImageView getImageViewBy(KeItemContentSearchBinding keItemContentSearchBinding0, Kind kind0) {
        ImageView imageView0;
        A.checkNotNullParameter(keItemContentSearchBinding0, "<this>");
        A.checkNotNullParameter(kind0, "kind");
        if(kind0 instanceof Music) {
            imageView0 = keItemContentSearchBinding0.keItemContentSearchMusic.keItemContentSearchImage;
        }
        else {
            if(kind0 instanceof Movie) {
                imageView0 = keItemContentSearchBinding0.keItemContentSearchMovie.keItemContentSearchImage;
                A.checkNotNull(imageView0);
                return imageView0;
            }
            if(kind0 instanceof Tv) {
                imageView0 = keItemContentSearchBinding0.keItemContentSearchTv.keItemContentSearchImage;
                A.checkNotNull(imageView0);
                return imageView0;
            }
            if(kind0 instanceof Book) {
                imageView0 = keItemContentSearchBinding0.keItemContentSearchBook.keItemContentSearchImage;
                A.checkNotNull(imageView0);
                return imageView0;
            }
            if(kind0 instanceof Person) {
                imageView0 = keItemContentSearchBinding0.keItemContentSearchPerson.keItemContentSearchImage;
                A.checkNotNull(imageView0);
                return imageView0;
            }
            if(kind0 instanceof Play) {
                imageView0 = keItemContentSearchBinding0.keItemContentSearchPlay.keItemContentSearchImage;
            }
            else if(kind0 instanceof Exhibition) {
                imageView0 = keItemContentSearchBinding0.keItemContentSearchExhibition.keItemContentSearchImage;
            }
            else {
                throw new NoWhenBranchMatchedException();
            }
        }
        A.checkNotNull(imageView0);
        return imageView0;
    }

    public static final void setChildVisibleBy(KeItemContentSearchBinding keItemContentSearchBinding0, Kind kind0) {
        A.checkNotNullParameter(keItemContentSearchBinding0, "<this>");
        A.checkNotNullParameter(kind0, "kind");
        View view0 = keItemContentSearchBinding0.keItemContentSearchMusic.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        int v = 8;
        view0.setVisibility((A.areEqual(kind0, Music.INSTANCE) ? 0 : 8));
        View view1 = keItemContentSearchBinding0.keItemContentSearchMovie.getRoot();
        A.checkNotNullExpressionValue(view1, "getRoot(...)");
        view1.setVisibility((A.areEqual(kind0, Movie.INSTANCE) ? 0 : 8));
        View view2 = keItemContentSearchBinding0.keItemContentSearchTv.getRoot();
        A.checkNotNullExpressionValue(view2, "getRoot(...)");
        view2.setVisibility((A.areEqual(kind0, Tv.INSTANCE) ? 0 : 8));
        View view3 = keItemContentSearchBinding0.keItemContentSearchBook.getRoot();
        A.checkNotNullExpressionValue(view3, "getRoot(...)");
        view3.setVisibility((A.areEqual(kind0, Book.INSTANCE) ? 0 : 8));
        View view4 = keItemContentSearchBinding0.keItemContentSearchPerson.getRoot();
        A.checkNotNullExpressionValue(view4, "getRoot(...)");
        view4.setVisibility((A.areEqual(kind0, Person.INSTANCE) ? 0 : 8));
        View view5 = keItemContentSearchBinding0.keItemContentSearchPlay.getRoot();
        A.checkNotNullExpressionValue(view5, "getRoot(...)");
        view5.setVisibility((A.areEqual(kind0, Play.INSTANCE) ? 0 : 8));
        View view6 = keItemContentSearchBinding0.keItemContentSearchExhibition.getRoot();
        A.checkNotNullExpressionValue(view6, "getRoot(...)");
        if(A.areEqual(kind0, Exhibition.INSTANCE)) {
            v = 0;
        }
        view6.setVisibility(v);
    }
}

