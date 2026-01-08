package com.example.alertexpire
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.alertexpire.ui.article.TousLesArticlesFragment

class MyPagerAdapter (activity: FragmentActivity)
    : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3
    override fun createFragment(position: Int): Fragment {
        return when (position){
            0 -> TousLesArticlesFragment()
            1 -> ExpireBientotFragment()
            2 -> ExpireCeMoisCiFragment()
            else -> TousLesArticlesFragment()
        }
    }
}

