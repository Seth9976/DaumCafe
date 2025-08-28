package com.google.android.material.search;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SearchView.TransitionState extends Enum {
    private static final SearchView.TransitionState[] $VALUES;
    public static final enum SearchView.TransitionState HIDDEN;
    public static final enum SearchView.TransitionState HIDING;
    public static final enum SearchView.TransitionState SHOWING;
    public static final enum SearchView.TransitionState SHOWN;

    static {
        SearchView.TransitionState.HIDING = new SearchView.TransitionState("HIDING", 0);
        SearchView.TransitionState.HIDDEN = new SearchView.TransitionState("HIDDEN", 1);
        SearchView.TransitionState.SHOWING = new SearchView.TransitionState("SHOWING", 2);
        SearchView.TransitionState.SHOWN = new SearchView.TransitionState("SHOWN", 3);
        SearchView.TransitionState.$VALUES = new SearchView.TransitionState[]{SearchView.TransitionState.HIDING, SearchView.TransitionState.HIDDEN, SearchView.TransitionState.SHOWING, SearchView.TransitionState.SHOWN};
    }

    private SearchView.TransitionState(String s, int v) {
        super(s, v);
    }

    public static SearchView.TransitionState valueOf(String s) {
        return (SearchView.TransitionState)Enum.valueOf(SearchView.TransitionState.class, s);
    }

    public static SearchView.TransitionState[] values() {
        return (SearchView.TransitionState[])SearchView.TransitionState.$VALUES.clone();
    }
}

