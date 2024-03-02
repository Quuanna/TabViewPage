package com.example.tabviewpage

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tabviewpage.databinding.ActivityMainBinding
import com.example.tabviewpage.model.DataClass
import com.example.tabviewpage.model.ItemDataClass


class MainActivity : AppCompatActivity() {

    private var binding: ActivityMainBinding? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding?.root)


        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        val fragment = HomeFragment()
        fragmentTransaction.replace(R.id.fragment_container, fragment)
        fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()

    }
}

fun main() {
    val obj1 = dataClass()
    val obj2 = dataClass1()

    val isEqual: Boolean = obj1 == obj2

    println("obj1 == obj2 => $isEqual")
}

private fun dataClass1(): DataClass {
    val obj2 = DataClass()
    obj2.field1 = "value1"
    obj2.field2 = 10

    val item2 = ItemDataClass()
    item2.text1 = "456"
    item2.text2 = "123"
    obj2.itemDataClass = item2

    val list = ArrayList<ItemDataClass>()
    val itemDataClass = ItemDataClass()
    itemDataClass.text1 = "中"
    itemDataClass.text2 = "中"
    list.add(itemDataClass)
    obj2.field3 = list

    return obj2
}

private fun dataClass(): DataClass {
    val obj1 = DataClass()
    obj1.field1 = "value1"
    obj1.field2 = 10

    val item1 = ItemDataClass()
    item1.text1 = "456"
    item1.text2 = "123"
    obj1.itemDataClass = item1

    val list = ArrayList<ItemDataClass>()
    val itemDataClass = ItemDataClass()
    itemDataClass.text1 = "中"
    itemDataClass.text2 = "中"
    list.add(itemDataClass)
    obj1.field3 = list

    return obj1
}