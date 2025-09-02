package com.example.smartpillbox.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.example.smartpillbox.db.HistoryDao
import com.example.smartpillbox.databinding.ListItemTempBinding
import com.example.smartpillbox.databinding.ListItemTimerBinding
import com.example.smartpillbox.entity.History


class HistoryListViewAdapter(
    private val context: Context, private var listData: MutableList<Any>, private val type: Int
) : BaseAdapter() {
    private val dao = HistoryDao(context)
    override fun getCount(): Int {
        return listData.size
    }

    override fun getItem(i: Int): Any {
        return listData[i]
    }

    override fun getItemId(i: Int): Long {
        return i.toLong()
    }

    override fun getView(i: Int, p0: View?, viewGroup: ViewGroup): View {
        var view = p0
        if (type == 0) {
            val holder: ViewHolder1
            if (view == null) {
                val binding = ListItemTempBinding.inflate(
                    LayoutInflater.from(
                        context
                    ), viewGroup, false
                )
                view = binding.root
                holder = ViewHolder1(binding)
                view.tag = holder
            } else {
                holder = view.tag as ViewHolder1
            }
            view.tag = holder
            initView1(holder.binding, i)
        } else {
            val holder: ViewHolder2
            if (view == null) {
                val binding = ListItemTimerBinding.inflate(
                    LayoutInflater.from(
                        context
                    ), viewGroup, false
                )
                view = binding.root
                holder = ViewHolder2(binding)
                view.tag = holder
            } else {
                holder = view.tag as ViewHolder2
            }
            view.tag = holder
            initView2(holder.binding, i)
        }
        return view
    }

    private fun initView1(binding: ListItemTempBinding, index: Int) {
        val history = listData[index] as History
        binding.recordTimeText.text = history.createDateTime
        binding.tempText.text = history.num
    }

    private fun initView2(binding: ListItemTimerBinding, index: Int) {
        val history = listData[index] as History
        binding.medicineTimeText.text = history.createDateTime
        binding.medicineText.text = history.num
    }

    class ViewHolder1(var binding: ListItemTempBinding)
    class ViewHolder2(var binding: ListItemTimerBinding)
}