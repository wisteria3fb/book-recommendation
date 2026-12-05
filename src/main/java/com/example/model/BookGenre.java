
package com.example.model;

import java.util.Objects;

/**
 *  本のジャンルを表す列挙型 
 */
public enum BookGenre {

    NOVEL("小説"),
    MANGA("漫画"),
    BUSINESS("ビジネス書"),
    PRACTICAL("実用書"),
    OTHER("その他");

    private final String displayName;

    BookGenre(String displayName) {
        this.displayName = displayName;
    }

    /**
     * 画面表示用のジャンル名を取得する。
     *
     * @return ジャンル名
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * 画面表示用の文字列からジャンルを取得する。
     *
     * @param displayName ジャンル名
     * @return 該当するジャンル
     * @throws NullPointerException displayNameがnullの場合
     * @throws IllegalArgumentException 該当するジャンルがない場合
     */
    public static BookGenre fromDisplayName(String displayName) {
        Objects.requireNonNull(displayName,"displayName must not be null");

        for (BookGenre genre : values()) {
            if (genre.displayName.equals(displayName)) {
                return genre;
            }
        }

        throw new IllegalArgumentException(
            "定義されていないジャンルです: " + displayName
        );
    }
}
