package net.daum.android.cafe.activity.write.article.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/NotValidCause;", "", "resString", "", "<init>", "(Ljava/lang/String;II)V", "getResString", "()I", "SelectCafe", "LoadFailNecessaryInfo", "EmptyBoard", "EmptySubject", "EmptyContent", "EmptyContentForDraft", "AlbumBoardMustHasImage", "SizeOverImage", "SizeOverTotalImages", "SizeOverTotalVideos", "SizeOverTotalAttachs", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotValidCause extends Enum {
    private static final a $ENTRIES;
    private static final NotValidCause[] $VALUES;
    public static final enum NotValidCause AlbumBoardMustHasImage;
    public static final enum NotValidCause EmptyBoard;
    public static final enum NotValidCause EmptyContent;
    public static final enum NotValidCause EmptyContentForDraft;
    public static final enum NotValidCause EmptySubject;
    public static final enum NotValidCause LoadFailNecessaryInfo;
    public static final enum NotValidCause SelectCafe;
    public static final enum NotValidCause SizeOverImage;
    public static final enum NotValidCause SizeOverTotalAttachs;
    public static final enum NotValidCause SizeOverTotalImages;
    public static final enum NotValidCause SizeOverTotalVideos;
    private final int resString;

    private static final NotValidCause[] $values() [...] // Inlined contents

    static {
        NotValidCause.SelectCafe = new NotValidCause("SelectCafe", 0, Z0.WriteFragment_toast_no_cafe);
        NotValidCause.LoadFailNecessaryInfo = new NotValidCause("LoadFailNecessaryInfo", 1, Z0.error_toast_request_fail);
        NotValidCause.EmptyBoard = new NotValidCause("EmptyBoard", 2, Z0.WriteArticleActivity_no_board);
        NotValidCause.EmptySubject = new NotValidCause("EmptySubject", 3, Z0.WriteArticleActivity_no_subject);
        NotValidCause.EmptyContent = new NotValidCause("EmptyContent", 4, Z0.WriteArticleActivity_no_content);
        NotValidCause.EmptyContentForDraft = new NotValidCause("EmptyContentForDraft", 5, Z0.WriteFragment_toast_no_content_draft_save);
        NotValidCause.AlbumBoardMustHasImage = new NotValidCause("AlbumBoardMustHasImage", 6, Z0.WriteFragment_toast_no_image);
        NotValidCause.SizeOverImage = new NotValidCause("SizeOverImage", 7, Z0.SelectPhotoView_toast_limit_size);
        NotValidCause.SizeOverTotalImages = new NotValidCause("SizeOverTotalImages", 8, Z0.WriteFragment_toast_attach_image_size_over);
        NotValidCause.SizeOverTotalVideos = new NotValidCause("SizeOverTotalVideos", 9, Z0.WriteFragment_toast_check_validation_attach_video_size_over);
        NotValidCause.SizeOverTotalAttachs = new NotValidCause("SizeOverTotalAttachs", 10, Z0.WriteFragment_toast_attach_file_size_over);
        NotValidCause[] arr_notValidCause = {NotValidCause.SelectCafe, NotValidCause.LoadFailNecessaryInfo, NotValidCause.EmptyBoard, NotValidCause.EmptySubject, NotValidCause.EmptyContent, NotValidCause.EmptyContentForDraft, NotValidCause.AlbumBoardMustHasImage, NotValidCause.SizeOverImage, NotValidCause.SizeOverTotalImages, NotValidCause.SizeOverTotalVideos, NotValidCause.SizeOverTotalAttachs};
        NotValidCause.$VALUES = arr_notValidCause;
        A.checkNotNullParameter(arr_notValidCause, "entries");
        NotValidCause.$ENTRIES = new EnumEntriesList(arr_notValidCause);
    }

    private NotValidCause(String s, int v, int v1) {
        super(s, v);
        this.resString = v1;
    }

    public static a getEntries() {
        return NotValidCause.$ENTRIES;
    }

    public final int getResString() {
        return this.resString;
    }

    public static NotValidCause valueOf(String s) {
        return (NotValidCause)Enum.valueOf(NotValidCause.class, s);
    }

    public static NotValidCause[] values() {
        return (NotValidCause[])NotValidCause.$VALUES.clone();
    }
}

