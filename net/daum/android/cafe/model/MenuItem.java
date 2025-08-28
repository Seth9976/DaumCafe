package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.J;
import net.daum.android.cafe.favorite.FavoriteState;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000E\u000F\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001A\u0010\u0002\u001A\u00020\u0003X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/model/MenuItem;", "", "type", "Lnet/daum/android/cafe/model/FolderType;", "fldid", "", "<init>", "(Lnet/daum/android/cafe/model/FolderType;Ljava/lang/String;)V", "getType", "()Lnet/daum/android/cafe/model/FolderType;", "setType", "(Lnet/daum/android/cafe/model/FolderType;)V", "getFldid", "()Ljava/lang/String;", "MenuFolder", "MenuBoard", "MenuSeparator", "Lnet/daum/android/cafe/model/MenuItem$MenuBoard;", "Lnet/daum/android/cafe/model/MenuItem$MenuFolder;", "Lnet/daum/android/cafe/model/MenuItem$MenuSeparator;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class MenuItem {
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\t\u0012\b\b\u0002\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u000E\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\tJ\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001E\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001F\u001A\u00020\tHÂ\u0003J\t\u0010 \u001A\u00020\u000BHÆ\u0003J;\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\"\u001A\u00020\u000B2\b\u0010#\u001A\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001A\u00020&HÖ\u0001J\t\u0010\'\u001A\u00020\u0007HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001A\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u000E\u0010\b\u001A\u00020\tX\u0082\u000E¢\u0006\u0002\n\u0000R\u001A\u0010\n\u001A\u00020\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lnet/daum/android/cafe/model/MenuItem$MenuBoard;", "Lnet/daum/android/cafe/model/MenuItem;", "type", "Lnet/daum/android/cafe/model/FolderType;", "board", "Lnet/daum/android/cafe/model/Board;", "fldid", "", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "isLastItemInFolder", "", "<init>", "(Lnet/daum/android/cafe/model/FolderType;Lnet/daum/android/cafe/model/Board;Ljava/lang/String;Lnet/daum/android/cafe/favorite/FavoriteState;Z)V", "getType", "()Lnet/daum/android/cafe/model/FolderType;", "setType", "(Lnet/daum/android/cafe/model/FolderType;)V", "getBoard", "()Lnet/daum/android/cafe/model/Board;", "getFldid", "()Ljava/lang/String;", "()Z", "setLastItemInFolder", "(Z)V", "setBoardFavoriteState", "", "state", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MenuBoard extends MenuItem {
        public static final int $stable = 8;
        private final Board board;
        private FavoriteState favoriteState;
        private final String fldid;
        private boolean isLastItemInFolder;
        private FolderType type;

        public MenuBoard(FolderType folderType0, Board board0, String s, FavoriteState favoriteState0, boolean z) {
            A.checkNotNullParameter(folderType0, "type");
            A.checkNotNullParameter(board0, "board");
            A.checkNotNullParameter(s, "fldid");
            A.checkNotNullParameter(favoriteState0, "favoriteState");
            super(folderType0, s, null);
            this.type = folderType0;
            this.board = board0;
            this.fldid = s;
            this.favoriteState = favoriteState0;
            this.isLastItemInFolder = z;
        }

        public MenuBoard(FolderType folderType0, Board board0, String s, FavoriteState favoriteState0, boolean z, int v, s s1) {
            if((v & 4) != 0) {
                s = board0.fldid;
                A.checkNotNullExpressionValue(s, "fldid");
            }
            if((v & 8) != 0) {
                favoriteState0 = board0.getFavoriteState();
                A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
            }
            if((v & 16) != 0) {
                z = false;
            }
            this(folderType0, board0, s, favoriteState0, z);
        }

        public final FolderType component1() {
            return this.type;
        }

        public final Board component2() {
            return this.board;
        }

        public final String component3() {
            return this.fldid;
        }

        private final FavoriteState component4() {
            return this.favoriteState;
        }

        public final boolean component5() {
            return this.isLastItemInFolder;
        }

        public final MenuBoard copy(FolderType folderType0, Board board0, String s, FavoriteState favoriteState0, boolean z) {
            A.checkNotNullParameter(folderType0, "type");
            A.checkNotNullParameter(board0, "board");
            A.checkNotNullParameter(s, "fldid");
            A.checkNotNullParameter(favoriteState0, "favoriteState");
            return new MenuBoard(folderType0, board0, s, favoriteState0, z);
        }

        public static MenuBoard copy$default(MenuBoard menuItem$MenuBoard0, FolderType folderType0, Board board0, String s, FavoriteState favoriteState0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                folderType0 = menuItem$MenuBoard0.type;
            }
            if((v & 2) != 0) {
                board0 = menuItem$MenuBoard0.board;
            }
            if((v & 4) != 0) {
                s = menuItem$MenuBoard0.fldid;
            }
            if((v & 8) != 0) {
                favoriteState0 = menuItem$MenuBoard0.favoriteState;
            }
            if((v & 16) != 0) {
                z = menuItem$MenuBoard0.isLastItemInFolder;
            }
            return menuItem$MenuBoard0.copy(folderType0, board0, s, favoriteState0, z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MenuBoard)) {
                return false;
            }
            if(this.type != ((MenuBoard)object0).type) {
                return false;
            }
            if(!A.areEqual(this.board, ((MenuBoard)object0).board)) {
                return false;
            }
            if(!A.areEqual(this.fldid, ((MenuBoard)object0).fldid)) {
                return false;
            }
            return A.areEqual(this.favoriteState, ((MenuBoard)object0).favoriteState) ? this.isLastItemInFolder == ((MenuBoard)object0).isLastItemInFolder : false;
        }

        public final Board getBoard() {
            return this.board;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public String getFldid() {
            return this.fldid;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public FolderType getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isLastItemInFolder) + (this.favoriteState.hashCode() + j0.e((this.board.hashCode() + this.type.hashCode() * 0x1F) * 0x1F, 0x1F, this.fldid)) * 0x1F;
        }

        public final boolean isLastItemInFolder() {
            return this.isLastItemInFolder;
        }

        public final void setBoardFavoriteState(FavoriteState favoriteState0) {
            A.checkNotNullParameter(favoriteState0, "state");
            this.favoriteState = favoriteState0;
            this.board.setFavoriteState(favoriteState0);
        }

        public final void setLastItemInFolder(boolean z) {
            this.isLastItemInFolder = z;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public void setType(FolderType folderType0) {
            A.checkNotNullParameter(folderType0, "<set-?>");
            this.type = folderType0;
        }

        @Override
        public String toString() {
            FolderType folderType0 = this.type;
            FavoriteState favoriteState0 = this.favoriteState;
            boolean z = this.isLastItemInFolder;
            StringBuilder stringBuilder0 = new StringBuilder("MenuBoard(type=");
            stringBuilder0.append(folderType0);
            stringBuilder0.append(", board=");
            stringBuilder0.append(this.board);
            stringBuilder0.append(", fldid=");
            stringBuilder0.append(this.fldid);
            stringBuilder0.append(", favoriteState=");
            stringBuilder0.append(favoriteState0);
            stringBuilder0.append(", isLastItemInFolder=");
            return z.l(stringBuilder0, z, ")");
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001A\u001A\u00020\u000BJ\u0006\u0010\u001B\u001A\u00020\u001CJ\u0014\u0010\u001D\u001A\u00020\u001C2\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\u001EJ\u0006\u0010\u001F\u001A\u00020\u001CJ\t\u0010 \u001A\u00020\u0003HÆ\u0003J\t\u0010!\u001A\u00020\u0005HÆ\u0003J\t\u0010\"\u001A\u00020\u0005HÆ\u0003J\u000F\u0010#\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010$\u001A\u00020\u000BHÆ\u0003JA\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010&\u001A\u00020\u000B2\b\u0010\'\u001A\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001A\u00020*HÖ\u0001J\t\u0010+\u001A\u00020\u0005HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u001A\u0010\n\u001A\u00020\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lnet/daum/android/cafe/model/MenuItem$MenuFolder;", "Lnet/daum/android/cafe/model/MenuItem;", "type", "Lnet/daum/android/cafe/model/FolderType;", "fldid", "", "name", "childList", "", "Lnet/daum/android/cafe/model/MenuItem$MenuBoard;", "isExpand", "", "<init>", "(Lnet/daum/android/cafe/model/FolderType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getType", "()Lnet/daum/android/cafe/model/FolderType;", "setType", "(Lnet/daum/android/cafe/model/FolderType;)V", "getFldid", "()Ljava/lang/String;", "getName", "getChildList", "()Ljava/util/List;", "()Z", "setExpand", "(Z)V", "isNotEmpty", "toggle", "", "resetChildList", "", "setChildListLastItem", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MenuFolder extends MenuItem {
        public static final int $stable = 8;
        private final List childList;
        private final String fldid;
        private boolean isExpand;
        private final String name;
        private FolderType type;

        public MenuFolder(FolderType folderType0, String s, String s1, List list0, boolean z) {
            A.checkNotNullParameter(folderType0, "type");
            A.checkNotNullParameter(s, "fldid");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(list0, "childList");
            super(folderType0, s, null);
            this.type = folderType0;
            this.fldid = s;
            this.name = s1;
            this.childList = list0;
            this.isExpand = z;
        }

        public MenuFolder(FolderType folderType0, String s, String s1, List list0, boolean z, int v, s s2) {
            if((v & 8) != 0) {
                list0 = new ArrayList();
            }
            if((v & 16) != 0) {
                z = true;
            }
            this(folderType0, ((v & 2) == 0 ? s : ""), ((v & 4) == 0 ? s1 : ""), list0, z);
        }

        public final FolderType component1() {
            return this.type;
        }

        public final String component2() {
            return this.fldid;
        }

        public final String component3() {
            return this.name;
        }

        public final List component4() {
            return this.childList;
        }

        public final boolean component5() {
            return this.isExpand;
        }

        public final MenuFolder copy(FolderType folderType0, String s, String s1, List list0, boolean z) {
            A.checkNotNullParameter(folderType0, "type");
            A.checkNotNullParameter(s, "fldid");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(list0, "childList");
            return new MenuFolder(folderType0, s, s1, list0, z);
        }

        public static MenuFolder copy$default(MenuFolder menuItem$MenuFolder0, FolderType folderType0, String s, String s1, List list0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                folderType0 = menuItem$MenuFolder0.type;
            }
            if((v & 2) != 0) {
                s = menuItem$MenuFolder0.fldid;
            }
            if((v & 4) != 0) {
                s1 = menuItem$MenuFolder0.name;
            }
            if((v & 8) != 0) {
                list0 = menuItem$MenuFolder0.childList;
            }
            if((v & 16) != 0) {
                z = menuItem$MenuFolder0.isExpand;
            }
            return menuItem$MenuFolder0.copy(folderType0, s, s1, list0, z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MenuFolder)) {
                return false;
            }
            if(this.type != ((MenuFolder)object0).type) {
                return false;
            }
            if(!A.areEqual(this.fldid, ((MenuFolder)object0).fldid)) {
                return false;
            }
            if(!A.areEqual(this.name, ((MenuFolder)object0).name)) {
                return false;
            }
            return A.areEqual(this.childList, ((MenuFolder)object0).childList) ? this.isExpand == ((MenuFolder)object0).isExpand : false;
        }

        public final List getChildList() {
            return this.childList;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public String getFldid() {
            return this.fldid;
        }

        public final String getName() {
            return this.name;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public FolderType getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isExpand) + j0.i(this.childList, j0.e(j0.e(this.type.hashCode() * 0x1F, 0x1F, this.fldid), 0x1F, this.name), 0x1F);
        }

        public final boolean isExpand() {
            return this.isExpand;
        }

        public final boolean isNotEmpty() {
            return !this.childList.isEmpty();
        }

        public final void resetChildList(List list0) {
            A.checkNotNullParameter(list0, "childList");
            J.reset(this.childList, list0);
            this.setChildListLastItem();
        }

        public final void setChildListLastItem() {
            MenuBoard menuItem$MenuBoard0 = (MenuBoard)s0.lastOrNull(this.childList);
            if(menuItem$MenuBoard0 != null) {
                menuItem$MenuBoard0.setLastItemInFolder(true);
            }
        }

        public final void setExpand(boolean z) {
            this.isExpand = z;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public void setType(FolderType folderType0) {
            A.checkNotNullParameter(folderType0, "<set-?>");
            this.type = folderType0;
        }

        @Override
        public String toString() {
            FolderType folderType0 = this.type;
            boolean z = this.isExpand;
            StringBuilder stringBuilder0 = new StringBuilder("MenuFolder(type=");
            stringBuilder0.append(folderType0);
            stringBuilder0.append(", fldid=");
            stringBuilder0.append(this.fldid);
            stringBuilder0.append(", name=");
            stringBuilder0.append(this.name);
            stringBuilder0.append(", childList=");
            stringBuilder0.append(this.childList);
            stringBuilder0.append(", isExpand=");
            return z.l(stringBuilder0, z, ")");
        }

        public final void toggle() {
            this.isExpand = !this.isExpand;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0005HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/model/MenuItem$MenuSeparator;", "Lnet/daum/android/cafe/model/MenuItem;", "type", "Lnet/daum/android/cafe/model/FolderType;", "fldid", "", "<init>", "(Lnet/daum/android/cafe/model/FolderType;Ljava/lang/String;)V", "getType", "()Lnet/daum/android/cafe/model/FolderType;", "setType", "(Lnet/daum/android/cafe/model/FolderType;)V", "getFldid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MenuSeparator extends MenuItem {
        public static final int $stable = 8;
        private final String fldid;
        private FolderType type;

        public MenuSeparator(FolderType folderType0, String s) {
            A.checkNotNullParameter(folderType0, "type");
            A.checkNotNullParameter(s, "fldid");
            super(folderType0, s, null);
            this.type = folderType0;
            this.fldid = s;
        }

        public final FolderType component1() {
            return this.type;
        }

        public final String component2() {
            return this.fldid;
        }

        public final MenuSeparator copy(FolderType folderType0, String s) {
            A.checkNotNullParameter(folderType0, "type");
            A.checkNotNullParameter(s, "fldid");
            return new MenuSeparator(folderType0, s);
        }

        public static MenuSeparator copy$default(MenuSeparator menuItem$MenuSeparator0, FolderType folderType0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                folderType0 = menuItem$MenuSeparator0.type;
            }
            if((v & 2) != 0) {
                s = menuItem$MenuSeparator0.fldid;
            }
            return menuItem$MenuSeparator0.copy(folderType0, s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MenuSeparator)) {
                return false;
            }
            return this.type == ((MenuSeparator)object0).type ? A.areEqual(this.fldid, ((MenuSeparator)object0).fldid) : false;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public String getFldid() {
            return this.fldid;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public FolderType getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return this.fldid.hashCode() + this.type.hashCode() * 0x1F;
        }

        @Override  // net.daum.android.cafe.model.MenuItem
        public void setType(FolderType folderType0) {
            A.checkNotNullParameter(folderType0, "<set-?>");
            this.type = folderType0;
        }

        @Override
        public String toString() {
            return "MenuSeparator(type=" + this.type + ", fldid=" + this.fldid + ")";
        }
    }

    public static final int $stable = 8;
    private final String fldid;
    private FolderType type;

    private MenuItem(FolderType folderType0, String s) {
        super();
        this.type = folderType0;
        this.fldid = s;
    }

    public MenuItem(FolderType folderType0, String s, s s1) {
        this(folderType0, s);
    }

    public String getFldid() {
        return this.fldid;
    }

    public FolderType getType() {
        return this.type;
    }

    public void setType(FolderType folderType0) {
        A.checkNotNullParameter(folderType0, "<set-?>");
        this.type = folderType0;
    }
}

