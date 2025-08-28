package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import net.daum.android.cafe.util.I;
import net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Content;
import net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Unknown;
import net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000BB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\f\r\u000E\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "<init>", "()V", "Companion", "LoggedIn", "LoggedOut", "Unknown", "None", "BackgroundColor", "ThemeMode", "FileType", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$LoggedIn;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$LoggedOut;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$None;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$Unknown;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class HomeTopItem implements HomeItem {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$BackgroundColor;", "", "dark", "", "light", "<init>", "(II)V", "getDark", "()I", "getLight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class BackgroundColor {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$BackgroundColor$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$BackgroundColor;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$BackgroundColor;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion implements a {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.BackgroundColor)a0));
            }

            public BackgroundColor from(net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.BackgroundColor homeTopItemModel$BackgroundColor0) {
                A.checkNotNullParameter(homeTopItemModel$BackgroundColor0, "model");
                return new BackgroundColor(I.parseColor$default(I.INSTANCE, homeTopItemModel$BackgroundColor0.getDark(), 0, 2, null), I.parseColor$default(I.INSTANCE, homeTopItemModel$BackgroundColor0.getLight(), 0, 2, null));
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final int dark;
        private final int light;

        static {
            BackgroundColor.Companion = new Companion(null);
        }

        public BackgroundColor(int v, int v1) {
            super();
            this.dark = v;
            this.light = v1;
        }

        public final int component1() {
            return this.dark;
        }

        public final int component2() {
            return this.light;
        }

        public final BackgroundColor copy(int v, int v1) {
            return new BackgroundColor(v, v1);
        }

        public static BackgroundColor copy$default(BackgroundColor homeTopItem$BackgroundColor0, int v, int v1, int v2, Object object0) {
            if((v2 & 1) != 0) {
                v = homeTopItem$BackgroundColor0.dark;
            }
            if((v2 & 2) != 0) {
                v1 = homeTopItem$BackgroundColor0.light;
            }
            return homeTopItem$BackgroundColor0.copy(v, v1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof BackgroundColor)) {
                return false;
            }
            return this.dark == ((BackgroundColor)object0).dark ? this.light == ((BackgroundColor)object0).light : false;
        }

        public final int getDark() {
            return this.dark;
        }

        public final int getLight() {
            return this.light;
        }

        @Override
        public int hashCode() {
            return this.light + this.dark * 0x1F;
        }

        @Override
        public String toString() {
            return "BackgroundColor(dark=" + this.dark + ", light=" + this.light + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Companion implements a {
        private net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Companion() {
            super();
        }

        public net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeTopItemModel)a0));
        }

        public HomeTopItem from(HomeTopItemModel homeTopItemModel0) {
            A.checkNotNullParameter(homeTopItemModel0, "model");
            if(homeTopItemModel0 instanceof Content) {
                String s = ((Content)homeTopItemModel0).getImage().getFileType();
                FileType homeTopItem$FileType0 = FileType.Companion.from(s);
                String s1 = ((Content)homeTopItemModel0).getImage().getFileUrl();
                String s2 = ((Content)homeTopItemModel0).getImage().getMode();
                ThemeMode homeTopItem$ThemeMode0 = ThemeMode.Companion.from(s2);
                net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.BackgroundColor homeTopItemModel$BackgroundColor0 = ((Content)homeTopItemModel0).getImage().getBgColor();
                return new LoggedIn(homeTopItem$FileType0, s1, homeTopItem$ThemeMode0, BackgroundColor.Companion.from(homeTopItemModel$BackgroundColor0), ((Content)homeTopItemModel0).getImage().getText(), ((Content)homeTopItemModel0).getImage().getBgAnimationUrl());
            }
            if(!A.areEqual(homeTopItemModel0, Unknown.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown.INSTANCE;
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$FileType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "IMAGE", "ANIMATION", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class FileType extends Enum {
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$FileType$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$FileType;", "value", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.FileType.Companion {
            private net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.FileType.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.FileType.Companion(s s0) {
                this();
            }

            public final FileType from(String s) {
                Object object0;
                A.checkNotNullParameter(s, "value");
                try {
                    String s1 = s.toUpperCase(Locale.ROOT);
                    A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
                    object0 = Result.constructor-impl(FileType.valueOf(s1));
                }
                catch(Throwable throwable0) {
                    object0 = Result.constructor-impl(r.createFailure(throwable0));
                }
                FileType homeTopItem$FileType0 = FileType.NONE;
                if(Result.isFailure-impl(object0)) {
                    object0 = homeTopItem$FileType0;
                }
                return (FileType)object0;
            }
        }

        private static final kotlin.enums.a $ENTRIES;
        private static final FileType[] $VALUES;
        public static final enum FileType ANIMATION;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.FileType.Companion Companion;
        public static final enum FileType IMAGE;
        public static final enum FileType NONE;

        private static final FileType[] $values() [...] // Inlined contents

        static {
            FileType.NONE = new FileType("NONE", 0);
            FileType.IMAGE = new FileType("IMAGE", 1);
            FileType.ANIMATION = new FileType("ANIMATION", 2);
            FileType[] arr_homeTopItem$FileType = {FileType.NONE, FileType.IMAGE, FileType.ANIMATION};
            FileType.$VALUES = arr_homeTopItem$FileType;
            A.checkNotNullParameter(arr_homeTopItem$FileType, "entries");
            FileType.$ENTRIES = new EnumEntriesList(arr_homeTopItem$FileType);
            FileType.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.FileType.Companion(null);
        }

        private FileType(String s, int v) {
            super(s, v);
        }

        public static kotlin.enums.a getEntries() {
            return FileType.$ENTRIES;
        }

        public static FileType valueOf(String s) {
            return (FileType)Enum.valueOf(FileType.class, s);
        }

        public static FileType[] values() {
            return (FileType[])FileType.$VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001B\u001A\u00020\tHÆ\u0003J\t\u0010\u001C\u001A\u00020\u0005HÆ\u0003J\u000B\u0010\u001D\u001A\u0004\u0018\u00010\u0005HÆ\u0003JG\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00052\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001A\u00020$HÖ\u0001J\t\u0010%\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$LoggedIn;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "fileType", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$FileType;", "fileUrl", "", "mode", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$ThemeMode;", "bgColor", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$BackgroundColor;", "text", "bgAnimationUrl", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$FileType;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$ThemeMode;Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$BackgroundColor;Ljava/lang/String;Ljava/lang/String;)V", "getFileType", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$FileType;", "getFileUrl", "()Ljava/lang/String;", "getMode", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$ThemeMode;", "getBgColor", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$BackgroundColor;", "getText", "getBgAnimationUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LoggedIn extends HomeTopItem {
        public static final int $stable;
        private final String bgAnimationUrl;
        private final BackgroundColor bgColor;
        private final FileType fileType;
        private final String fileUrl;
        private final ThemeMode mode;
        private final String text;

        public LoggedIn(FileType homeTopItem$FileType0, String s, ThemeMode homeTopItem$ThemeMode0, BackgroundColor homeTopItem$BackgroundColor0, String s1, String s2) {
            A.checkNotNullParameter(homeTopItem$FileType0, "fileType");
            A.checkNotNullParameter(s, "fileUrl");
            A.checkNotNullParameter(homeTopItem$ThemeMode0, "mode");
            A.checkNotNullParameter(homeTopItem$BackgroundColor0, "bgColor");
            A.checkNotNullParameter(s1, "text");
            super(null);
            this.fileType = homeTopItem$FileType0;
            this.fileUrl = s;
            this.mode = homeTopItem$ThemeMode0;
            this.bgColor = homeTopItem$BackgroundColor0;
            this.text = s1;
            this.bgAnimationUrl = s2;
        }

        public final FileType component1() {
            return this.fileType;
        }

        public final String component2() {
            return this.fileUrl;
        }

        public final ThemeMode component3() {
            return this.mode;
        }

        public final BackgroundColor component4() {
            return this.bgColor;
        }

        public final String component5() {
            return this.text;
        }

        public final String component6() {
            return this.bgAnimationUrl;
        }

        public final LoggedIn copy(FileType homeTopItem$FileType0, String s, ThemeMode homeTopItem$ThemeMode0, BackgroundColor homeTopItem$BackgroundColor0, String s1, String s2) {
            A.checkNotNullParameter(homeTopItem$FileType0, "fileType");
            A.checkNotNullParameter(s, "fileUrl");
            A.checkNotNullParameter(homeTopItem$ThemeMode0, "mode");
            A.checkNotNullParameter(homeTopItem$BackgroundColor0, "bgColor");
            A.checkNotNullParameter(s1, "text");
            return new LoggedIn(homeTopItem$FileType0, s, homeTopItem$ThemeMode0, homeTopItem$BackgroundColor0, s1, s2);
        }

        public static LoggedIn copy$default(LoggedIn homeTopItem$LoggedIn0, FileType homeTopItem$FileType0, String s, ThemeMode homeTopItem$ThemeMode0, BackgroundColor homeTopItem$BackgroundColor0, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                homeTopItem$FileType0 = homeTopItem$LoggedIn0.fileType;
            }
            if((v & 2) != 0) {
                s = homeTopItem$LoggedIn0.fileUrl;
            }
            if((v & 4) != 0) {
                homeTopItem$ThemeMode0 = homeTopItem$LoggedIn0.mode;
            }
            if((v & 8) != 0) {
                homeTopItem$BackgroundColor0 = homeTopItem$LoggedIn0.bgColor;
            }
            if((v & 16) != 0) {
                s1 = homeTopItem$LoggedIn0.text;
            }
            if((v & 0x20) != 0) {
                s2 = homeTopItem$LoggedIn0.bgAnimationUrl;
            }
            return homeTopItem$LoggedIn0.copy(homeTopItem$FileType0, s, homeTopItem$ThemeMode0, homeTopItem$BackgroundColor0, s1, s2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof LoggedIn)) {
                return false;
            }
            if(this.fileType != ((LoggedIn)object0).fileType) {
                return false;
            }
            if(!A.areEqual(this.fileUrl, ((LoggedIn)object0).fileUrl)) {
                return false;
            }
            if(this.mode != ((LoggedIn)object0).mode) {
                return false;
            }
            if(!A.areEqual(this.bgColor, ((LoggedIn)object0).bgColor)) {
                return false;
            }
            return A.areEqual(this.text, ((LoggedIn)object0).text) ? A.areEqual(this.bgAnimationUrl, ((LoggedIn)object0).bgAnimationUrl) : false;
        }

        public final String getBgAnimationUrl() {
            return this.bgAnimationUrl;
        }

        public final BackgroundColor getBgColor() {
            return this.bgColor;
        }

        public final FileType getFileType() {
            return this.fileType;
        }

        public final String getFileUrl() {
            return this.fileUrl;
        }

        public final ThemeMode getMode() {
            return this.mode;
        }

        public final String getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            int v = j0.e((this.bgColor.hashCode() + (this.mode.hashCode() + j0.e(this.fileType.hashCode() * 0x1F, 0x1F, this.fileUrl)) * 0x1F) * 0x1F, 0x1F, this.text);
            return this.bgAnimationUrl == null ? v : v + this.bgAnimationUrl.hashCode();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("LoggedIn(fileType=");
            stringBuilder0.append(this.fileType);
            stringBuilder0.append(", fileUrl=");
            stringBuilder0.append(this.fileUrl);
            stringBuilder0.append(", mode=");
            stringBuilder0.append(this.mode);
            stringBuilder0.append(", bgColor=");
            stringBuilder0.append(this.bgColor);
            stringBuilder0.append(", text=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.text, ", bgAnimationUrl=", this.bgAnimationUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$LoggedOut;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LoggedOut extends HomeTopItem {
        public static final int $stable;
        public static final LoggedOut INSTANCE;

        static {
            LoggedOut.INSTANCE = new LoggedOut();
        }

        private LoggedOut() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof LoggedOut;
        }

        @Override
        public int hashCode() {
            return -1467557012;
        }

        @Override
        public String toString() {
            return "LoggedOut";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$None;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class None extends HomeTopItem {
        public static final int $stable;
        public static final None INSTANCE;

        static {
            None.INSTANCE = new None();
        }

        private None() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof None;
        }

        @Override
        public int hashCode() {
            return 0xA0706E38;
        }

        @Override
        public String toString() {
            return "None";
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001A\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$ThemeMode;", "", "<init>", "(Ljava/lang/String;I)V", "LIGHT", "DARK", "SYSTEM", "isNight", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class ThemeMode extends Enum {
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$ThemeMode$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$ThemeMode;", "value", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.ThemeMode.Companion {
            private net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.ThemeMode.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.ThemeMode.Companion(s s0) {
                this();
            }

            public final ThemeMode from(String s) {
                Object object0;
                A.checkNotNullParameter(s, "value");
                try {
                    String s1 = s.toUpperCase(Locale.ROOT);
                    A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
                    object0 = Result.constructor-impl(ThemeMode.valueOf(s1));
                }
                catch(Throwable throwable0) {
                    object0 = Result.constructor-impl(r.createFailure(throwable0));
                }
                ThemeMode homeTopItem$ThemeMode0 = ThemeMode.SYSTEM;
                if(Result.isFailure-impl(object0)) {
                    object0 = homeTopItem$ThemeMode0;
                }
                return (ThemeMode)object0;
            }
        }

        private static final kotlin.enums.a $ENTRIES;
        private static final ThemeMode[] $VALUES;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.ThemeMode.Companion Companion;
        public static final enum ThemeMode DARK;
        public static final enum ThemeMode LIGHT;
        public static final enum ThemeMode SYSTEM;

        private static final ThemeMode[] $values() [...] // Inlined contents

        static {
            ThemeMode.LIGHT = new ThemeMode("LIGHT", 0);
            ThemeMode.DARK = new ThemeMode("DARK", 1);
            ThemeMode.SYSTEM = new ThemeMode("SYSTEM", 2);
            ThemeMode[] arr_homeTopItem$ThemeMode = {ThemeMode.LIGHT, ThemeMode.DARK, ThemeMode.SYSTEM};
            ThemeMode.$VALUES = arr_homeTopItem$ThemeMode;
            A.checkNotNullParameter(arr_homeTopItem$ThemeMode, "entries");
            ThemeMode.$ENTRIES = new EnumEntriesList(arr_homeTopItem$ThemeMode);
            ThemeMode.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.ThemeMode.Companion(null);
        }

        private ThemeMode(String s, int v) {
            super(s, v);
        }

        public static kotlin.enums.a getEntries() {
            return ThemeMode.$ENTRIES;
        }

        public final boolean isNight() {
            return this == ThemeMode.DARK;
        }

        public static ThemeMode valueOf(String s) {
            return (ThemeMode)Enum.valueOf(ThemeMode.class, s);
        }

        public static ThemeMode[] values() {
            return (ThemeMode[])ThemeMode.$VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem$Unknown;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown extends HomeTopItem {
        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown INSTANCE;

        static {
            net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown.INSTANCE = new net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown();
        }

        private net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown;
        }

        @Override
        public int hashCode() {
            return 0xEC1C8D4A;
        }

        @Override
        public String toString() {
            return "Unknown";
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Companion Companion;

    static {
        HomeTopItem.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Companion(null);
    }

    private HomeTopItem() {
        super();
    }

    public HomeTopItem(s s0) {
        this();
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }
}

