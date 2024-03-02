package com.example.tabviewpage.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DataClass {
    private String field1;
    private int field2;
    private ArrayList<ItemDataClass> field3;
    private ItemDataClass itemDataClass;


    public String getField1() {
        return field1;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public int getField2() {
        return field2;
    }

    public void setField2(int field2) {
        this.field2 = field2;
    }

    public ArrayList<ItemDataClass> getField3() {
        return field3;
    }

    public void setField3(ArrayList<ItemDataClass> field3) {
        this.field3 = field3;
    }

    public ItemDataClass getItemDataClass() {
        return itemDataClass;
    }

    public void setItemDataClass(ItemDataClass itemDataClass) {
        this.itemDataClass = itemDataClass;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataClass other = (DataClass) o;

        return Objects.equals(field1, other.field1)
                && Objects.equals(field2, other.field2)
                && Objects.equals(itemDataClass, other.itemDataClass)
                && Objects.equals(field3, other.field3);
    }
}
