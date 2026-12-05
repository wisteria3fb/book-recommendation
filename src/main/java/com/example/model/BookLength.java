
package com.example.model;

public enum BookLength {

    /** 
     * ページ数の区分を表す列挙型
     */
    SHORT(1, 150),
    NORMAL(151, 400),
    LONG(401, Integer.MAX_VALUE);

    private final int minPages;
    private final int maxPages;

    BookLength(int minPages, int maxPages) {
        this.minPages = minPages;
        this.maxPages = maxPages;
    }

    /**
     * 指定されたページ数が、この長さの区分に該当するか判定する。
     *
     * 事前条件：
     * pageCountは1以上でなければならない。
     *
     * @param pageCount ページ数
     * @return 区分に該当する場合true
     * @throws IllegalArgumentException pageCountが0以下の場合
     */
    public boolean matches(int pageCount) {
        return pageCount >= minPages && pageCount <= maxPages;
    }
}
