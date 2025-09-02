package com.example.smartpillbox.entity

data class Send(
    var cmd: Int,
    var time: String? = null,//录入指令，如果录入成功要求设备返回{"fid":"x"}
    var time1: String? = null,//录入指令，如果录入成功要求设备返回{"frfid":"x"}
    var time2: String? = null,//开门指令，并且下发一遍开发倒计时
    var box: Int? = null
)
