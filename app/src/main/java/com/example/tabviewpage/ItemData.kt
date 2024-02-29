package com.example.tabviewpage

import androidx.fragment.app.Fragment
import com.example.tabviewpage.enumData.TabType

data class ItemData(val type: TabType, val title: String, val fragment: Fragment)