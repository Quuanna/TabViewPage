package com.example.tabviewpage

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class CollectionAdapter(
    fragment: Fragment,
    private val dataList: List<ItemData>
) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return dataList[position].fragment
    }

}
