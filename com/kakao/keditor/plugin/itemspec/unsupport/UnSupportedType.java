package com.kakao.keditor.plugin.itemspec.unsupport;

import com.kakao.keditor.R.drawable;
import com.kakao.keditor.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u001C\b\u0086\u0081\u0002\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001 B#\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001A\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001F¨\u0006!"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedType;", "", "type", "", "strResId", "", "imgResId", "(Ljava/lang/String;ILjava/lang/String;II)V", "getImgResId", "()I", "getStrResId", "getType", "()Ljava/lang/String;", "HorizontalRule", "BlockQuote", "OpenGraph", "List", "Image", "Video", "Emoticon", "File", "Poll", "Table", "ImageGrid", "CodeBlock", "Html", "ContentSearch", "Source", "ImageSlide", "MoreLess", "Map", "Unknown", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class UnSupportedType extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedType$Companion;", "", "()V", "byType", "Lcom/kakao/keditor/plugin/itemspec/unsupport/UnSupportedType;", "type", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UnSupportedType byType(String s) {
            UnSupportedType[] arr_unSupportedType = UnSupportedType.values();
            for(int v = 0; v < arr_unSupportedType.length; ++v) {
                UnSupportedType unSupportedType0 = arr_unSupportedType[v];
                if(A.areEqual(unSupportedType0.getType(), s)) {
                    return unSupportedType0 == null ? UnSupportedType.Unknown : unSupportedType0;
                }
            }
            return UnSupportedType.Unknown;
        }
    }

    private static final a $ENTRIES;
    private static final UnSupportedType[] $VALUES;
    public static final enum UnSupportedType BlockQuote;
    public static final enum UnSupportedType CodeBlock;
    public static final Companion Companion;
    public static final enum UnSupportedType ContentSearch;
    public static final enum UnSupportedType Emoticon;
    public static final enum UnSupportedType File;
    public static final enum UnSupportedType HorizontalRule;
    public static final enum UnSupportedType Html;
    public static final enum UnSupportedType Image;
    public static final enum UnSupportedType ImageGrid;
    public static final enum UnSupportedType ImageSlide;
    public static final enum UnSupportedType List;
    public static final enum UnSupportedType Map;
    public static final enum UnSupportedType MoreLess;
    public static final enum UnSupportedType OpenGraph;
    public static final enum UnSupportedType Poll;
    public static final enum UnSupportedType Source;
    public static final enum UnSupportedType Table;
    public static final enum UnSupportedType Unknown;
    public static final enum UnSupportedType Video;
    private final int imgResId;
    private final int strResId;
    private final String type;

    private static final UnSupportedType[] $values() [...] // Inlined contents

    static {
        UnSupportedType.HorizontalRule = new UnSupportedType("HorizontalRule", 0, "horizontalRule", string.gray_box_horizontal_rule, drawable.ke_ic_ke_item_horizontal_line);
        UnSupportedType.BlockQuote = new UnSupportedType("BlockQuote", 1, "blockquote", string.gray_box_blockquote, drawable.ke_ic_ke_item_block_quote);
        UnSupportedType.OpenGraph = new UnSupportedType("OpenGraph", 2, "opengraph", string.gray_box_opengraph, drawable.ke_ic_ke_item_opengraph);
        UnSupportedType.List = new UnSupportedType("List", 3, "list", string.gray_box_list, drawable.ke_ic_ke_item_list);
        UnSupportedType.Image = new UnSupportedType("Image", 4, "image", string.gray_box_image, drawable.ke_ic_ke_item_image);
        UnSupportedType.Video = new UnSupportedType("Video", 5, "video", string.gray_box_video, drawable.ke_ic_ke_item_video);
        UnSupportedType.Emoticon = new UnSupportedType("Emoticon", 6, "emoticon", string.gray_box_emoticon, drawable.ke_ic_ke_item_emoticon);
        UnSupportedType.File = new UnSupportedType("File", 7, "file", string.gray_box_file, drawable.ke_ic_ke_item_file);
        UnSupportedType.Poll = new UnSupportedType("Poll", 8, "poll", string.gray_box_poll, drawable.ke_ic_ke_item_poll);
        UnSupportedType.Table = new UnSupportedType("Table", 9, "table", string.gray_box_table, drawable.ke_ic_ke_item_table);
        UnSupportedType.ImageGrid = new UnSupportedType("ImageGrid", 10, "imageGrid", string.gray_box_group_image, drawable.ke_ic_ke_item_image_grid);
        UnSupportedType.CodeBlock = new UnSupportedType("CodeBlock", 11, "codeblock", string.gray_box_code, drawable.ke_ic_ke_item_code_block);
        UnSupportedType.Html = new UnSupportedType("Html", 12, "html", string.gray_box_html, drawable.ke_ic_ke_item_html);
        UnSupportedType.ContentSearch = new UnSupportedType("ContentSearch", 13, "contentSearch", string.gray_box_content_search, drawable.ke_ic_ke_item_content_search);
        UnSupportedType.Source = new UnSupportedType("Source", 14, "source", string.gray_box_html, drawable.ke_ic_ke_item_html);
        UnSupportedType.ImageSlide = new UnSupportedType("ImageSlide", 15, "imageSlide", string.gray_box_slideshow, drawable.ke_ic_ke_item_image_slide);
        UnSupportedType.MoreLess = new UnSupportedType("MoreLess", 16, "moreLess", string.gray_box_fold, drawable.ke_ic_ke_item_fold);
        UnSupportedType.Map = new UnSupportedType("Map", 17, "map", string.gray_box_map, drawable.ke_ic_unsupported_map);
        UnSupportedType.Unknown = new UnSupportedType("Unknown", 18, "", string.gray_box_etc, drawable.ke_ic_ke_item_unknown_question_mark);
        UnSupportedType[] arr_unSupportedType = {UnSupportedType.HorizontalRule, UnSupportedType.BlockQuote, UnSupportedType.OpenGraph, UnSupportedType.List, UnSupportedType.Image, UnSupportedType.Video, UnSupportedType.Emoticon, UnSupportedType.File, UnSupportedType.Poll, UnSupportedType.Table, UnSupportedType.ImageGrid, UnSupportedType.CodeBlock, UnSupportedType.Html, UnSupportedType.ContentSearch, UnSupportedType.Source, UnSupportedType.ImageSlide, UnSupportedType.MoreLess, UnSupportedType.Map, UnSupportedType.Unknown};
        UnSupportedType.$VALUES = arr_unSupportedType;
        A.checkNotNullParameter(arr_unSupportedType, "entries");
        UnSupportedType.$ENTRIES = new EnumEntriesList(arr_unSupportedType);
        UnSupportedType.Companion = new Companion(null);
    }

    private UnSupportedType(String s, int v, String s1, int v1, int v2) {
        super(s, v);
        this.type = s1;
        this.strResId = v1;
        this.imgResId = v2;
    }

    public static final UnSupportedType byType(String s) {
        return UnSupportedType.Companion.byType(s);
    }

    public static a getEntries() {
        return UnSupportedType.$ENTRIES;
    }

    public final int getImgResId() {
        return this.imgResId;
    }

    public final int getStrResId() {
        return this.strResId;
    }

    public final String getType() {
        return this.type;
    }

    public static UnSupportedType valueOf(String s) {
        return (UnSupportedType)Enum.valueOf(UnSupportedType.class, s);
    }

    public static UnSupportedType[] values() {
        return (UnSupportedType[])UnSupportedType.$VALUES.clone();
    }
}

