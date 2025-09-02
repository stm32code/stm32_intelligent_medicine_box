package com.example.smartpillbox

import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.TypedValue
import android.view.MenuItem
import android.view.View
import com.example.smartpillbox.db.HistoryDao
import com.example.smartpillbox.adapter.HistoryListViewAdapter
import com.example.smartpillbox.databinding.ActivityHistoryBinding
import com.gyf.immersionbar.ImmersionBar
import java.util.Objects

class HistoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHistoryBinding

    private lateinit var dao: HistoryDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        dao = HistoryDao(this)
        initView()
    }

    private fun initView() {
        ImmersionBar.with(this).init()
        setSupportActionBar(binding.toolbar)
        Objects.requireNonNull(supportActionBar)!!.setDisplayHomeAsUpEnabled(true) //添加默认的返回图标
        supportActionBar!!.setHomeButtonEnabled(true) //设置返回键可用
        val result = dao.query("0")
        if (result != null && result.size > 0) {
            binding.historyList.visibility = View.VISIBLE
            binding.nullStateText.visibility = View.GONE
            binding.historyList.adapter = HistoryListViewAdapter(this, result, 0)
        } else {
            binding.historyList.visibility = View.GONE
            binding.nullStateText.visibility = View.VISIBLE
        }
        eventManager()
    }

    private fun eventManager() {
        binding.tempButton.setOnClickListener {
            binding.tempButton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20F) //设置字体大小
            binding.medicineButton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15F) //设置字体大小
            binding.tempButton.typeface = Typeface.defaultFromStyle(Typeface.BOLD) // 加粗
            binding.medicineButton.typeface = Typeface.defaultFromStyle(Typeface.NORMAL) // 取消加粗
            val result = dao.query("0")
            if (result != null && result.size > 0) {
                binding.historyList.visibility = View.VISIBLE
                binding.nullStateText.visibility = View.GONE
                binding.historyList.adapter = HistoryListViewAdapter(this, result, 0)
            } else {
                binding.historyList.visibility = View.GONE
                binding.nullStateText.visibility = View.VISIBLE
            }
        }

        binding.medicineButton.setOnClickListener {
            binding.medicineButton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20F) //设置字体大小
            binding.tempButton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15F) //设置字体大小
            binding.medicineButton.typeface = Typeface.defaultFromStyle(Typeface.BOLD) // 加粗
            binding.tempButton.typeface = Typeface.defaultFromStyle(Typeface.NORMAL) // 取消加粗
            val result = dao.query("1")
            if (result != null && result.size > 0) {
                binding.historyList.visibility = View.VISIBLE
                binding.nullStateText.visibility = View.GONE
                binding.historyList.adapter = HistoryListViewAdapter(this, result, 1)
            } else {
                binding.historyList.visibility = View.GONE
                binding.nullStateText.visibility = View.VISIBLE
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        finish()
        return super.onOptionsItemSelected(item)
    }

}