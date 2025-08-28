package net.daum.android.cafe.external.tiara;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Board;

public final class h {
    public h(s s0) {
        super();
    }

    public final Section getSectionByBoard(Board board0) {
        if(board0 == null) {
            return Section.general;
        }
        if(board0.isAlbumBoard()) {
            return Section.album;
        }
        if(board0.isMemoBoard()) {
            return Section.memo;
        }
        if(board0.isApplyBoard()) {
            return Section.apply;
        }
        return board0.isSchedule() ? Section.calendar : Section.general;
    }
}

