package com.kakao.kemoticon;

import U7.p;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0010\b\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001D\u001EBM\u0012*\u0010\u0006\u001A&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\b\u001A\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00030\u000B¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00030\u000B¢\u0006\u0004\b\u000E\u0010\rJ\u001B\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00030\u000B2\u0006\u0010\u000F\u001A\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001A\u00020\u00032\u0006\u0010\u000F\u001A\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001D\u0010\u0015\u001A\u00020\u00032\u0006\u0010\u000F\u001A\u00020\u00032\u0006\u0010\u0014\u001A\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001D\u0010\u0017\u001A\u00020\u00032\u0006\u0010\u000F\u001A\u00020\u00032\u0006\u0010\u0014\u001A\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u001D\u0010\u0019\u001A\u00020\u00032\u0006\u0010\u000F\u001A\u00020\u00032\u0006\u0010\u0018\u001A\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001AR:\u0010\u0006\u001A&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0006\u0010\u001BR(\u0010\b\u001A\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00078\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\b\u0010\u001C¨\u0006\u001F"}, d2 = {"Lcom/kakao/kemoticon/EmoticonRepository;", "", "Lkotlin/Function5;", "", "", "", "resourceUrlLookup", "Lkotlin/Function2;", "iconResourceUrlLookup", "<init>", "(LU7/s;LU7/p;)V", "", "getDefaultPackIds", "()Ljava/util/List;", "getValidPackIds", "packId", "getEmoticonIds", "(Ljava/lang/String;)Ljava/util/List;", "getEmoticonPackSizeType", "(Ljava/lang/String;)Ljava/lang/String;", "id", "getEmoticonResourceUrl", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getEmoticonThumbnailUrl", "isActive", "getEmoticonIconUri", "(Ljava/lang/String;Z)Ljava/lang/String;", "LU7/s;", "LU7/p;", "EmoticonIdList", "Pack", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EmoticonRepository {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001A\u0010\u0004\u001A\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001A\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/kemoticon/EmoticonRepository$EmoticonIdList;", "Lkotlin/collections/g;", "", "", "size", "<init>", "(I)V", "index", "get", "(I)Ljava/lang/String;", "I", "getSize", "()I", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class EmoticonIdList extends g {
        private final int size;

        public EmoticonIdList(int v) {
            super();
            this.size = v;
        }

        @Override  // kotlin.collections.a
        public final boolean contains(Object object0) {
            return object0 instanceof String ? this.contains(((String)object0)) : false;
        }

        public boolean contains(String s) {
            return super.contains(s);
        }

        @Override  // kotlin.collections.g
        public Object get(int v) {
            return this.get(v);
        }

        public String get(int v) {
            return j0.n(1, "%03d", "format(...)", new Object[]{((int)(v + 1))});
        }

        @Override  // kotlin.collections.g
        public int getSize() {
            return this.size;
        }

        @Override  // kotlin.collections.g
        public final int indexOf(Object object0) {
            return object0 instanceof String ? this.indexOf(((String)object0)) : -1;
        }

        public int indexOf(String s) {
            return super.indexOf(s);
        }

        @Override  // kotlin.collections.g
        public final int lastIndexOf(Object object0) {
            return object0 instanceof String ? this.lastIndexOf(((String)object0)) : -1;
        }

        public int lastIndexOf(String s) {
            return super.lastIndexOf(s);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0082\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B1\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000Bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/kemoticon/EmoticonRepository$Pack;", "", "id", "", "ext", "thumbnailSize", "", "emoticonCount", "sizeType", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getEmoticonCount", "()I", "getExt", "()Ljava/lang/String;", "getId", "getSizeType", "getThumbnailSize", "FRIENDS1", "NINIZ", "FRIENDS2", "FACE", "FROG", "CHALLENGE", "Companion", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class Pack extends Enum {
        @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000E\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\b¨\u0006\t"}, d2 = {"Lcom/kakao/kemoticon/EmoticonRepository$Pack$Companion;", "", "()V", "defaults", "", "Lcom/kakao/kemoticon/EmoticonRepository$Pack;", "idOf", "id", "", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final List defaults() {
                return h0.listOf(new Pack[]{Pack.FRIENDS1, Pack.NINIZ, Pack.FRIENDS2, Pack.FACE});
            }

            public final Pack idOf(String s) {
                Object object0 = null;
                A.checkNotNullParameter(s, "id");
                for(Object object1: Pack.getEntries()) {
                    if(A.areEqual(((Pack)object1).getId(), s)) {
                        object0 = object1;
                        break;
                    }
                }
                if(((Pack)object0) == null) {
                    throw new Exception("Not found Emoticon ID");
                }
                return (Pack)object0;
            }
        }

        private static final a $ENTRIES;
        private static final Pack[] $VALUES;
        public static final enum Pack CHALLENGE;
        public static final Companion Companion;
        public static final enum Pack FACE;
        public static final enum Pack FRIENDS1;
        public static final enum Pack FRIENDS2;
        public static final enum Pack FROG;
        public static final enum Pack NINIZ;
        private final int emoticonCount;
        private final String ext;
        private final String id;
        private final String sizeType;
        private final int thumbnailSize;

        private static final Pack[] $values() [...] // Inlined contents

        static {
            Pack.FRIENDS1 = new Pack("FRIENDS1", 0, "friends1", "gif", 120, 0x30, null, 16, null);
            Pack.NINIZ = new Pack("NINIZ", 1, "niniz", "gif", 120, 0x30, null, 16, null);
            Pack.FRIENDS2 = new Pack("FRIENDS2", 2, "friends2", "png", 120, 88, null, 16, null);
            Pack.FACE = new Pack("FACE", 3, "face", "png", 80, 74, null, 16, null);
            Pack.FROG = new Pack("FROG", 4, "frog", "png", 120, 30, null, 16, null);
            Pack.CHALLENGE = new Pack("CHALLENGE", 5, "challenge", "png", 120, 20, null, 16, null);
            Pack[] arr_emoticonRepository$Pack = {Pack.FRIENDS1, Pack.NINIZ, Pack.FRIENDS2, Pack.FACE, Pack.FROG, Pack.CHALLENGE};
            Pack.$VALUES = arr_emoticonRepository$Pack;
            A.checkNotNullParameter(arr_emoticonRepository$Pack, "entries");
            Pack.$ENTRIES = new EnumEntriesList(arr_emoticonRepository$Pack);
            Pack.Companion = new Companion(null);
        }

        private Pack(String s, int v, String s1, String s2, int v1, int v2, String s3) {
            super(s, v);
            this.id = s1;
            this.ext = s2;
            this.thumbnailSize = v1;
            this.emoticonCount = v2;
            this.sizeType = s3;
        }

        public Pack(String s, int v, String s1, String s2, int v1, int v2, String s3, int v3, s s4) {
            this(s, v, s1, s2, v1, v2, ((v3 & 16) == 0 ? s3 : EmoticonRepositoryKt.toEmoticonSizeType(v1)));
        }

        public final int getEmoticonCount() {
            return this.emoticonCount;
        }

        public static a getEntries() {
            return Pack.$ENTRIES;
        }

        public final String getExt() {
            return this.ext;
        }

        public final String getId() {
            return this.id;
        }

        public final String getSizeType() {
            return this.sizeType;
        }

        public final int getThumbnailSize() {
            return this.thumbnailSize;
        }

        public static Pack valueOf(String s) {
            return (Pack)Enum.valueOf(Pack.class, s);
        }

        public static Pack[] values() {
            return (Pack[])Pack.$VALUES.clone();
        }
    }

    private p iconResourceUrlLookup;
    private U7.s resourceUrlLookup;

    public EmoticonRepository(U7.s s0, p p0) {
        A.checkNotNullParameter(s0, "resourceUrlLookup");
        A.checkNotNullParameter(p0, "iconResourceUrlLookup");
        super();
        this.resourceUrlLookup = s0;
        this.iconResourceUrlLookup = p0;
    }

    public final List getDefaultPackIds() {
        Iterable iterable0 = Pack.Companion.defaults();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(((Pack)object0).getId());
        }
        return list0;
    }

    public final String getEmoticonIconUri(String s, boolean z) {
        A.checkNotNullParameter(s, "packId");
        return (String)this.iconResourceUrlLookup.invoke(s, Boolean.valueOf(z));
    }

    public final List getEmoticonIds(String s) {
        A.checkNotNullParameter(s, "packId");
        int v = Pack.Companion.idOf(s).getEmoticonCount();
        return v > 0 ? new EmoticonIdList(v) : h0.emptyList();
    }

    public final String getEmoticonPackSizeType(String s) {
        A.checkNotNullParameter(s, "packId");
        return Pack.Companion.idOf(s).getSizeType();
    }

    public final String getEmoticonResourceUrl(String s, String s1) {
        A.checkNotNullParameter(s, "packId");
        A.checkNotNullParameter(s1, "id");
        Pack emoticonRepository$Pack0 = Pack.Companion.idOf(s);
        return (String)this.resourceUrlLookup.invoke(s, s1, emoticonRepository$Pack0.getThumbnailSize(), emoticonRepository$Pack0.getExt(), Boolean.FALSE);
    }

    public final String getEmoticonThumbnailUrl(String s, String s1) {
        A.checkNotNullParameter(s, "packId");
        A.checkNotNullParameter(s1, "id");
        Pack emoticonRepository$Pack0 = Pack.Companion.idOf(s);
        return (String)this.resourceUrlLookup.invoke(s, s1, emoticonRepository$Pack0.getThumbnailSize(), "png", Boolean.TRUE);
    }

    public final List getValidPackIds() {
        a a0 = Pack.getEntries();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(a0, 10));
        for(Object object0: a0) {
            list0.add(((Pack)object0).getId());
        }
        return list0;
    }
}

