package com.kakao.emoticon.controller;

public final class m implements Runnable {
    public final KeyboardHeightHelper.KeyboardHeightCache b;

    public m(KeyboardHeightHelper.KeyboardHeightCache keyboardHeightHelper$KeyboardHeightCache0) {
        super();
        this.b = keyboardHeightHelper$KeyboardHeightCache0;
    }

    @Override
    public final void run() {
        this.b.lambda$setPortraitTabHeight$0();
    }
}

