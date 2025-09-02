package com.example.smartpillbox.utils

import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import com.example.smartpillbox.db.HistoryDao

import com.example.smartpillbox.utils.Common.registryFlag
import com.example.smartpillbox.adapter.HistoryListViewAdapter
import com.example.smartpillbox.databinding.BottomSheetDialogFrgmentLayoutBinding

import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import org.greenrobot.eventbus.EventBus


class CustomBottomSheetDialogFragment(private val type: Int) : BottomSheetDialogFragment(),
    HandlerAction {
    private lateinit var binding: BottomSheetDialogFrgmentLayoutBinding
    private lateinit var sharedPreferences: SharedPreferences // 临时存储
    private lateinit var editor: SharedPreferences.Editor // 修改提交
    private lateinit var hdao: HistoryDao
    private var time = "1"
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        registryFlag = false
        EventBus.getDefault().register(this)
        sharedPreferences =
            requireContext().getSharedPreferences("local", AppCompatActivity.MODE_PRIVATE)
        editor = sharedPreferences.edit()
        // 填充底部弹窗的布局文件
        binding = BottomSheetDialogFrgmentLayoutBinding.inflate(
            inflater, container, false
        )
        when (type) {
            0 -> {
                val dao = HistoryDao(requireContext())
                val list: MutableList<Any>? = dao.query()
                if (list != null) {
                    if (list.size > 0) {

                    } else {
                        MToast.mToast(requireContext(), "还没有数据")
                    }
                }
            }

            else -> {

            }
        }

        return binding.root
    }


}
