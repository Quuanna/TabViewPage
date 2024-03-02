package com.example.tabviewpage.model;

import java.util.Objects;

public class ItemDataClass {
    private String text1;
    private String text2;

    public String getText1() {
        return text1;
    }

    public void setText1(String text1) {
        this.text1 = text1;
    }

    public String getText2() {
        return text2;
    }

    public void setText2(String text2) {
        this.text2 = text2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemDataClass other = (ItemDataClass) o;
        return Objects.equals(text1, other.text1)
                && Objects.equals(text2, other.text2);
    }

}
