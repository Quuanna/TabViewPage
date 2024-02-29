package com.example.tabviewpage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.tabviewpage.databinding.FramgentHomeBinding
import com.example.tabviewpage.enumData.TabType
import com.google.android.material.tabs.TabLayoutMediator

class HomeFragment : Fragment() {

    private var _binding: FramgentHomeBinding? = null
    private val binding get() = _binding
    private val initViewPageSubList = arrayListOf<ItemData>().apply {

        add(ItemData(TabType.ITEM_ONE, "1", Item1Fragment()))
        add(ItemData(TabType.ITEM_TWO, "2", Item2Fragment()))
        add(ItemData(TabType.ITEM_THREE, "3", Item3Fragment()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FramgentHomeBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindTabLayout(initViewPageSubList)
    }


    private fun bindTabLayout(dataList: List<ItemData>) {
        binding?.apply {
            pager.adapter = CollectionAdapter(this@HomeFragment, dataList)
            TabLayoutMediator(tabLayout, pager) { tab, position ->
                tab.text = "Item " + dataList[position].title
            }.attach()

//            // 動畫
//            pager.setPageTransformer { page, position ->
//                page.rotationY = position * 50
//                page.cameraDistance = 10000 * abs(position)
//
//                val scaleFactor = 1.0f.coerceAtLeast(1 - abs(position))
//                page.scaleX = scaleFactor
//                page.scaleY = scaleFactor
//                page.pivotX = if (position < 0) page.width.toFloat() else 0f
//                page.pivotY = page.height.toFloat() / 2
//            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}